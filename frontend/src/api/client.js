const API_BASE = import.meta.env.VITE_API_BASE_URL || '/api';

async function request(path, options = {}) {
  const response = await fetch(`${API_BASE}${path}`, {
    headers: {
      'Content-Type': 'application/json',
      ...(options.headers || {}),
    },
    ...options,
  });

  const text = await response.text();
  const data = text ? JSON.parse(text) : null;

  if (!response.ok) {
    const errorMsg = data?.error || data?.message || `Request failed (${response.status})`;
    throw new Error(errorMsg);
  }
  return data;
}

export const api = {
  getAwareness: (category = 'ALL') =>
    request(`/awareness${category && category !== 'ALL' ? `?category=${encodeURIComponent(category)}` : ''}`),

  analyzeUrl: (url) =>
    request('/analyze/url', {
      method: 'POST',
      body: JSON.stringify({ url }),
    }),

  analyzeMessage: (message) =>
    request('/analyze/message', {
      method: 'POST',
      body: JSON.stringify({ message }),
    }),

  getQuizQuestions: () => request('/quiz'),

  submitQuiz: (answers, quizPhase) =>
    request('/quiz/submit', {
      method: 'POST',
      body: JSON.stringify({ answers, quizPhase }),
    }),

  getSurveyQuestions: () => request('/survey/questions'),

  submitSurvey: (answers, surveyPhase) =>
    request('/survey', {
      method: 'POST',
      body: JSON.stringify({ answers, surveyPhase }),
    }),

  getAdminStatistics: (username, password) => {
    const token = btoa(`${username}:${password}`);
    return request('/admin/statistics', {
      headers: {
        Authorization: `Basic ${token}`,
      },
    });
  },
};
