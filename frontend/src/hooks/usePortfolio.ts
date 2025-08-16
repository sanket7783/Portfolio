import { useState, useEffect } from 'react';
import { Profile, Experience, Project, Skills, Education } from '../types';
import { portfolioApi } from '../services/api';

export const usePortfolio = () => {
  const [profile, setProfile] = useState<Profile | null>(null);
  const [experience, setExperience] = useState<Experience[]>([]);
  const [projects, setProjects] = useState<Project[]>([]);
  const [skills, setSkills] = useState<Skills | null>(null);
  const [education, setEducation] = useState<Education[]>([]);
  
  const [loading, setLoading] = useState({
    profile: true,
    experience: true,
    projects: true,
    skills: true,
    education: true,
  });
  
  const [error, setError] = useState<{
    profile: Error | null;
    experience: Error | null;
    projects: Error | null;
    skills: Error | null;
    education: Error | null;
  }>({
    profile: null,
    experience: null,
    projects: null,
    skills: null,
    education: null,
  });

  useEffect(() => {
    const fetchProfile = async () => {
      try {
        const data = await portfolioApi.getProfile();
        setProfile(data);
      } catch (err) {
        setError(prev => ({ ...prev, profile: err as Error }));
      } finally {
        setLoading(prev => ({ ...prev, profile: false }));
      }
    };

    const fetchExperience = async () => {
      try {
        const data = await portfolioApi.getExperience();
        setExperience(data);
      } catch (err) {
        setError(prev => ({ ...prev, experience: err as Error }));
      } finally {
        setLoading(prev => ({ ...prev, experience: false }));
      }
    };

    const fetchProjects = async () => {
      try {
        const data = await portfolioApi.getProjects();
        setProjects(data);
      } catch (err) {
        setError(prev => ({ ...prev, projects: err as Error }));
      } finally {
        setLoading(prev => ({ ...prev, projects: false }));
      }
    };

    const fetchSkills = async () => {
      try {
        const data = await portfolioApi.getSkills();
        setSkills(data);
      } catch (err) {
        setError(prev => ({ ...prev, skills: err as Error }));
      } finally {
        setLoading(prev => ({ ...prev, skills: false }));
      }
    };

    const fetchEducation = async () => {
      try {
        const data = await portfolioApi.getEducation();
        setEducation(data);
      } catch (err) {
        setError(prev => ({ ...prev, education: err as Error }));
      } finally {
        setLoading(prev => ({ ...prev, education: false }));
      }
    };

    fetchProfile();
    fetchExperience();
    fetchProjects();
    fetchSkills();
    fetchEducation();
  }, []);

  const isLoading = Object.values(loading).some(Boolean);
  const hasError = Object.values(error).some(Boolean);

  return {
    profile,
    experience,
    projects,
    skills,
    education,
    loading,
    error,
    isLoading,
    hasError,
  };
}; 