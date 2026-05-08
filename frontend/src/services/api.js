import axios from 'axios';

const api = axios.create({
  baseURL: '/api',
  timeout: 10000
});

export const fetchPostsApi = () => api.get('/posts');
export const createPostApi = (payload) => api.post('/posts', payload);
export const fetchNotificationsApi = (userId) => api.get(`/notifications/${userId}`);
export const fetchUsersApi = () => api.get('/users');

export default api;
