import { useState } from 'react';
import { BarChart3, Lock, RefreshCw } from 'lucide-react';
import { api } from '../api/client.js';

export default function AdminPage() {
  const [username, setUsername] = useState('admin');
  const [password, setPassword] = useState('');
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const fetchStats = async (e) => {
    if (e) e.preventDefault();
    setError('');
    setLoading(true);
    try {
      const data = await api.getAdminStatistics(username, password);
      setStats(data);
    } catch (err) {
      setStats(null);
      setError('Authentication failed or server unreachable. Default local demo credentials: admin / Admin@123');
    } finally {
      setLoading(false);
    }
  };

  const totalScans = (stats?.totalUrlChecks || 0) + (stats?.totalMessageChecks || 0);

  return (
    <div>
      <div className="page-header">
        <h1>Admin Statistics Dashboard</h1>
        <p>Aggregate survey counts, pre/post quiz scores, and anonymized checker usage for project evaluation.</p>
      </div>

      {!stats ? (
        <div className="card" style={{ maxWidth: '440px' }}>
          <h2 style={{ margin: '0 0 0.75rem', fontSize: '1.2rem', display: 'flex', alignItems: 'center', gap: '0.45rem' }}>
            <Lock size={20} color="#1d4ed8" /> Administrator Sign In
          </h2>
          <form onSubmit={fetchStats} className="grid" style={{ gap: '0.75rem' }}>
            <div>
              <label htmlFor="admin-user" style={{ display: 'block', fontWeight: 600, marginBottom: '0.25rem' }}>
                Username
              </label>
              <input
                id="admin-user"
                className="input"
                type="text"
                value={username}
                onChange={(e) => setUsername(e.target.value)}
                required
              />
            </div>
            <div>
              <label htmlFor="admin-pass" style={{ display: 'block', fontWeight: 600, marginBottom: '0.25rem' }}>
                Password
              </label>
              <input
                id="admin-pass"
                className="input"
                type="password"
                placeholder="Enter admin password (demo: Admin@123)"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                required
              />
            </div>
            <button type="submit" className="btn btn-primary" disabled={loading}>
              {loading ? 'Signing in...' : 'View Statistics'}
            </button>
          </form>
          {error && <div className="alert alert-error">{error}</div>}
        </div>
      ) : (
        <div>
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1rem', flexWrap: 'wrap', gap: '0.5rem' }}>
            <span className="badge badge-LOW">Signed in as {username}</span>
            <div className="btn-row">
              <button type="button" className="btn btn-secondary" onClick={() => fetchStats()} disabled={loading}>
                <RefreshCw size={16} /> Refresh
              </button>
              <button type="button" className="btn btn-secondary" onClick={() => setStats(null)}>
                Sign Out
              </button>
            </div>
          </div>

          <div className="grid grid-3" style={{ marginBottom: '1.25rem' }}>
            <div className="card">
              <div className="stat-value">{stats.baselineSurveyRespondents}</div>
              <div className="stat-label">Baseline Survey Respondents</div>
            </div>
            <div className="card">
              <div className="stat-value">{stats.postSessionSurveyRespondents}</div>
              <div className="stat-label">Post-Session Survey Respondents</div>
            </div>
            <div className="card">
              <div className="stat-value">{stats.totalQuizAttempts}</div>
              <div className="stat-label">Total Quiz Attempts</div>
            </div>
          </div>

          <div className="grid grid-2" style={{ marginBottom: '1.25rem' }}>
            <div className="card">
              <h3 style={{ margin: '0 0 0.75rem', display: 'flex', alignItems: 'center', gap: '0.45rem' }}>
                <BarChart3 size={18} color="#1d4ed8" /> Pre vs. Post Quiz Average Score
              </h3>
              <div style={{ marginBottom: '0.85rem' }}>
                <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.9rem' }}>
                  <span>Baseline Average</span>
                  <strong>{stats.baselineAverageQuizPercent}%</strong>
                </div>
                <div className="progress-track">
                  <div className="progress-fill" style={{ width: `${stats.baselineAverageQuizPercent}%`, background: '#64748b' }} />
                </div>
              </div>
              <div>
                <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.9rem' }}>
                  <span>Post-Session Average</span>
                  <strong>{stats.postSessionAverageQuizPercent}%</strong>
                </div>
                <div className="progress-track">
                  <div className="progress-fill" style={{ width: `${stats.postSessionAverageQuizPercent}%`, background: '#059669' }} />
                </div>
              </div>
            </div>

            <div className="card">
              <h3 style={{ margin: '0 0 0.75rem' }}>Anonymized Checker Usage ({totalScans} total)</h3>
              <p style={{ margin: '0 0 0.65rem', fontSize: '0.9rem', color: 'var(--muted)' }}>
                URL Checks: <strong>{stats.totalUrlChecks}</strong> • Message Checks: <strong>{stats.totalMessageChecks}</strong>
              </p>
              {['LOW', 'MEDIUM', 'HIGH'].map((level) => {
                const count = stats.scanCountsByRiskLevel?.[level] || 0;
                const pct = totalScans === 0 ? 0 : Math.round((count * 100) / totalScans);
                return (
                  <div key={level} style={{ marginBottom: '0.55rem' }}>
                    <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.88rem' }}>
                      <span>{level} Indicator Score</span>
                      <strong>{count} ({pct}%)</strong>
                    </div>
                    <div className="progress-track">
                      <div
                        className="progress-fill"
                        style={{
                          width: `${pct}%`,
                          background: level === 'HIGH' ? '#dc2626' : level === 'MEDIUM' ? '#d97706' : '#059669',
                        }}
                      />
                    </div>
                  </div>
                );
              })}
            </div>
          </div>

          <div className="card">
            <h3 style={{ margin: '0 0 0.85rem' }}>Survey Question Breakdown (Aggregate Counts)</h3>
            <div className="grid">
              {stats.surveyBreakdowns.map((qb) => (
                <div key={qb.questionId} style={{ paddingBottom: '0.75rem', borderBottom: '1px solid var(--border)' }}>
                  <strong style={{ fontSize: '0.95rem' }}>{qb.questionId}. {qb.questionText}</strong>
                  <div style={{ display: 'flex', gap: '1.5rem', flexWrap: 'wrap', marginTop: '0.4rem', fontSize: '0.88rem' }}>
                    <div>
                      <span style={{ color: 'var(--muted)' }}>Baseline: </span>
                      {Object.keys(qb.baselineCounts).length === 0
                        ? 'No responses yet'
                        : Object.entries(qb.baselineCounts).map(([ans, cnt]) => `${ans}: ${cnt}`).join(' | ')}
                    </div>
                    <div>
                      <span style={{ color: 'var(--muted)' }}>Post-Session: </span>
                      {Object.keys(qb.postSessionCounts).length === 0
                        ? 'No responses yet'
                        : Object.entries(qb.postSessionCounts).map(([ans, cnt]) => `${ans}: ${cnt}`).join(' | ')}
                    </div>
                  </div>
                </div>
              ))}
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
