import styles from "./ServiceCard.module.css";

const ServiceCardSkeleton = () => {
  return (
    <div className={`${styles.card} ${styles.skeleton}`}>
      <div className={styles.skeletonImage}></div>
      <div className={styles.content}>
        <div className={styles.skeletonText}></div>
        <div className={styles.skeletonTextSmall}></div>
        <div className={styles.skeletonTextSmall}></div>
      </div>
    </div>
  );
};

export default ServiceCardSkeleton;
