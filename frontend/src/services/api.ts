import axios from 'axios';
import { Profile, Experience, Project, Skills, Education, ContactForm, ContactResponse } from '../types';

const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Portfolio data endpoints
export const portfolioApi = {
  getProfile: async (): Promise<Profile> => {
    const response = await api.get('/portfolio/profile');
    return response.data;
  },

  getExperience: async (): Promise<Experience[]> => {
    const response = await api.get('/portfolio/experience');
    return response.data;
  },

  getProjects: async (): Promise<Project[]> => {
    const response = await api.get('/portfolio/projects');
    return response.data;
  },

  getSkills: async (): Promise<Skills> => {
    const response = await api.get('/portfolio/skills');
    return response.data;
  },

  getEducation: async (): Promise<Education[]> => {
    const response = await api.get('/portfolio/education');
    return response.data;
  },
};

// Contact form endpoints
export const contactApi = {
  submitContact: async (contactData: ContactForm): Promise<ContactResponse> => {
    const response = await api.post('/contact/submit', contactData);
    return response.data;
  },

  getAllContacts: async () => {
    const response = await api.get('/contact/all');
    return response.data;
  },

  getUnreadCount: async () => {
    const response = await api.get('/contact/unread/count');
    return response.data;
  },

  markAsRead: async (id: number) => {
    const response = await api.put(`/contact/${id}/read`);
    return response.data;
  },
};

export default api; 