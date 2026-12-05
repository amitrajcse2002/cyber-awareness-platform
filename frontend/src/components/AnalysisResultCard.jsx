import { AlertTriangle, CheckCircle2, Info, ShieldCheck } from 'lucide-react';

export default function AnalysisResultCard({ result }) {
  if (!result) return null;

  const badgeClass = `badge badge-${result.riskLevel}`;

  return (
    <div className="card" style={{ marginTop: '1.25rem' }}>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', flexWrap: 'wrap', gap: '0.75rem' }}>
        <div>
          <span className={badgeClass}>{result.riskLabel}</span>
          <h2 style={{ margin: '0.45rem 0 0.25rem', fontSize: '1.3rem' }}>
            Indicator Score: {result.score} / 100
          </h2>
        </div>
        <div style={{ minWidth: '180px', flex: '0 1 240px' }}>
          <div className="progress-track">
            <div
              className="progress-fill"
              style={{
                width: `${result.score}%`,
                background:
                  result.riskLevel === 'HIGH'
                    ? '#dc2626'
                    : result.riskLevel === 'MEDIUM'
                    ? '#d97706'
                    : '#059669',
              }}
            />
          </div>
          <small style={{ color: 'var(--muted)' }}>{result.interpretation}</small>
        </div>
      </div>

      <hr style={{ border: 'none', borderTop: '1px solid var(--border)', margin: '1rem 0' }} />

      <h3 style={{ margin: '0 0 0.65rem', fontSize: '1.05rem', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
        <AlertTriangle size={18} color="#d97706" />
        Detected Warning Indicators ({result.matchedIndicators.length})
      </h3>

      {result.matchedIndicators.length === 0 ? (
        <div className="alert alert-info" style={{ marginTop: 0 }}>
          <CheckCircle2 size={16} style={{ verticalAlign: 'text-bottom', marginRight: '0.4rem' }} />
          No configured warning patterns matched. Remember: this does not guarantee safety—always verify independently.
        </div>
      ) : (
        <div>
          {result.matchedIndicators.map((ind) => (
            <div key={ind.ruleId} className="indicator-item">
              <div style={{ display: 'flex', justifyContent: 'space-between', gap: '0.5rem', flexWrap: 'wrap' }}>
                <strong>
                  [{ind.ruleId}] {ind.title}
                </strong>
                <span className="badge badge-category">+{ind.points} pts</span>
              </div>
              <p style={{ margin: '0.3rem 0 0', fontSize: '0.9rem', color: 'var(--muted)' }}>
                {ind.explanation}
              </p>
            </div>
          ))}
        </div>
      )}

      <h3 style={{ margin: '1.1rem 0 0.5rem', fontSize: '1.05rem', display: 'flex', alignItems: 'center', gap: '0.4rem' }}>
        <ShieldCheck size={18} color="#059669" />
        Recommended Safety Actions
      </h3>
      <ul style={{ margin: 0, paddingLeft: '1.2rem' }}>
        {result.safetyAdvice.map((tip, idx) => (
          <li key={idx} style={{ marginBottom: '0.3rem', fontSize: '0.94rem' }}>
            {tip}
          </li>
        ))}
      </ul>

      <div className="alert alert-info" style={{ display: 'flex', gap: '0.5rem', alignItems: 'flex-start' }}>
        <Info size={18} style={{ flexShrink: 0, marginTop: '2px' }} />
        <span>{result.disclaimer}</span>
      </div>
    </div>
  );
}
