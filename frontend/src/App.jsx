import { BrowserRouter, Routes, Route } from "react-router-dom";

import ServicesPage from "./pages/Services/ServicesPage";
import ProfessionalsPage from "./pages/Professionals/ProfessionalsPage";
import AvailableDaysPage from "./pages/AvailableDays/AvailableDaysPage";
import AvailableTimesPage from "./pages/AvailableTimes/AvailableTimesPage";
import ScheduleConfirmPage from "./pages/ScheduleConfirm/ScheduleConfirmPage";
import ProfessionalsScheduleByDatePage from "./pages/ProfessionalsScheduleByDate/ProfessionalsScheduleByDatePage";

const App = () => (
  <BrowserRouter>
    <Routes>
      {/* Fluxo de agendamento */}
      <Route path="/" element={<ServicesPage />} />
      <Route path="/professionals" element={<ProfessionalsPage />} />
      <Route path="/available-days" element={<AvailableDaysPage />} />
      <Route path="/available-times" element={<AvailableTimesPage />} />
      <Route path="/confirm" element={<ScheduleConfirmPage />} />

      {/* Visualização de agenda por data */}
      <Route
        path="/agenda"
        element={<ProfessionalsScheduleByDatePage />}
      />
    </Routes>
  </BrowserRouter>
);

export default App;
