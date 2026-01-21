import { useEffect, useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { api } from "../../services/api";
import styles from "./AvailableDaysPage.module.css";

const formatDate = (isoDate) => {
  const [year, month, day] = isoDate.split("-");
  return `${day}/${month}/${year}`;
};

const AvailableDaysPage = () => {
  const { state } = useLocation();
  const navigate = useNavigate();

  const [days, setDays] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    if (!state?.professionalId || !state?.serviceId) {
      navigate("/");
      return;
    }

    api
      .get(`/professionals/${state.professionalId}/next-available-days`)
      .then(res => {
        console.log("Dias retornados:", res.data);
        setDays(res.data);
      })
      .finally(() => setLoading(false));
  }, [state.professionalId, state.serviceId, navigate]);

  const handleSelectDay = (date) => {
    navigate("/available-times", {
      state: {
        serviceId: state.serviceId,
        professionalId: state.professionalId,
        date // STRING PURA
      }
    });
  };

  return (
    <div className={styles.container}>
      <h1 className={styles.title}>Próximos dias disponíveis</h1>

      {loading ? (
        <p>Carregando...</p>
      ) : (
        <ul className={styles.list}>
          {days.map(day => (
            <li
              key={day.date}
              className={styles.item}
              onClick={() => handleSelectDay(day.date)}
            >
              {formatDate(day.date)}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
};

export default AvailableDaysPage;
