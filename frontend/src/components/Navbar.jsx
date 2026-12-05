import { NavLink } from 'react-router-dom';
import { ShieldAlert } from 'lucide-react';

const links = [
  { to: '/', label: 'Home' },
  { to: '/learn', label: 'Learn' },
  { to: '/url-checker', label: 'URL Checker' },
  { to: '/message-checker', label: 'Message Checker' },
  { to: '/quiz', label: 'Quiz' },
  { to: '/survey', label: 'Survey' },
  { to: '/admin', label: 'Admin' },
];

export default function Navbar() {
  return (
    <>
      <header className="navbar">
        <div className="container nav-inner">
          <NavLink to="/" className="brand" style={{ textDecoration: 'none' }}>
            <ShieldAlert size={24} color="#60a5fa" />
            <div>
              CyberShield VTU
              <span className="sub">Phishing • Digital Arrest • Malicious Apps</span>
            </div>
          </NavLink>

          <nav className="nav-links" aria-label="Main navigation">
            {links.map((item) => (
              <NavLink
                key={item.to}
                to={item.to}
                end={item.to === '/'}
                className={({ isActive }) => `nav-link${isActive ? ' active' : ''}`}
              >
                {item.label}
              </NavLink>
            ))}
          </nav>
        </div>
      </header>
      <div className="helpline-banner">
        <strong>India Cyber Fraud Helpline:</strong> Dial <strong>1930</strong> or report online at{' '}
        <a href="https://cybercrime.gov.in/" target="_blank" rel="noreferrer">
          cybercrime.gov.in
        </a>{' '}
        | Educational Prototype (No live links visited, no OTPs or personal data collected)
      </div>
    </>
  );
}
