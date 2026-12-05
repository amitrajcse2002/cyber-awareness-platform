import { useEffect, useState } from 'react';
import { CheckCircle2, Shield } from 'lucide-react';
import { api } from '../api/client.js';

export default function SurveyPage() {
  const [questions, setQuestions] = useState([]);
  const [answers, setAnswers] = useState({});
  const [surveyPhase, setSurveyPhase] = useState('BASELINE');
  const [submitted, setSubmitted] = useState(null);
  const [loading, setLoading] = useState(true);
  const [submitting, setSubmitting] = useState(false);
  const [error, setError] = useState('');

  useEffect(() => {
    api.getSurveyQuestions()
      .then(setQuestions)
      .catch((err) => setError(err.message))
      .finally(() => setLoading(false));
  }, []);

  const handleSelect = (qId, value) => {
    setAnswers((prev) => ({ ...prev, [qId]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    if (Object.keys(answers).length === 0) {
      setError('Please answer at least one survey question before submitting.');
      return;
    }

    setSubmitting(true);
    try {
      const res = await api.submitSurvey(answers, surveyPhase);
      setSubmitted(res);
      window.scrollTo({ top: 0, behavior: 'smooth' });
    } catch (err) {
      setError(err.message);
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <div>
      <div className="page-header">
        <h1>Anonymous Community Awareness Survey</h1>
        <p>
          Part of our VTU community field study in Bengaluru. Participation is completely voluntary and anonymous.
        </p>
      </div>

      <div className="alert alert-info" style={{ marginTop: 0, marginBottom: '1rem', display: 'flex', gap: '0.5rem' }}>
        <Shield size={18} style={{ flexShrink: 0, marginTop: '2px' }} />
        <span>
          <strong>Privacy Notice:</strong> Do not share your name, phone number, Aadhaar, bank details, OTPs, or PINs.
          You may skip any question. Only aggregate counts are used in the academic report.
        </span>
      </div>

      {loading && <div className="card">Loading survey questions...</div>}
      {error && <div className="alert alert-error">{error}</div>}

      {submitted && (
        <div className="card">
          <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', color: '#065f46' }}>
            <CheckCircle2 size={24} />
            <h2 style={{ margin: 0 }}>Thank You!</h2>
          </div>
          <p style={{ margin: '0.6rem 0' }}>{submitted.message}</p>
          <p style={{ margin: '0 0 1rem', color: 'var(--muted)', fontSize: '0.9rem' }}>
            Phase: <strong>{submitted.surveyPhase}</strong> • Answers recorded: <strong>{submitted.answersRecorded}</strong>
          </p>
          <button
            type="button"
            className="btn btn-secondary"
            onClick={() => {
              setAnswers({});
              setSubmitted(null);
            }}
          >
            Submit Another Response
          </button>
        </div>
      )}

      {!loading && !submitted && (
        <form onSubmit={handleSubmit}>
          <div className="card" style={{ marginBottom: '1rem', display: 'flex', justifyContent: 'space-between', alignItems: 'center', flexWrap: 'wrap', gap: '0.75rem' }}>
            <div>
              <strong>Survey Collection Phase</strong>
              <div style={{ fontSize: '0.86rem', color: 'var(--muted)' }}>
                Choose Baseline for initial field responses, or Post-Session after the awareness demo.
              </div>
            </div>
            <select
              className="select"
              style={{ width: 'auto', minWidth: '210px' }}
              value={surveyPhase}
              onChange={(e) => setSurveyPhase(e.target.value)}
            >
              <option value="BASELINE">Baseline Field Survey</option>
              <option value="POST_SESSION">Post-Session Survey</option>
            </select>
          </div>

          <div className="grid">
            {questions.map((q) => (
              <div key={q.questionId} className="card">
                <h3 style={{ margin: '0 0 0.6rem', fontSize: '1.02rem' }}>
                  {q.displayOrder}. {q.questionText}
                </h3>
                <div>
                  {q.options.map((opt) => {
                    const selected = answers[q.questionId] === opt;
                    return (
                      <label key={opt} className={`option-label${selected ? ' selected' : ''}`}>
                        <input
                          type="radio"
                          name={`survey-${q.questionId}`}
                          checked={selected}
                          onChange={() => handleSelect(q.questionId, opt)}
                        />
                        <span>{opt}</span>
                      </label>
                    );
                  })}
                </div>
              </div>
            ))}
          </div>

          <div style={{ marginTop: '1.25rem' }}>
            <button type="submit" className="btn btn-primary" disabled={submitting}>
              {submitting ? 'Submitting...' : `Submit Survey (${Object.keys(answers).length}/${questions.length} answered)`}
            </button>
          </div>
        </form>
      )}
    </div>
  );
}
