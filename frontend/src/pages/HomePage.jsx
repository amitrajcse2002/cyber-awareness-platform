import { Link } from 'react-router-dom';
import { BookOpen, ClipboardList, HelpCircle, Link2, MessageSquareWarning, PhoneCall, ShieldAlert, Smartphone } from 'lucide-react';

export default function HomePage() {
  return (
    <div>
      <section className="hero">
        <h1>Learn to Spot Phishing, Digital Arrest Scams &amp; Malicious Apps</h1>
        <p>
          A VTU Community / Societal Project designed for students and residents in Bengaluru. Explore guided
          awareness lessons, inspect suspicious links and messages safely using transparent rules, and test your readiness.
        </p>
        <div className="btn-row">
          <Link to="/learn" className="btn btn-primary" style={{ textDecoration: 'none' }}>
            <BookOpen size={18} /> Start Learning Modules
          </Link>
          <Link to="/url-checker" className="btn btn-secondary" style={{ textDecoration: 'none' }}>
            <Link2 size={18} /> Inspect a URL
          </Link>
          <Link to="/message-checker" className="btn btn-secondary" style={{ textDecoration: 'none' }}>
            <MessageSquareWarning size={18} /> Inspect a Message
          </Link>
        </div>
      </section>

      <h2 style={{ margin: '0 0 0.85rem' }}>Core Threat Areas Covered</h2>
      <div className="grid grid-3" style={{ marginBottom: '1.75rem' }}>
        <div className="card">
          <ShieldAlert size={26} color="#1d4ed8" />
          <h3 style={{ margin: '0.6rem 0 0.35rem' }}>Phishing &amp; Fake Links</h3>
          <p style={{ margin: '0 0 0.85rem', color: 'var(--muted)', fontSize: '0.92rem' }}>
            Spot lookalike bank domains, urgent KYC/electricity disconnection texts, and UPI PIN traps.
          </p>
          <Link to="/learn?category=PHISHING">Explore Phishing Lessons →</Link>
        </div>

        <div className="card">
          <PhoneCall size={26} color="#dc2626" />
          <h3 style={{ margin: '0.6rem 0 0.35rem' }}>Digital Arrest Scams</h3>
          <p style={{ margin: '0 0 0.85rem', color: 'var(--muted)', fontSize: '0.92rem' }}>
            Recognise fake police, CBI, TRAI, or customs video calls demanding secrecy and verification transfers.
          </p>
          <Link to="/learn?category=DIGITAL_ARREST">Explore Digital Arrest Lessons →</Link>
        </div>

        <div className="card">
          <Smartphone size={26} color="#d97706" />
          <h3 style={{ margin: '0.6rem 0 0.35rem' }}>Malicious Apps &amp; APKs</h3>
          <p style={{ margin: '0 0 0.85rem', color: 'var(--muted)', fontSize: '0.92rem' }}>
            Avoid WhatsApp .apk files, fake loan apps, and AnyDesk/TeamViewer screen-sharing traps.
          </p>
          <Link to="/learn?category=MALICIOUS_APPS">Explore App Safety Lessons →</Link>
        </div>
      </div>

      <h2 style={{ margin: '0 0 0.85rem' }}>Interactive Tools &amp; Community Participation</h2>
      <div className="grid grid-2">
        <div className="card">
          <h3 style={{ margin: '0 0 0.35rem', display: 'flex', alignItems: 'center', gap: '0.45rem' }}>
            <HelpCircle size={20} color="#1d4ed8" /> Awareness Quiz (Pre / Post)
          </h3>
          <p style={{ margin: '0 0 0.85rem', color: 'var(--muted)', fontSize: '0.92rem' }}>
            Answer 10 real-world scenario questions and get instant explanations to measure your learning improvement.
          </p>
          <Link to="/quiz" className="btn btn-primary" style={{ textDecoration: 'none' }}>
            Take the Quiz
          </Link>
        </div>

        <div className="card">
          <h3 style={{ margin: '0 0 0.35rem', display: 'flex', alignItems: 'center', gap: '0.45rem' }}>
            <ClipboardList size={20} color="#059669" /> Anonymous Community Survey
          </h3>
          <p style={{ margin: '0 0 0.85rem', color: 'var(--muted)', fontSize: '0.92rem' }}>
            Help our VTU student team understand local awareness gaps. No names, phone numbers, or sensitive data collected.
          </p>
          <Link to="/survey" className="btn btn-secondary" style={{ textDecoration: 'none' }}>
            Fill Anonymous Survey
          </Link>
        </div>
      </div>
    </div>
  );
}
