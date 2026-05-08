import React from 'react';
import { createRoot } from 'react-dom/client';
import App from './App';
import { SocialMediaProvider } from './context/SocialMediaContext';
import './App.css';

const root = createRoot(document.getElementById('root'));
root.render(
  <React.StrictMode>
    <SocialMediaProvider>
      <App />
    </SocialMediaProvider>
  </React.StrictMode>
);
