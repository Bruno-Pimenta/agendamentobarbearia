import ScheduleItemCard from "../ScheduleItemCard/ScheduleItemCard";
import styles from "./ScheduleProfessionalCard.module.css";

const ScheduleProfessionalCard = ({ professional }) => {
  return (
    <div className={styles.card}>
      <div className={styles.header}>
        <img
          src={professional.profileImageUrl}
          alt={professional.name}
        />
        <h2>{professional.name}</h2>
      </div>

      <div className={styles.schedules}>
        {professional.schedules.map(schedule => (
          <ScheduleItemCard
            key={schedule.id}
            schedule={schedule}
          />
        ))}
      </div>
    </div>
  );
};

export default ScheduleProfessionalCard;
