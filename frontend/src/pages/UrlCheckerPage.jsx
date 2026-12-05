import { useState } from 'react';
import { Link2, Search } from 'lucide-react';
import { api } from '../api/client.js';
import AnalysisResultCard from '../components/AnalysisResultCard.jsx';

const SAMPLE_URLS = [
  { label: 'Fake IP + KYC Link', value: 'http://192.168.1.45/sbi-kyc-verify' },
  { label: 'Lookalike @ + .xyz', value: 'https://sbi.co.in@verify-pan-update.xyz/login' },
  { label: 'Shortened URL', value: 'https://bit.ly/3xFakeUpiRefund' },
  { label: 'APK Download Link', value: 'https://portal-traffic.example.com/RTO_Challan.apk' },
  { label: 'Official Portal', value: 'https://cybercrime.gov.in/' },
];

export default function UrlCheckerPage() {
  const [url, setUrl] = useState('');
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const handleAnalyze = async (e) => {
    e.preventDefault();
    setError('');
    setResult(null);
    if (!url.trim()) {
      setError('Please enter a URL string to inspect.');
      return;
    }

    setLoading(true);
    try {
      const data = await api.analyzeUrl(url);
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
        <h1>Rule-Based URL Checker</h1>
        <p>
          Inspects link text purely by structure and lexical patterns. Submitted URLs are{' '}
          <strong>never visited, resolved, or downloaded</strong>.
        </p>
      </div>

      <div className="card">
        <form onSubmit={handleAnalyze}>
          <label htmlFor="url-input" style={{ display: 'block', fontWeight: 600, marginBottom: '0.5rem' }}>
            Paste a URL to inspect (text only)
          </label>
          <div style={{ display: 'flex', gap: '0.6rem', flexWrap: 'wrap' }}>
            <input
              id="url-input"
              className="input"
              style={{ flex: '1 1 300px' }}
              type="text"
              placeholder="e.g., http://192.168.1.10/verify-kyc or https://example.com"
              value={url}
              onChange={(e) => setUrl(e.target.value)}
            />
            <button type="submit" className="btn btn-primary" disabled={loading}>
              <Search size={18} /> {loading ? 'Inspecting...' : 'Inspect URL'}
            </button>
          </div>
        </form>

        <div style={{ marginTop: '0.9rem' }}>
          <small style={{ color: 'var(--muted)', display: 'block', marginBottom: '0.4rem' }}>
            <Link2 size={14} style={{ verticalAlign: 'text-bottom' }} /> Load a synthetic test example:
          </small>
          <div className="btn-row">
            {SAMPLE_URLS.map((sample) => (
              <button
                key={sample.label}
                type="button"
                className="btn btn-chip"
                onClick={() => {
                  setUrl(sample.value);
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
