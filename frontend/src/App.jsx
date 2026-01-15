import { BrowserRouter, Routes, Route } from "react-router-dom";
import ServicesPage from "./pages/Services/ServicesPage";
import ProfessionalsPage from "./pages/Professionals/ProfessionalsPage";
import AvailableDaysPage from "./pages/AvailableDays/AvailableDaysPage";
import AvailableTimesPage from "./pages/AvailableTimes/AvailableTimesPage";
import ScheduleConfirmPage from "./pages/ScheduleConfirm/ScheduleConfirmPage";



const App = () => (
  <BrowserRouter>
    <Routes>
      <Route path="/" element={<ServicesPage />} />
      <Route path="/professionals" element={<ProfessionalsPage />} />
      <Route path="/available-days" element={<AvailableDaysPage />} />
      <Route path="/available-times" element={<AvailableTimesPage />} />
      <Route path="/confirm" element={<ScheduleConfirmPage />} />

    </Routes>
  </BrowserRouter>
);

export default App;
