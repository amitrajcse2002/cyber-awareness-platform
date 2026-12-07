import { useEffect, useState } from 'react';
import { BookOpen, ExternalLink } from 'lucide-react';
import { useSearchParams } from 'react-router-dom';
import { api } from '../api/client.js';

const CATEGORIES = [
  { key: 'ALL', label: 'All Topics' },
  { key: 'PHISHING', label: 'Phishing' },
  { key: 'DIGITAL_ARREST', label: 'Digital Arrest' },
  { key: 'MALICIOUS_APPS', label: 'Malicious Apps' },
];

export default function LearnPage() {
  const [searchParams, setSearchParams] = useSearchParams();
  const activeCategory = searchParams.get('category') || 'ALL';
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    let cancelled = false;
    setLoading(true);
    setError('');

    api.getAwareness(activeCategory)
      .then((data) => {
        if (!cancelled) setItems(data);
      })
      .catch((err) => {
        if (!cancelled) setError(err.message);
      })
      .finally(() => {
        if (!cancelled) setLoading(false);
      });

    return () => {
      cancelled = true;
    };
  }, [activeCategory]);

  const selectCategory = (cat) => {
    if (cat === 'ALL') {
      setSearchParams({});
    } else {
      setSearchParams({ category: cat });
    }
  };

  return (
    <div>
      <div className="page-header">
        <h1>Cyber Security Awareness Modules</h1>
        <p>Practical red flags and prevention steps grounded in CERT-In and National Cyber Crime Portal guidance.</p>
      </div>

      <div className="btn-row" style={{ marginBottom: '1.25rem' }}>
        {CATEGORIES.map((cat) => (
          <button
            key={cat.key}
            type="button"
            onClick={() => selectCategory(cat.key)}
            className={`btn ${activeCategory === cat.key ? 'btn-primary' : 'btn-secondary'}`}
          >
            {cat.label}
          </button>
        ))}
      </div>

      {loading && (
        <div className="card">
          <BookOpen size={18} style={{ verticalAlign: 'text-bottom', marginRight: '0.45rem' }} />
          Loading awareness modules (free server may take ~30–50s if waking from sleep)...
        </div>
      )}
      {error && <div className="alert alert-error">{error}</div>}

      {!loading && !error && (
        <div className="grid grid-2">
          {items.map((item) => (
            <article key={item.contentId} className="card card-interactive" style={{ display: 'flex', flexDirection: 'column', gap: '0.75rem' }}>
              <div>
                <span className="badge badge-category">{item.category.replace('_', ' ')}</span>
                <h2 style={{ margin: '0.5rem 0 0.25rem', fontSize: '1.18rem' }}>{item.title}</h2>
                <p style={{ margin: 0, color: 'var(--muted)', fontSize: '0.92rem' }}>{item.summary}</p>
              </div>

              <p style={{ margin: 0, fontSize: '0.94rem' }}>{item.body}</p>

              <div style={{ background: '#fef2f2', border: '1px solid #fecaca', borderRadius: '10px', padding: '0.75rem 0.9rem' }}>
                <strong style={{ fontSize: '0.88rem', color: '#991b1b' }}>Warning Signs (Red Flags)</strong>
                <ul style={{ margin: '0.35rem 0 0', paddingLeft: '1.15rem', fontSize: '0.88rem', color: '#7f1d1d' }}>
                  {item.redFlags.map((flag, i) => (
                    <li key={i} style={{ marginBottom: '0.2rem' }}>{flag}</li>
                  ))}
                </ul>
              </div>

              <div style={{ background: '#ecfdf5', border: '1px solid #a7f3d0', borderRadius: '10px', padding: '0.75rem 0.9rem' }}>
                <strong style={{ fontSize: '0.88rem', color: '#065f46' }}>What You Should Do</strong>
                <ul style={{ margin: '0.35rem 0 0', paddingLeft: '1.15rem', fontSize: '0.88rem', color: '#064e3b' }}>
                  {item.preventionSteps.map((step, i) => (
                    <li key={i} style={{ marginBottom: '0.2rem' }}>{step}</li>
                  ))}
                </ul>
              </div>

              {item.sourceUrl && (
                <div style={{ marginTop: 'auto', paddingTop: '0.35rem' }}>
                  <a href={item.sourceUrl} target="_blank" rel="noreferrer" style={{ fontSize: '0.86rem', fontWeight: 600, display: 'inline-flex', alignItems: 'center', gap: '0.3rem' }}>
                    Official Reference <ExternalLink size={14} />
                  </a>
                </div>
              )}
            </article>
          ))}
        </div>
      )}
    </div>
  );
}
