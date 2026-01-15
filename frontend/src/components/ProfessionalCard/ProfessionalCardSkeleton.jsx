import styles from "./ProfessionalCard.module.css";

const ProfessionalCardSkeleton = () => {
  return (
    <div className={`${styles.card} ${styles.skeleton}`}>
      <div className={styles.skeletonImage}></div>
      <div className={styles.skeletonText}></div>
    </div>
  );
};

export default ProfessionalCardSkeleton;
