import { useEffect, useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { api } from "../../services/api";
import ProfessionalCard from "../../components/ProfessionalCard/ProfessionalCard";
import ProfessionalCardSkeleton from "../../components/ProfessionalCard/ProfessionalCardSkeleton";
import styles from "./ProfessionalsPage.module.css";

const ProfessionalsPage = () => {
  const { state } = useLocation();
  const navigate = useNavigate();

  const [professionals, setProfessionals] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    if (!state?.serviceId) {
      navigate("/");
      return;
    }

    api.get("/professionals", {
      params: { serviceId: state.serviceId }
    })
      .then(res => setProfessionals(res.data))
      .finally(() => setLoading(false));
  }, [state, navigate]);

  const handleSelect = (professional) => {
    navigate("/available-days", {
      state: {
        serviceId: state.serviceId,
        professionalId: professional.id,
        professionalName: professional.name
      }
    });
  };

  return (
    <div className={styles.container}>
      <h1 className={styles.title}>Escolha um profissional</h1>

      <div className={styles.grid}>
        {loading
          ? Array.from({ length: 4 }).map((_, i) => (
              <ProfessionalCardSkeleton key={i} />
            ))
          : professionals.map(professional => (
              <ProfessionalCard
                key={professional.id}
                professional={professional}
                onClick={handleSelect}
              />
            ))
        }
      </div>
    </div>
  );
};

export default ProfessionalsPage;
