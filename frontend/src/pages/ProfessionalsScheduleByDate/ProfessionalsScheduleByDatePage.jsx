import { useEffect, useState } from "react";
import { api } from "../../services/api";
import ScheduleProfessionalCard from "../../components/ScheduleProfessionalCard/ScheduleProfessionalCard";
import styles from "./ProfessionalsScheduleByDatePage.module.css";

const ProfessionalsScheduleByDatePage = () => {
  const [date, setDate] = useState(() =>
    new Date().toISOString().split("T")[0]
  );
  const [professionals, setProfessionals] = useState([]);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    setLoading(true);

    api.get("/professionals")
      .then(async res => {
        const professionalsData = res.data;

        const withSchedules = await Promise.all(
          professionalsData.map(async professional => {
            const schedulesRes = await api.get(
              `/professionals/${professional.id}/schedules`,
              { params: { date } }
            );

            return {
              ...professional,
              schedules: schedulesRes.data
            };
          })
        );

        setProfessionals(
          withSchedules.filter(p => p.schedules.length > 0)
        );
      })
      .finally(() => setLoading(false));
  }, [date]);

  return (
    <div className={styles.container}>
      <h1 className={styles.title}>Agenda por data</h1>

      <input
        type="date"
        value={date}
        className={styles.datePicker}
        onChange={e => setDate(e.target.value)}
      />

      {loading ? (
        <p>Carregando...</p>
      ) : (
        <div className={styles.list}>
          {professionals.map(professional => (
            <ScheduleProfessionalCard
              key={professional.id}
              professional={professional}
            />
          ))}
        </div>
      )}
    </div>
  );
};

export default ProfessionalsScheduleByDatePage;
