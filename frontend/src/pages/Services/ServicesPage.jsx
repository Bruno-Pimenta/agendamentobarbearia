import { useEffect, useState } from "react";
import { api } from "../../services/api";
import ServiceCard from "../../components/ServiceCard/ServiceCard";
import ServiceCardSkeleton from "../../components/ServiceCard/ServiceCardSkeleton";
import styles from "./ServicesPage.module.css";

const ServicesPage = () => {
  const [services, setServices] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    api.get("/services")
      .then(response => {
        setServices(response.data);
      })
      .finally(() => {
        setLoading(false);
      });
  }, []);

  return (
    <div className={styles.container}>
      <h1>Serviços</h1>

      <div className={styles.grid}>
        {loading
          ? Array.from({ length: 6 }).map((_, index) => (
              <ServiceCardSkeleton key={index} />
            ))
          : services.map(service => (
              <ServiceCard key={service.id} service={service} />
            ))
        }
      </div>
    </div>
  );
};

export default ServicesPage;
