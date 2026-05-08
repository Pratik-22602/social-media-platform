import React from 'react';
import { useSocialMedia } from '../context/SocialMediaContext';
import { formatDateTime } from '../utils/formatters';

function PostFeed() {
  const { state } = useSocialMedia();

  return (
    <section className="card">
      <h2>Live Feed</h2>
      {state.posts.length === 0 && <p>No posts yet.</p>}
      {state.posts.map((post) => (
        <article key={post.id} className="post-item">
          <header>
            <strong>@{post.authorName}</strong>
            <span>{formatDateTime(post.createdAt)}</span>
          </header>
          <p>{post.content}</p>
        </article>
      ))}
    </section>
  );
}

export default PostFeed;
