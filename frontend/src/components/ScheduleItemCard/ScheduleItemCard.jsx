import styles from "./ScheduleItemCard.module.css";

const ScheduleItemCard = ({ schedule }) => {
  const time = schedule.scheduledAt.split("T")[1].slice(0, 5);

  return (
    <div className={styles.card}>
      <div>
        <strong>{time}</strong> — {schedule.serviceName}
      </div>

      <div className={styles.details}>
        <span>Cliente: {schedule.clientName}</span>
        <span>R$ {schedule.servicePrice}</span>
      </div>

      <div className={styles.contact}>
        <span>{schedule.clientWhatsapp}</span>
        <span>{schedule.clientEmail}</span>
      </div>
    </div>
  );
};

export default ScheduleItemCard;
