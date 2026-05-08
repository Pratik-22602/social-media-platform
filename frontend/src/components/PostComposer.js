import React, { useState } from 'react';
import { useSocialMedia } from '../context/SocialMediaContext';

function PostComposer() {
  const [content, setContent] = useState('');
  const { createPost } = useSocialMedia();

  const onSubmit = async (e) => {
    e.preventDefault();
    if (!content.trim()) return;
    await createPost(content.trim());
    setContent('');
  };

  return (
    <form className="composer" onSubmit={onSubmit}>
      <textarea
        value={content}
        onChange={(e) => setContent(e.target.value)}
        placeholder="What is happening today?"
        rows={3}
      />
      <button type="submit">Publish</button>
    </form>
  );
}

export default PostComposer;
