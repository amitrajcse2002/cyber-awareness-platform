import { Route, Routes } from 'react-router-dom';
import Navbar from './components/Navbar.jsx';
import HomePage from './pages/HomePage.jsx';
import LearnPage from './pages/LearnPage.jsx';
import UrlCheckerPage from './pages/UrlCheckerPage.jsx';
import MessageCheckerPage from './pages/MessageCheckerPage.jsx';
import QuizPage from './pages/QuizPage.jsx';
import SurveyPage from './pages/SurveyPage.jsx';
import AdminPage from './pages/AdminPage.jsx';

export default function App() {
  return (
    <div style={{ minHeight: '100vh', display: 'flex', flexDirection: 'column' }}>
      <Navbar />
      <main className="container main-content" style={{ flex: 1 }}>
        <Routes>
          <Route path="/" element={<HomePage />} />
          <Route path="/learn" element={<LearnPage />} />
          <Route path="/url-checker" element={<UrlCheckerPage />} />
          <Route path="/message-checker" element={<MessageCheckerPage />} />
          <Route path="/quiz" element={<QuizPage />} />
          <Route path="/survey" element={<SurveyPage />} />
          <Route path="/admin" element={<AdminPage />} />
        </Routes>
      </main>
      <footer className="footer">
        <div className="container">
          VTU Community / Societal Project (Topic 19) • Cyber Security Awareness Platform • Educational use only
        </div>
      </footer>
    </div>
  );
}
