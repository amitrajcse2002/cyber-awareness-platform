import { useState } from 'react';
import { MessageSquareWarning, Search } from 'lucide-react';
import { api } from '../api/client.js';
import AnalysisResultCard from '../components/AnalysisResultCard.jsx';

const SAMPLE_MESSAGES = [
  {
    label: 'Fake KYC + OTP SMS',
    value: 'Dear customer, your bank KYC is expired and account will be blocked within 2 hours. Click http://sbi-kyc.xyz and share OTP immediately.',
  },
  {
    label: 'Digital Arrest Script',
    value: 'This is CBI Cyber Crime Cell. An illegal FedEx parcel in your Aadhaar was seized by customs for money laundering. Stay on Skype video call for digital arrest, do not tell family, and transfer immediately to verification account.',
  },
  {
    label: 'Malicious APK / AnyDesk',
    value: 'Install RTO_Challan.apk using unknown sources or download AnyDesk and share the code to receive your refund.',
  },
  {
    label: 'Normal College Message',
    value: 'Reminder: Our VTU community project review meeting is tomorrow at 10 AM in Seminar Hall.',
  },
];

export default function MessageCheckerPage() {
  const [message, setMessage] = useState('');
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const handleAnalyze = async (e) => {
    e.preventDefault();
    setError('');
    setResult(null);
    if (!message.trim()) {
      setError('Please enter a sample SMS, WhatsApp, or call-script text to inspect.');
      return;
    }

    setLoading(true);
    try {
      const data = await api.analyzeMessage(message);
      setResult(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div>
      <div className="page-header">
        <h1>Suspicious Message &amp; Call-Script Checker</h1>
        <p>
          Checks text for phishing lures, OTP/PIN requests, digital-arrest coercion, and APK/screen-sharing indicators.
          Do <strong>not</strong> paste real passwords, OTPs, or personal bank numbers.
        </p>
      </div>

      <div className="card">
        <form onSubmit={handleAnalyze}>
          <label htmlFor="message-input" style={{ display: 'block', fontWeight: 600, marginBottom: '0.5rem' }}>
            Paste sample SMS, WhatsApp, or email text
          </label>
          <textarea
            id="message-input"
            className="textarea"
            placeholder="Paste a suspicious message or select a synthetic example below..."
            value={message}
            onChange={(e) => setMessage(e.target.value)}
          />
          <div style={{ marginTop: '0.75rem', display: 'flex', justifyContent: 'space-between', alignItems: 'center', flexWrap: 'wrap', gap: '0.75rem' }}>
            <button type="submit" className="btn btn-primary" disabled={loading}>
              <Search size={18} /> {loading ? 'Inspecting...' : 'Inspect Message'}
            </button>
            <small style={{ color: 'var(--muted)' }}>
              Privacy note: Raw message text is not stored in the database.
            </small>
          </div>
        </form>

        <div style={{ marginTop: '1rem' }}>
          <small style={{ color: 'var(--muted)', display: 'block', marginBottom: '0.4rem' }}>
            <MessageSquareWarning size={14} style={{ verticalAlign: 'text-bottom' }} /> Load a synthetic test example:
          </small>
          <div className="btn-row">
            {SAMPLE_MESSAGES.map((sample) => (
              <button
                key={sample.label}
                type="button"
                className="btn btn-chip"
                onClick={() => {
                  setMessage(sample.value);
                  setError('');
                }}
              >
                {sample.label}
              </button>
            ))}
          </div>
        </div>

        {error && <div className="alert alert-error">{error}</div>}
      </div>

      <AnalysisResultCard result={result} />
    </div>
  );
}
