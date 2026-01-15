import styles from "./ProfessionalCard.module.css";

const ProfessionalCard = ({ professional, onClick }) => {
  return (
    <div
      className={styles.card}
      onClick={() => onClick?.(professional)}
    >
      <img
        src={professional.profileImageUrl}
        alt={professional.name}
        className={styles.image}
      />

      <h3 className={styles.name}>{professional.name}</h3>
    </div>
  );
};

export default ProfessionalCard;
