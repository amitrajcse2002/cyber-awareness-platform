import { useEffect, useState } from 'react';
import { CheckCircle2, RotateCcw, XCircle } from 'lucide-react';
import { api } from '../api/client.js';

export default function QuizPage() {
  const [questions, setQuestions] = useState([]);
  const [answers, setAnswers] = useState({});
  const [quizPhase, setQuizPhase] = useState('BASELINE');
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(true);
  const [submitting, setSubmitting] = useState(false);
  const [error, setError] = useState('');

  useEffect(() => {
    api.getQuizQuestions()
      .then(setQuestions)
      .catch((err) => setError(err.message))
      .finally(() => setLoading(false));
  }, []);

  const handleSelect = (qId, optionKey) => {
    setAnswers((prev) => ({ ...prev, [qId]: optionKey }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    if (Object.keys(answers).length === 0) {
      setError('Please answer at least one question before submitting.');
      return;
    }

    setSubmitting(true);
    try {
      const data = await api.submitQuiz(answers, quizPhase);
      setResult(data);
      window.scrollTo({ top: 0, behavior: 'smooth' });
    } catch (err) {
      setError(err.message);
    } finally {
      setSubmitting(false);
    }
  };

  const resetQuiz = () => {
    setAnswers({});
    setResult(null);
    setError('');
  };

  return (
    <div>
      <div className="page-header">
        <h1>Cyber Security Awareness Quiz</h1>
        <p>Test your ability to spot phishing, digital arrest scams, malicious apps, and reporting steps.</p>
      </div>

      {loading && <div className="card">Loading quiz questions...</div>}
      {error && <div className="alert alert-error">{error}</div>}

      {result && (
        <div className="card" style={{ marginBottom: '1.25rem' }}>
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', flexWrap: 'wrap', gap: '0.75rem' }}>
            <div>
              <span className="badge badge-category">{result.quizPhase.replace('_', ' ')}</span>
              <h2 style={{ margin: '0.4rem 0 0.2rem' }}>
                Your Score: {result.score} / {result.totalQuestions} ({result.percentage}%)
              </h2>
            </div>
            <button type="button" className="btn btn-secondary" onClick={resetQuiz}>
              <RotateCcw size={16} /> Retake Quiz
            </button>
          </div>

          <hr style={{ border: 'none', borderTop: '1px solid var(--border)', margin: '1rem 0' }} />

          <div className="grid">
            {result.feedback.map((item, idx) => (
              <div
                key={item.questionId}
                className="card"
                style={{
                  background: item.correct ? 'var(--low-bg)' : 'var(--high-bg)',
                  borderColor: item.correct ? 'var(--low-border)' : 'var(--high-border)',
                  boxShadow: 'none',
                }}
              >
                <div style={{ display: 'flex', alignItems: 'center', gap: '0.45rem', fontWeight: 700 }}>
                  {item.correct ? <CheckCircle2 size={18} color="#059669" /> : <XCircle size={18} color="#dc2626" />}
                  <span>Q{idx + 1}. {item.questionText}</span>
                </div>
                <p style={{ margin: '0.4rem 0 0.2rem', fontSize: '0.9rem' }}>
                  Your answer: <strong>{item.selectedOption}</strong> | Correct answer: <strong>{item.correctOption}</strong>
                </p>
                <p style={{ margin: 0, fontSize: '0.9rem', color: 'var(--muted)' }}>{item.explanation}</p>
              </div>
            ))}
          </div>
        </div>
      )}

      {!loading && !result && (
        <form onSubmit={handleSubmit}>
          <div className="card" style={{ marginBottom: '1rem', display: 'flex', justifyContent: 'space-between', alignItems: 'center', flexWrap: 'wrap', gap: '0.75rem' }}>
            <div>
              <strong>Assessment Phase</strong>
              <div style={{ fontSize: '0.86rem', color: 'var(--muted)' }}>
                Select whether this attempt is before (Baseline) or after (Post-Session) the awareness briefing.
              </div>
            </div>
            <select
              className="select"
              style={{ width: 'auto', minWidth: '210px' }}
              value={quizPhase}
              onChange={(e) => setQuizPhase(e.target.value)}
            >
              <option value="BASELINE">Baseline (Pre-Session)</option>
              <option value="POST_SESSION">Post-Session Assessment</option>
            </select>
          </div>

          <div className="grid">
            {questions.map((q, idx) => (
              <div key={q.questionId} className="card">
                <div style={{ marginBottom: '0.55rem' }}>
                  <span className="badge badge-category">{q.category.replace('_', ' ')}</span>
                  <h3 style={{ margin: '0.4rem 0 0', fontSize: '1.03rem' }}>
                    {idx + 1}. {q.questionText}
                  </h3>
                </div>
                <div>
                  {Object.entries(q.options).map(([optKey, optText]) => {
                    const selected = answers[q.questionId] === optKey;
                    return (
                      <label key={optKey} className={`option-label${selected ? ' selected' : ''}`}>
                        <input
                          type="radio"
                          name={`quiz-${q.questionId}`}
                          checked={selected}
                          onChange={() => handleSelect(q.questionId, optKey)}
                        />
                        <span>
                          <strong>{optKey}.</strong> {optText}
                        </span>
                      </label>
                    );
                  })}
                </div>
              </div>
            ))}
          </div>

          <div style={{ marginTop: '1.25rem' }}>
            <button type="submit" className="btn btn-primary" disabled={submitting}>
              {submitting ? 'Submitting...' : `Submit Quiz (${Object.keys(answers).length}/${questions.length} answered)`}
            </button>
          </div>
        </form>
      )}
    </div>
  );
}
