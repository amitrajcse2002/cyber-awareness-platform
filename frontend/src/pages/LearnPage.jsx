import { useEffect, useState } from 'react';
import { useSearchParams } from 'react-router-dom';
import { ExternalLink } from 'lucide-react';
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

      {loading && <div className="card">Loading awareness modules...</div>}
      {error && <div className="alert alert-error">{error}</div>}

      {!loading && !error && (
        <div className="grid grid-2">
          {items.map((item) => (
            <article key={item.contentId} className="card" style={{ display: 'flex', flexDirection: 'column', gap: '0.75rem' }}>
              <div>
                <span className="badge badge-category">{item.category.replace('_', ' ')}</span>
                <h2 style={{ margin: '0.45rem 0 0.25rem', fontSize: '1.2rem' }}>{item.title}</h2>
                <p style={{ margin: 0, color: 'var(--muted)', fontSize: '0.92rem' }}>{item.summary}</p>
              </div>

              <p style={{ margin: 0, fontSize: '0.94rem' }}>{item.body}</p>

              <div>
                <strong style={{ fontSize: '0.9rem', color: '#991b1b' }}>Warning Signs (Red Flags):</strong>
                <ul style={{ margin: '0.35rem 0 0', paddingLeft: '1.2rem', fontSize: '0.9rem' }}>
                  {item.redFlags.map((flag, i) => (
                    <li key={i}>{flag}</li>
                  ))}
                </ul>
              </div>

              <div>
                <strong style={{ fontSize: '0.9rem', color: '#065f46' }}>What You Should Do:</strong>
                <ul style={{ margin: '0.35rem 0 0', paddingLeft: '1.2rem', fontSize: '0.9rem' }}>
                  {item.preventionSteps.map((step, i) => (
                    <li key={i}>{step}</li>
                  ))}
                </ul>
              </div>

              {item.sourceUrl && (
                <div style={{ marginTop: 'auto', paddingTop: '0.4rem' }}>
                  <a href={item.sourceUrl} target="_blank" rel="noreferrer" style={{ fontSize: '0.86rem', display: 'inline-flex', alignItems: 'center', gap: '0.3rem' }}>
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
