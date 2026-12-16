import { Link } from 'react-router-dom';
import { ExternalLink, PhoneCall, ShieldCheck } from 'lucide-react';

export default function Footer() {
  return (
    <footer className="site-footer">
      <div className="container">
        <div className="footer-grid">
          <div>
            <div style={{ display: 'flex', alignItems: 'center', gap: '0.55rem', marginBottom: '0.65rem' }}>
              <ShieldCheck size={22} color="#38bdf8" />
              <strong style={{ color: '#ffffff', fontSize: '1.05rem' }}>CyberShield VTU</strong>
            </div>
            <p>
              A community-focused cybersecurity awareness platform built at{' '}
              <strong style={{ color: '#e2e8f0' }}>HKBK College of Engineering, Bengaluru</strong> for VTU Topic 19,
              covering Phishing, Digital Arrest Scams, and Malicious Mobile Applications.
            </p>
            <p style={{ fontSize: '0.8rem', color: '#64748b' }}>
              Educational prototype only: URLs are inspected lexically without visiting them, and raw personal messages
              or OTPs are never stored.
            </p>
          </div>

          <div>
            <h4>Quick Navigation</h4>
            <ul className="footer-links">
              <li><Link to="/learn">Learning Modules</Link></li>
              <li><Link to="/url-checker">Rule-Based URL Checker</Link></li>
              <li><Link to="/message-checker">Message &amp; Call-Script Checker</Link></li>
              <li><Link to="/quiz">Pre / Post Awareness Quiz</Link></li>
              <li><Link to="/survey">Anonymous Community Survey</Link></li>
              <li><Link to="/admin">Admin Analytics</Link></li>
            </ul>
          </div>

          <div>
            <h4>Official Cyber Reporting (India)</h4>
            <div className="footer-helpline-box">
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.45rem', color: '#ffffff', fontWeight: 700, marginBottom: '0.35rem' }}>
                <PhoneCall size={16} color="#38bdf8" /> National Helpline: 1930
              </div>
              <p style={{ margin: '0 0 0.55rem', color: '#cbd5e1', fontSize: '0.82rem' }}>
                Call <strong>1930</strong> immediately if financial fraud occurs to help freeze suspicious transfers.
              </p>
              <div style={{ display: 'grid', gap: '0.3rem', fontSize: '0.82rem' }}>
                <a href="https://cybercrime.gov.in/" target="_blank" rel="noreferrer" style={{ color: '#93c5fd', display: 'inline-flex', alignItems: 'center', gap: '0.3rem' }}>
                  cybercrime.gov.in <ExternalLink size={13} />
                </a>
                <a href="https://www.cert-in.org.in/" target="_blank" rel="noreferrer" style={{ color: '#93c5fd', display: 'inline-flex', alignItems: 'center', gap: '0.3rem' }}>
                  CERT-In Advisories <ExternalLink size={13} />
                </a>
              </div>
            </div>
          </div>
        </div>

        <div className="footer-bottom">
          <span>HKBK College of Engineering, Bengaluru • VTU Topic 19 • React + Spring Boot + PostgreSQL</span>
          <span>Always verify suspicious links &amp; calls independently</span>
        </div>
      </div>
    </footer>
  );
}
