import React from 'react';
import { useSocialMedia } from '../context/SocialMediaContext';
import { formatDateTime } from '../utils/formatters';

function NotificationPanel() {
  const { state } = useSocialMedia();

  return (
    <section className="card">
      <h2>Notifications</h2>
      {state.notifications.length === 0 && <p>No notifications yet.</p>}
      {state.notifications.map((n) => (
        <article key={n.id} className="notification-item">
          <p>{n.message}</p>
          <span>{formatDateTime(n.createdAt)}</span>
        </article>
      ))}
    </section>
  );
}

export default NotificationPanel;
