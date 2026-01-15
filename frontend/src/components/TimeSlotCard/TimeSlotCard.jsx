import styles from "./TimeSlotCard.module.css";

const TimeSlotCard = ({ time, onClick }) => {
  return (
    <div
      className={styles.card}
      onClick={() => onClick(time)}
    >
      {time}
    </div>
  );
};

export default TimeSlotCard;
