import styles from "./TimeSlotCard.module.css";

const TimeSlotCardSkeleton = () => {
  return (
    <div className={`${styles.card} ${styles.skeleton}`}></div>
  );
};

export default TimeSlotCardSkeleton;
