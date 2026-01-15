import { useNavigate } from "react-router-dom";
import styles from "./ServiceCard.module.css";

const ServiceCard = ({ service }) => {
  const navigate = useNavigate();

  const handleClick = () => {
    navigate("/professionals", {
      state: {
        serviceId: service.id,
        serviceName: service.name
      }
    });
  };

  return (
    <div className={styles.card} onClick={handleClick}>
      <img
        src={service.serviceImageUrl}
        alt={service.name}
        className={styles.image}
      />

      <div className={styles.content}>
        <h3>{service.name}</h3>
        <p>{service.description}</p>
        <span className={styles.price}>
          R$ {service.price.toFixed(2)}
        </span>
      </div>
    </div>
  );
};

export default ServiceCard;
