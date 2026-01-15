import { useEffect, useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { api } from "../../services/api";
import TimeSlotCard from "../../components/TimeSlotCard/TimeSlotCard";
import TimeSlotCardSkeleton from "../../components/TimeSlotCard/TimeSlotCardSkeleton";
import styles from "./AvailableTimesPage.module.css";

const AvailableTimesPage = () => {
  const { state } = useLocation();
  const navigate = useNavigate();

  const [times, setTimes] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    if (!state?.professionalId || !state?.serviceId || !state?.date) {
      navigate("/");
      return;
    }

    api.get(
      `/professionals/${state.professionalId}/availability`,
      { params: { date: state.date } }
    )
      .then(res => setTimes(res.data))
      .finally(() => setLoading(false));
  }, [state, navigate]);

  const handleSelectTime = (time) => {
    const scheduledAt = `${state.date}T${time}`;

    navigate("/confirm", {
      state: {
        serviceId: state.serviceId,
        professionalId: state.professionalId,
        scheduledAt
      }
    });
  };

  return (
    <div className={styles.container}>
      <h1 className={styles.title}>
        Horários disponíveis
      </h1>

      <div className={styles.grid}>
        {loading
          ? Array.from({ length: 6 }).map((_, i) => (
              <TimeSlotCardSkeleton key={i} />
            ))
          : times.map(slot => (
              <TimeSlotCard
                key={slot.available}
                time={slot.available}
                onClick={handleSelectTime}
              />
            ))
        }
      </div>
    </div>
  );
};

export default AvailableTimesPage;
