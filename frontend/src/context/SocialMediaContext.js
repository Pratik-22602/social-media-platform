import React, { createContext, useContext, useEffect, useReducer } from 'react';
import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';
import { createPostApi, fetchNotificationsApi, fetchPostsApi, fetchUsersApi } from '../services/api';

const SocialMediaContext = createContext(null);

const initialState = {
  user: { id: 1, username: 'alice' },
  users: [],
  posts: [],
  notifications: [],
  isLoading: false,
  error: null
};

function reducer(state, action) {
  switch (action.type) {
    case 'FETCH_REQUEST':
      return { ...state, isLoading: true, error: null };
    case 'FETCH_POSTS_SUCCESS':
      return { ...state, isLoading: false, posts: action.payload };
    case 'FETCH_USERS_SUCCESS':
      return { ...state, users: action.payload };
    case 'FETCH_NOTIFICATIONS_SUCCESS':
      return { ...state, notifications: action.payload };
    case 'ADD_POST':
      return { ...state, posts: [action.payload, ...state.posts] };
    case 'ADD_NOTIFICATION':
      return { ...state, notifications: [action.payload, ...state.notifications] };
    case 'FETCH_FAILURE':
      return { ...state, isLoading: false, error: action.payload };
    default:
      return state;
  }
}

export function SocialMediaProvider({ children }) {
  const [state, dispatch] = useReducer(reducer, initialState);

  const fetchPosts = async () => {
    dispatch({ type: 'FETCH_REQUEST' });
    try {
      const response = await fetchPostsApi();
      dispatch({ type: 'FETCH_POSTS_SUCCESS', payload: response.data });
    } catch (error) {
      dispatch({ type: 'FETCH_FAILURE', payload: error.message });
    }
  };

  const fetchUsers = async () => {
    try {
      const response = await fetchUsersApi();
      dispatch({ type: 'FETCH_USERS_SUCCESS', payload: response.data });
    } catch (error) {
      dispatch({ type: 'FETCH_FAILURE', payload: error.message });
    }
  };

  const fetchNotifications = async () => {
    try {
      const response = await fetchNotificationsApi(state.user.id);
      dispatch({ type: 'FETCH_NOTIFICATIONS_SUCCESS', payload: response.data });
    } catch (error) {
      dispatch({ type: 'FETCH_FAILURE', payload: error.message });
    }
  };

  const createPost = async (content) => {
    try {
      const payload = { content, authorId: state.user.id, authorName: state.user.username };
      const response = await createPostApi(payload);
      dispatch({ type: 'ADD_POST', payload: response.data });
    } catch (error) {
      dispatch({ type: 'FETCH_FAILURE', payload: error.message });
    }
  };

  useEffect(() => {
    fetchPosts();
    fetchUsers();
    fetchNotifications();
  }, []);

  useEffect(() => {
    const client = new Client({
      webSocketFactory: () => new SockJS('/ws-notifications'),
      reconnectDelay: 5000,
      onConnect: () => {
        client.subscribe(`/topic/notifications/${state.user.id}`, (message) => {
          dispatch({ type: 'ADD_NOTIFICATION', payload: JSON.parse(message.body) });
        });
      }
    });

    client.activate();
    return () => client.deactivate();
  }, [state.user.id]);

  return (
    <SocialMediaContext.Provider value={{ state, fetchPosts, createPost }}>
      {children}
    </SocialMediaContext.Provider>
  );
}

export const useSocialMedia = () => useContext(SocialMediaContext);
