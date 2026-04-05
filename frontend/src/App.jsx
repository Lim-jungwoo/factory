import { useEffect, useState } from 'react';

const initialState = {
  factory: {
    name: 'Factory Management Platform',
    database: 'PostgreSQL',
    backendStatus: 'LOADING',
    frontendStatus: 'BOOTING',
  },
  metrics: [],
};

function App() {
  const [health, setHealth] = useState('Checking');
  const [summary, setSummary] = useState(initialState);
  const [error, setError] = useState('');

  useEffect(() => {
    async function loadDashboard() {
      try {
        const [healthResponse, summaryResponse] = await Promise.all([
          fetch('/api/health'),
          fetch('/api/dashboard/summary'),
        ]);

        if (!healthResponse.ok || !summaryResponse.ok) {
          throw new Error('서버 응답을 불러오지 못했습니다.');
        }

        const healthJson = await healthResponse.json();
        const summaryJson = await summaryResponse.json();

        setHealth(healthJson.data.status);
        setSummary(summaryJson.data);
      } catch (loadError) {
        setError(loadError.message);
      }
    }

    loadDashboard();
  }, []);

  return (
    <main className="app-shell">
      <section className="hero">
        <p className="eyebrow">Smart Factory Base</p>
        <h1>공장 운영 플랫폼 기본 베이스</h1>
        <p className="hero-copy">
          재고, 주문, 생산, 배송 도메인을 한 화면에서 확인할 수 있도록
          Spring API와 React 대시보드를 연결했습니다.
        </p>

        <div className="status-grid">
          <article className="status-card">
            <span>Backend</span>
            <strong>{health}</strong>
          </article>
          <article className="status-card">
            <span>Database</span>
            <strong>{summary.factory.database}</strong>
          </article>
          <article className="status-card">
            <span>Frontend</span>
            <strong>READY</strong>
          </article>
        </div>
      </section>

      <section className="metrics-section">
        <div className="section-heading">
          <h2>운영 현황</h2>
          <p>{summary.factory.name}</p>
        </div>

        {error ? <p className="error-box">{error}</p> : null}

        <div className="metrics-grid">
          {summary.metrics.map((metric) => (
            <article className="metric-card" key={metric.category}>
              <div className="metric-head">
                <span>{metric.category}</span>
                <strong>{metric.total}</strong>
              </div>
              <p>{metric.description}</p>
              <div className="metric-foot">
                <span>Active / Alert</span>
                <strong>{metric.active}</strong>
              </div>
            </article>
          ))}
        </div>
      </section>
    </main>
  );
}

export default App;
