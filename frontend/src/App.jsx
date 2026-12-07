import { Route, Routes } from 'react-router-dom';
import Navbar from './components/Navbar.jsx';
import Footer from './components/Footer.jsx';
import HomePage from './pages/HomePage.jsx';
import LearnPage from './pages/LearnPage.jsx';
import UrlCheckerPage from './pages/UrlCheckerPage.jsx';
import MessageCheckerPage from './pages/MessageCheckerPage.jsx';
import QuizPage from './pages/QuizPage.jsx';
import SurveyPage from './pages/SurveyPage.jsx';
import AdminPage from './pages/AdminPage.jsx';

export default function App() {
  return (
    <div className="app-shell">
      <Navbar />
      <main className="container main-content">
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
      <Footer />
    </div>
  );
}
