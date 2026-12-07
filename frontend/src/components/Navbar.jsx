import { useState } from 'react';
import { NavLink } from 'react-router-dom';
import {
  BookOpen,
  Home,
  Link2,
  Menu,
  MessageSquareWarning,
  HelpCircle,
  ShieldCheck,
  X,
} from 'lucide-react';

const links = [
  { to: '/', label: 'Home' },
  { to: '/learn', label: 'Learn' },
  { to: '/url-checker', label: 'URL Checker' },
  { to: '/message-checker', label: 'Message Checker' },
  { to: '/quiz', label: 'Quiz' },
  { to: '/survey', label: 'Survey' },
  { to: '/admin', label: 'Admin' },
];

const mobileQuickLinks = [
  { to: '/', label: 'Home', icon: Home },
  { to: '/learn', label: 'Learn', icon: BookOpen },
  { to: '/url-checker', label: 'URL', icon: Link2 },
  { to: '/message-checker', label: 'Message', icon: MessageSquareWarning },
  { to: '/quiz', label: 'Quiz', icon: HelpCircle },
];

export default function Navbar() {
  const [menuOpen, setMenuOpen] = useState(false);

  return (
    <>
      <div className="helpline-banner">
        <strong>India Cyber Fraud Helpline:</strong> Dial <strong>1930</strong> or report at{' '}
        <a href="https://cybercrime.gov.in/" target="_blank" rel="noreferrer">
          cybercrime.gov.in
        </a>{' '}
        • Educational Awareness Platform (VTU Topic 19)
      </div>

      <header className="navbar">
        <div className="container nav-inner">
          <NavLink to="/" className="brand" onClick={() => setMenuOpen(false)}>
            <div className="brand-icon">
              <ShieldCheck size={22} color="#ffffff" />
            </div>
            <div>
              CyberShield VTU
              <span className="sub">Phishing • Digital Arrest • App Safety</span>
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

          <button
            type="button"
            className="mobile-menu-btn"
            aria-label={menuOpen ? 'Close menu' : 'Open menu'}
            aria-expanded={menuOpen}
            onClick={() => setMenuOpen((prev) => !prev)}
          >
            {menuOpen ? <X size={20} /> : <Menu size={20} />}
          </button>
        </div>

        <nav className={`mobile-drawer${menuOpen ? ' open' : ''}`} aria-label="Mobile menu">
          {links.map((item) => (
            <NavLink
              key={item.to}
              to={item.to}
              end={item.to === '/'}
              onClick={() => setMenuOpen(false)}
              className={({ isActive }) => `nav-link${isActive ? ' active' : ''}`}
            >
              {item.label}
            </NavLink>
          ))}
        </nav>
      </header>

      <nav className="mobile-bottom-nav" aria-label="Quick mobile navigation">
        {mobileQuickLinks.map(({ to, label, icon: Icon }) => (
          <NavLink
            key={to}
            to={to}
            end={to === '/'}
            className={({ isActive }) => `mobile-bottom-item${isActive ? ' active' : ''}`}
          >
            <Icon size={18} />
            <span>{label}</span>
          </NavLink>
        ))}
      </nav>
    </>
  );
}
