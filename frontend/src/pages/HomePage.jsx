import { Link } from 'react-router-dom';
import {
  ArrowRight,
  BookOpen,
  CheckCircle2,
  ClipboardList,
  Cpu,
  Database,
  GraduationCap,
  HelpCircle,
  Layers,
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
              <GraduationCap size={15} /> HKBK College of Engineering, Bengaluru • VTU Topic 19
            </div>
            <h1>Recognise Phishing, Digital Arrest Scams &amp; Malicious Apps Before You Click</h1>
            <p>
              A mobile-first cybersecurity awareness platform and community study initiative. Explore guided lessons
              grounded in CERT-In advisories, inspect suspicious links and messages safely using transparent rules, and
              evaluate awareness through interactive quizzes and anonymous surveys.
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

      {/* About Project & Institution Overview */}
      <section className="card" style={{ marginBottom: '1.85rem' }}>
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'flex-start', flexWrap: 'wrap', gap: '1rem' }}>
          <div style={{ flex: '1 1 540px' }}>
            <span className="badge badge-category">About This Community Project</span>
            <h2 style={{ margin: '0.5rem 0 0.45rem', fontSize: '1.38rem' }}>
              Bridging Technical Cyber Guidance and Everyday Digital Safety
            </h2>
            <p style={{ margin: '0 0 0.75rem', color: 'var(--muted)', fontSize: '0.94rem' }}>
              Developed under the <strong>VTU Community / Societal Project (Topic 19)</strong> at{' '}
              <strong>HKBK College of Engineering, Nagawara, Bengaluru</strong>, this platform translates official{' '}
              <strong>CERT-In</strong> and <strong>National Cyber Crime Reporting Portal (1930)</strong> guidance into
              accessible education and hands-on inspection tools for students, families, and local residents.
            </p>
            <div className="btn-row" style={{ gap: '0.5rem' }}>
              <span className="tech-pill"><Layers size={14} color="#2563eb" /> React 18 + Vite</span>
              <span className="tech-pill"><Cpu size={14} color="#2563eb" /> Java 21 + Spring Boot 3</span>
              <span className="tech-pill"><Database size={14} color="#059669" /> PostgreSQL</span>
              <span className="tech-pill"><CheckCircle2 size={14} color="#059669" /> 46 Automated Tests</span>
            </div>
          </div>

          <div
            style={{
              flex: '1 1 280px',
              background: 'var(--surface-alt)',
              border: '1px solid var(--border)',
              borderRadius: '12px',
              padding: '0.95rem 1.05rem',
            }}
          >
            <strong style={{ display: 'block', marginBottom: '0.45rem', color: 'var(--navy)' }}>
              Strict Ethical &amp; Safety Boundaries
            </strong>
            <ul style={{ margin: 0, paddingLeft: '1.15rem', fontSize: '0.86rem', color: 'var(--muted)' }}>
              <li style={{ marginBottom: '0.25rem' }}>Never fetches, connects to, or executes submitted URLs</li>
              <li style={{ marginBottom: '0.25rem' }}>Never stores raw user messages, URLs, OTPs, or PINs</li>
              <li>Provides transparent rule indicators—not a claim of 100% fraud detection</li>
            </ul>
          </div>
        </div>
      </section>

      {/* Core Threat Categories */}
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

      {/* How the Platform & Community Workflow Operates */}
      <div style={{ marginBottom: '1.85rem' }}>
        <h2 style={{ margin: '0 0 0.35rem', fontSize: '1.35rem' }}>How the Platform Works</h2>
        <p style={{ margin: '0 0 1rem', color: 'var(--muted)', fontSize: '0.94rem' }}>
          A 4-stage workflow combining public engagement with explainable rule-based analysis.
        </p>

        <div className="grid grid-4">
          <div className="card">
            <div style={{ display: 'flex', alignItems: 'center', gap: '0.6rem', marginBottom: '0.55rem' }}>
              <span className="step-badge">1</span>
              <strong>Baseline Survey</strong>
            </div>
            <p style={{ margin: 0, fontSize: '0.88rem', color: 'var(--muted)' }}>
              12 anonymous multiple-choice questions capture awareness gaps on phishing, digital arrest, and app permissions.
            </p>
          </div>

          <div className="card">
            <div style={{ display: 'flex', alignItems: 'center', gap: '0.6rem', marginBottom: '0.55rem' }}>
              <span className="step-badge">2</span>
              <strong>Guided Learning</strong>
            </div>
            <p style={{ margin: 0, fontSize: '0.88rem', color: 'var(--muted)' }}>
              10 concise lessons explain real red flags, prevention checklists, and official CERT-In &amp; 1930 references.
            </p>
          </div>

          <div className="card">
            <div style={{ display: 'flex', alignItems: 'center', gap: '0.6rem', marginBottom: '0.55rem' }}>
              <span className="step-badge">3</span>
              <strong>Rule Checkers</strong>
            </div>
            <p style={{ margin: 0, fontSize: '0.88rem', color: 'var(--muted)' }}>
              11 URL rules and 7 message rules score inputs (0–100) and highlight exact triggered indicators safely offline.
            </p>
          </div>

          <div className="card">
            <div style={{ display: 'flex', alignItems: 'center', gap: '0.6rem', marginBottom: '0.55rem' }}>
              <span className="step-badge">4</span>
              <strong>Pre/Post Evaluation</strong>
            </div>
            <p style={{ margin: 0, fontSize: '0.88rem', color: 'var(--muted)' }}>
              A 10-question quiz with explanations and an Admin dashboard measure awareness improvement after sessions.
            </p>
          </div>
        </div>
      </div>

      {/* Understanding Risk Indicator Scores */}
      <div style={{ marginBottom: '1.85rem' }}>
        <h2 style={{ margin: '0 0 0.35rem', fontSize: '1.35rem' }}>Understanding Risk Indicator Scores</h2>
        <p style={{ margin: '0 0 1rem', color: 'var(--muted)', fontSize: '0.94rem' }}>
          Both checkers compute a weighted score capped at 100 and explain every matched warning rule.
        </p>

        <div className="grid grid-3">
          <div className="card" style={{ background: 'var(--low-bg)', borderColor: 'var(--low-border)' }}>
            <span className="badge badge-LOW">0 – 19 • Low Indicator Score</span>
            <p style={{ margin: '0.6rem 0 0', fontSize: '0.89rem', color: '#064e3b' }}>
              Few configured warning patterns detected. <strong>Not proof of safety</strong>—always verify links or
              payment requests independently.
            </p>
          </div>

          <div className="card" style={{ background: 'var(--med-bg)', borderColor: 'var(--med-border)' }}>
            <span className="badge badge-MEDIUM">20 – 49 • Medium Indicator Score</span>
            <p style={{ margin: '0.6rem 0 0', fontSize: '0.89rem', color: '#78350f' }}>
              Some suspicious patterns found (such as shortened links, urgency, or unfamiliar domains). Verify through an
              official app or helpline before acting.
            </p>
          </div>

          <div className="card" style={{ background: 'var(--high-bg)', borderColor: 'var(--high-border)' }}>
            <span className="badge badge-HIGH">50 – 100 • High Indicator Score</span>
            <p style={{ margin: '0.6rem 0 0', fontSize: '0.89rem', color: '#7f1d1d' }}>
              Multiple or severe indicators detected (e.g., OTP request, IP host, Digital Arrest coercion, or .apk lure).
              Do not click, install, or transfer funds.
            </p>
          </div>
        </div>
      </div>

      {/* Interactive Tools & Community Participation */}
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
