import React from 'react';
import PostComposer from './components/PostComposer';
import PostFeed from './components/PostFeed';
import NotificationPanel from './components/NotificationPanel';
import { useSocialMedia } from './context/SocialMediaContext';

function App() {
  const { state } = useSocialMedia();

  return (
    <div className="app-shell">
      <header className="app-header">
        <h1>Microservices Social Platform</h1>
        <p>Gateway + Eureka + RabbitMQ + WebSocket + Distributed Tracing</p>
      </header>

      <main className="layout-grid">
        <section className="left-column">
          <PostComposer />
          <PostFeed />
        </section>
        <aside className="right-column">
          <section className="card">
            <h2>User</h2>
            <p>@{state.user.username}</p>
            <p>Users discovered: {state.users.length}</p>
          </section>
          <NotificationPanel />
        </aside>
      </main>
    </div>
  );
}

export default App;
