import React from 'react';
import { motion } from 'framer-motion';
import { Skills as SkillsType } from '../types';

interface SkillsProps {
  skills: SkillsType | null;
  loading: boolean;
}

const Skills: React.FC<SkillsProps> = ({ skills, loading }) => {
  if (loading) {
    return (
      <section id="skills" className="section-padding">
        <div className="container-custom">
          <div className="animate-pulse">
            <div className="h-8 bg-secondary-200 dark:bg-secondary-700 rounded w-1/4 mx-auto mb-8"></div>
            <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
              {[1, 2, 3, 4, 5, 6].map((i) => (
                <div key={i} className="h-32 bg-secondary-200 dark:bg-secondary-700 rounded"></div>
              ))}
            </div>
          </div>
        </div>
      </section>
    );
  }

  if (!skills) return null;

  const skillCategories = [
    { title: 'Programming Languages', skills: skills.languages, color: 'primary' },
    { title: 'Frameworks & Libraries', skills: skills.frameworks, color: 'accent' },
    { title: 'Databases', skills: skills.databases, color: 'secondary' },
    { title: 'DevOps & Tools', skills: skills.devops, color: 'primary' },
    { title: 'Cloud & Platforms', skills: skills.cloud, color: 'accent' },
    { title: 'Methodologies', skills: skills.methodologies, color: 'secondary' },
  ];

  const getLevelColor = (level: string) => {
    switch (level.toLowerCase()) {
      case 'experienced':
        return 'bg-green-100 text-green-800 dark:bg-green-900 dark:text-green-200';
      case 'intermediate':
        return 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900 dark:text-yellow-200';
      case 'beginner':
        return 'bg-red-100 text-red-800 dark:bg-red-900 dark:text-red-200';
      default:
        return 'bg-secondary-100 text-secondary-800 dark:bg-secondary-700 dark:text-secondary-200';
    }
  };

  return (
    <section id="skills" className="section-padding">
      <div className="container-custom">
        <motion.div
          initial={{ opacity: 0, y: 30 }}
          whileInView={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.8 }}
          viewport={{ once: true }}
          className="text-center mb-16"
        >
          <h2 className="text-3xl md:text-4xl font-bold text-secondary-900 dark:text-white mb-4">
            Skills & Technologies
          </h2>
          <div className="w-24 h-1 bg-primary-600 mx-auto"></div>
        </motion.div>

        <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-8">
          {skillCategories.map((category, categoryIndex) => (
            <motion.div
              key={category.title}
              initial={{ opacity: 0, y: 30 }}
              whileInView={{ opacity: 1, y: 0 }}
              transition={{ duration: 0.8, delay: categoryIndex * 0.1 }}
              viewport={{ once: true }}
              className="card p-6"
            >
              <h3 className="text-xl font-bold text-secondary-900 dark:text-white mb-4">
                {category.title}
              </h3>
              
              <div className="space-y-3">
                {category.skills.map((skill, skillIndex) => (
                  <motion.div
                    key={skill.name}
                    initial={{ opacity: 0, x: -20 }}
                    whileInView={{ opacity: 1, x: 0 }}
                    transition={{ duration: 0.5, delay: skillIndex * 0.1 }}
                    viewport={{ once: true }}
                    className="flex items-center justify-between"
                  >
                    <span className="text-secondary-700 dark:text-secondary-300 font-medium">
                      {skill.name}
                    </span>
                    <span className={`px-2 py-1 rounded-full text-xs font-medium ${getLevelColor(skill.level)}`}>
                      {skill.level}
                    </span>
                  </motion.div>
                ))}
              </div>
            </motion.div>
          ))}
        </div>

        {/* Skills Summary */}
        <motion.div
          initial={{ opacity: 0, y: 30 }}
          whileInView={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.8, delay: 0.6 }}
          viewport={{ once: true }}
          className="mt-16 text-center"
        >
          <div className="bg-gradient-to-r from-primary-50 to-accent-50 dark:from-primary-900/20 dark:to-accent-900/20 rounded-2xl p-8">
            <h3 className="text-2xl font-bold text-secondary-900 dark:text-white mb-4">
              Technical Expertise
            </h3>
            <p className="text-secondary-600 dark:text-secondary-300 max-w-2xl mx-auto leading-relaxed">
              With over 5 years of experience in software development, I specialize in building scalable applications 
              using modern technologies. My expertise spans from backend development with Spring Boot and Java to 
              frontend technologies and DevOps practices.
            </p>
          </div>
        </motion.div>
      </div>
    </section>
  );
};

export default Skills; 