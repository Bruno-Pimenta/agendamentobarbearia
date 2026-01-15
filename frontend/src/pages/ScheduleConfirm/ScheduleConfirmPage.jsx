import { useLocation, useNavigate } from "react-router-dom";
import { useState } from "react";
import { api } from "../../services/api";
import styles from "./ScheduleConfirmPage.module.css";

const ScheduleConfirmPage = () => {
  const { state } = useLocation();
  const navigate = useNavigate();

  const [form, setForm] = useState({
    clientName: "",
    whatsapp: "",
    email: ""
  });

  const [loading, setLoading] = useState(false);

  if (
    !state?.professionalId ||
    !state?.serviceId ||
    !state?.scheduledAt
  ) {
    navigate("/");
    return null;
  }

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);

    const payload = {
      professionalId: state.professionalId,
      serviceId: state.serviceId,
      clientName: form.clientName,
      scheduledAt: state.scheduledAt,
      whatsapp: form.whatsapp,
      email: form.email
    };

    try {
      await api.post("/schedules", payload);
      alert("Agendamento realizado com sucesso!");
      navigate("/");
    } catch (err) {
      alert("Erro ao realizar agendamento");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className={styles.container}>
      <h1 className={styles.title}>Confirmar agendamento</h1>

      <div className={styles.summary}>
        <p><strong>Data e horário:</strong> {state.scheduledAt}</p>
      </div>

      <form className={styles.form} onSubmit={handleSubmit}>
        <input
          type="text"
          name="clientName"
          placeholder="Seu nome"
          value={form.clientName}
          onChange={handleChange}
          required
        />

        <input
          type="text"
          name="whatsapp"
          placeholder="WhatsApp"
          value={form.whatsapp}
          onChange={handleChange}
          required
        />

        <input
          type="email"
          name="email"
          placeholder="E-mail"
          value={form.email}
          onChange={handleChange}
          required
        />

        <button type="submit" disabled={loading}>
          {loading ? "Agendando..." : "Confirmar"}
        </button>
      </form>
    </div>
  );
};

export default ScheduleConfirmPage;
