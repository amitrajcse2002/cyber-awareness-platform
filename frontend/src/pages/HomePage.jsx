import { Link } from 'react-router-dom';
import {
  ArrowRight,
  BookOpen,
  ClipboardList,
  HelpCircle,
  Link2,
  Lock,
  MessageSquareWarning,
  PhoneCall,
  ShieldAlert,
  ShieldCheck,
  Smartphone,
} from 'lucide-react';

export default function HomePage() {
  return (
    <div>
      <section className="hero">
        <div className="hero-grid">
          <div>
            <div className="hero-pill">
              <ShieldCheck size={15} /> VTU Community Project • Bengaluru Awareness Initiative
            </div>
            <h1>Recognise Phishing, Digital Arrest Scams &amp; Malicious Apps Before You Click</h1>
            <p>
              An accessible, mobile-friendly cybersecurity awareness platform for students and citizens. Learn real red
              flags from CERT-In guidance, inspect suspicious links and messages safely using transparent rules, and
              measure your readiness.
            </p>
            <div className="btn-row">
              <Link to="/url-checker" className="btn btn-primary" style={{ textDecoration: 'none' }}>
                <Link2 size={18} /> Inspect a Link
              </Link>
              <Link to="/message-checker" className="btn btn-ghost-light" style={{ textDecoration: 'none' }}>
                <MessageSquareWarning size={18} /> Inspect a Message
              </Link>
              <Link to="/learn" className="btn btn-ghost-light" style={{ textDecoration: 'none' }}>
                <BookOpen size={18} /> Start Learning
              </Link>
            </div>
          </div>

          <aside className="hero-panel" aria-label="Platform highlights">
            <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', marginBottom: '0.75rem', color: '#ffffff', fontWeight: 700 }}>
              <Lock size={17} color="#38bdf8" /> Privacy-First Safety Platform
            </div>
            <div className="hero-stat-row">
              <span>Threat Modules</span>
              <strong>10 Guided Lessons</strong>
            </div>
            <div className="hero-stat-row">
              <span>Rule-Based Engine</span>
              <strong>18 Lexical &amp; Text Rules</strong>
            </div>
            <div className="hero-stat-row">
              <span>Assessment &amp; Study</span>
              <strong>10-Q Quiz • 12-Q Survey</strong>
            </div>
            <div className="hero-stat-row">
              <span>Safety Guarantee</span>
              <strong>Never Opens URLs / Stores OTPs</strong>
            </div>
          </aside>
        </div>
      </section>

      <div style={{ marginBottom: '1.85rem' }}>
        <h2 style={{ margin: '0 0 0.35rem', fontSize: '1.35rem' }}>Core Threat Categories</h2>
        <p style={{ margin: '0 0 1rem', color: 'var(--muted)', fontSize: '0.94rem' }}>
          Focused on the three highest-impact digital scams targeting students, families, and everyday UPI users.
        </p>

        <div className="grid grid-3">
          <div className="card card-interactive" style={{ display: 'flex', flexDirection: 'column' }}>
            <div className="icon-box" style={{ background: '#eff6ff', color: '#1d4ed8' }}>
              <ShieldAlert size={22} />
            </div>
            <h3 style={{ margin: '0 0 0.35rem' }}>Phishing &amp; Fake Links</h3>
            <p style={{ margin: '0 0 1rem', color: 'var(--muted)', fontSize: '0.92rem', flex: 1 }}>
              Spot lookalike bank domains, urgent KYC/electricity disconnection alerts, and UPI PIN collect-request traps.
            </p>
            <Link to="/learn?category=PHISHING" style={{ fontWeight: 600, display: 'inline-flex', alignItems: 'center', gap: '0.3rem' }}>
              Explore Phishing Lessons <ArrowRight size={15} />
            </Link>
          </div>

          <div className="card card-interactive" style={{ display: 'flex', flexDirection: 'column' }}>
            <div className="icon-box" style={{ background: '#fef2f2', color: '#dc2626' }}>
              <PhoneCall size={22} />
            </div>
            <h3 style={{ margin: '0 0 0.35rem' }}>Digital Arrest Scams</h3>
            <p style={{ margin: '0 0 1rem', color: 'var(--muted)', fontSize: '0.92rem', flex: 1 }}>
              Identify fake police, CBI, TRAI, or customs video calls demanding secrecy and money transfers for "verification".
            </p>
            <Link to="/learn?category=DIGITAL_ARREST" style={{ fontWeight: 600, display: 'inline-flex', alignItems: 'center', gap: '0.3rem' }}>
              Explore Digital Arrest Lessons <ArrowRight size={15} />
            </Link>
          </div>

          <div className="card card-interactive" style={{ display: 'flex', flexDirection: 'column' }}>
            <div className="icon-box" style={{ background: '#fffbeb', color: '#d97706' }}>
              <Smartphone size={22} />
            </div>
            <h3 style={{ margin: '0 0 0.35rem' }}>Malicious Apps &amp; APKs</h3>
            <p style={{ margin: '0 0 1rem', color: 'var(--muted)', fontSize: '0.92rem', flex: 1 }}>
              Avoid sideloaded WhatsApp .apk files, fake loan apps, and AnyDesk/TeamViewer screen-sharing hijack attempts.
            </p>
            <Link to="/learn?category=MALICIOUS_APPS" style={{ fontWeight: 600, display: 'inline-flex', alignItems: 'center', gap: '0.3rem' }}>
              Explore App Safety Lessons <ArrowRight size={15} />
            </Link>
          </div>
        </div>
      </div>

      <div style={{ marginBottom: '1.85rem' }}>
        <h2 style={{ margin: '0 0 0.35rem', fontSize: '1.35rem' }}>Interactive Tools &amp; Community Participation</h2>
        <p style={{ margin: '0 0 1rem', color: 'var(--muted)', fontSize: '0.94rem' }}>
          Designed for smartphones and desktops—scan, learn, and submit responses in under two minutes.
        </p>

        <div className="grid grid-2">
          <div className="card card-interactive">
            <div style={{ display: 'flex', alignItems: 'center', gap: '0.6rem', marginBottom: '0.5rem' }}>
              <div className="icon-box" style={{ background: '#eff6ff', color: '#1d4ed8', marginBottom: 0 }}>
                <HelpCircle size={22} />
              </div>
              <div>
                <h3 style={{ margin: 0 }}>Awareness Quiz (Pre / Post)</h3>
                <small style={{ color: 'var(--muted)' }}>10 scenario-based MCQs with instant explanations</small>
              </div>
            </div>
            <p style={{ margin: '0.6rem 0 1rem', color: 'var(--muted)', fontSize: '0.92rem' }}>
              Test your ability to detect fake links, digital arrest scripts, and unsafe app permissions before and after the session.
            </p>
            <Link to="/quiz" className="btn btn-primary" style={{ textDecoration: 'none' }}>
              Take the Quiz <ArrowRight size={16} />
            </Link>
          </div>

          <div className="card card-interactive">
            <div style={{ display: 'flex', alignItems: 'center', gap: '0.6rem', marginBottom: '0.5rem' }}>
              <div className="icon-box" style={{ background: '#ecfdf5', color: '#059669', marginBottom: 0 }}>
                <ClipboardList size={22} />
              </div>
              <div>
                <h3 style={{ margin: 0 }}>Anonymous Community Survey</h3>
                <small style={{ color: 'var(--muted)' }}>12 quick multiple-choice questions • Zero personal data</small>
              </div>
            </div>
            <p style={{ margin: '0.6rem 0 1rem', color: 'var(--muted)', fontSize: '0.92rem' }}>
              Contribute anonymously to our Bengaluru community awareness study. No names, phone numbers, OTPs, or PINs are collected.
            </p>
            <Link to="/survey" className="btn btn-secondary" style={{ textDecoration: 'none' }}>
              Fill Anonymous Survey <ArrowRight size={16} />
            </Link>
          </div>
        </div>
      </div>

      <section className="card" style={{ background: 'linear-gradient(135deg, #eff6ff 0%, #f8fafc 100%)', borderColor: '#bfdbfe' }}>
        <h3 style={{ margin: '0 0 0.45rem', color: '#1e3a8a' }}>3-Step Golden Safety Rule</h3>
        <div className="grid grid-3" style={{ marginTop: '0.75rem' }}>
          <div>
            <strong>1. Pause Before Acting</strong>
            <p style={{ margin: '0.2rem 0 0', fontSize: '0.88rem', color: 'var(--muted)' }}>
              Urgency ("blocked in 2 hours", "stay on video call") is the #1 weapon scammers use to stop you from thinking.
            </p>
          </div>
          <div>
            <strong>2. Verify Independently</strong>
            <p style={{ margin: '0.2rem 0 0', fontSize: '0.88rem', color: 'var(--muted)' }}>
              Open your bank's official app or call a trusted family member—never use links or phone numbers inside a suspicious message.
            </p>
          </div>
          <div>
            <strong>3. Report Immediately (1930)</strong>
            <p style={{ margin: '0.2rem 0 0', fontSize: '0.88rem', color: 'var(--muted)' }}>
              If fraud or extortion occurs, dial <strong>1930</strong> or submit evidence at{' '}
              <a href="https://cybercrime.gov.in/" target="_blank" rel="noreferrer">cybercrime.gov.in</a>.
            </p>
          </div>
        </div>
      </section>
    </div>
  );
}
