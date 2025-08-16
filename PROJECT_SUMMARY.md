# Sanket Hambir Portfolio Website - Project Summary

## 🎯 Project Overview

A modern, responsive portfolio website built with **React** frontend and **Spring Boot** backend, showcasing Sanket Hambir's professional experience, skills, and projects. The application features a beautiful UI with smooth animations, dark/light theme toggle, and a functional contact form.

## 🏗️ Architecture

### Frontend (React + TypeScript)
- **Framework**: React 18 with TypeScript
- **Styling**: Tailwind CSS with custom design system
- **Animations**: Framer Motion for smooth transitions
- **Icons**: Lucide React for consistent iconography
- **State Management**: React Hooks with custom hooks
- **HTTP Client**: Axios for API communication

### Backend (Spring Boot)
- **Framework**: Spring Boot 2.7.18
- **Language**: Java 11
- **Database**: H2 In-Memory Database
- **Build Tool**: Maven
- **API**: RESTful endpoints with CORS support
- **Email**: Spring Mail for contact form notifications

## 🚀 Key Features

### 1. **Responsive Design**
- Mobile-first approach
- Responsive grid layouts
- Adaptive navigation
- Touch-friendly interactions

### 2. **Dark/Light Theme**
- System preference detection
- Manual theme toggle
- Persistent theme storage
- Smooth theme transitions

### 3. **Interactive Components**
- Animated hero section
- Timeline-based experience display
- Project cards with hover effects
- Skills visualization with proficiency levels

### 4. **Contact Form**
- Form validation
- Email notifications
- Success/error feedback
- Database storage

### 5. **Performance Optimized**
- Lazy loading components
- Optimized images
- Efficient animations
- Fast API responses

## 📁 Project Structure

```
portfolio/
├── frontend/                 # React frontend
│   ├── public/              # Static assets
│   ├── src/
│   │   ├── components/      # UI components
│   │   ├── hooks/          # Custom React hooks
│   │   ├── services/       # API services
│   │   ├── types/          # TypeScript definitions
│   │   ├── App.tsx         # Main app component
│   │   └── index.tsx       # Entry point
│   ├── package.json        # Dependencies
│   └── tailwind.config.js  # Tailwind configuration
├── backend/                 # Spring Boot backend
│   ├── src/main/java/
│   │   └── com/sanket/portfolio/
│   │       ├── controller/ # REST controllers
│   │       ├── model/      # JPA entities
│   │       ├── repository/ # Data repositories
│   │       ├── service/    # Business logic
│   │       └── PortfolioApplication.java
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml            # Maven dependencies
├── README.md              # Project documentation
├── setup.sh              # Linux/Mac setup script
├── start.bat             # Windows setup script
└── .gitignore           # Git ignore rules
```

## 🎨 Design System

### Color Palette
- **Primary**: Blue (#3b82f6) - Main brand color
- **Secondary**: Gray (#64748b) - Text and backgrounds
- **Accent**: Orange (#f2751e) - Highlights and CTAs
- **Success**: Green (#10b981) - Success states
- **Error**: Red (#ef4444) - Error states

### Typography
- **Primary Font**: Inter (Google Fonts)
- **Monospace**: Fira Code (for code snippets)
- **Font Weights**: 300, 400, 500, 600, 700, 800, 900

### Components
- **Buttons**: Primary, Secondary, Outline variants
- **Cards**: Elevated with hover effects
- **Forms**: Consistent styling with validation
- **Navigation**: Sticky header with smooth scrolling

## 🔧 Technical Implementation

### Frontend Components

1. **Header.tsx**
   - Sticky navigation
   - Theme toggle
   - Mobile menu
   - Smooth scroll navigation

2. **Hero.tsx**
   - Animated introduction
   - Call-to-action buttons
   - Floating background elements
   - Scroll indicator

3. **About.tsx**
   - Profile information
   - Contact details
   - Social media links
   - Professional summary

4. **Experience.tsx**
   - Timeline layout
   - Company information
   - Role descriptions
   - Key achievements

5. **Projects.tsx**
   - Grid layout
   - Technology badges
   - Project descriptions
   - Interactive cards

6. **Skills.tsx**
   - Categorized skills
   - Proficiency levels
   - Visual indicators
   - Technical summary

7. **Contact.tsx**
   - Contact form
   - Form validation
   - Contact information
   - Success/error handling

### Backend Services

1. **PortfolioController**
   - Profile data endpoint
   - Experience data endpoint
   - Projects data endpoint
   - Skills data endpoint
   - Education data endpoint

2. **ContactController**
   - Contact form submission
   - Contact retrieval
   - Read status management
   - Unread count tracking

3. **ContactService**
   - Business logic
   - Email notifications
   - Data validation
   - Error handling

## 📊 Data Structure

### Profile Data
```typescript
interface Profile {
  name: string;
  title: string;
  email: string;
  phone: string;
  location: string;
  summary: string;
  linkedin: string;
  github: string;
}
```

### Experience Data
```typescript
interface Experience {
  company: string;
  position: string;
  duration: string;
  location: string;
  description: string;
  achievements: string[];
}
```

### Project Data
```typescript
interface Project {
  name: string;
  technologies: string[];
  description: string;
  achievements?: string[];
}
```

### Skills Data
```typescript
interface Skills {
  languages: Skill[];
  frameworks: Skill[];
  databases: Skill[];
  devops: Skill[];
  cloud: Skill[];
  methodologies: Skill[];
}
```

## 🚀 Getting Started

### Prerequisites
- Node.js 18+
- Java 11+
- Maven 3.6+

### Quick Start
1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd portfolio
   ```

2. **Setup (Windows)**
   ```bash
   start.bat
   ```

3. **Setup (Linux/Mac)**
   ```bash
   chmod +x setup.sh
   ./setup.sh
   ```

4. **Manual Setup**
   ```bash
   # Backend
   cd backend
   mvn spring-boot:run
   
   # Frontend (new terminal)
   cd frontend
   npm install
   npm start
   ```

### Access Points
- **Frontend**: http://localhost:3000
- **Backend API**: http://localhost:8080/api
- **H2 Database**: http://localhost:8080/h2-console

## 🎯 Key Achievements

### Professional Experience
- **5+ years** of software development experience
- **20+ projects** completed across various technologies
- **15+ technologies** mastered
- **4 companies** worked with (Synechron, Pubmatic, Incedo)

### Technical Expertise
- **Backend**: Spring Boot, Java, Microservices
- **Frontend**: React, TypeScript, Modern CSS
- **Databases**: MySQL, Oracle SQL, H2
- **DevOps**: Jenkins, Docker, Kubernetes, OpenShift
- **Cloud**: AWS, Kafka, Prometheus, Grafana

### Notable Projects
1. **Trade Ingestion Application** - Banking OTC stocks processing
2. **Trade Billing Application** - Client charge calculations
3. **Prebid Modules** - Ad auction optimization
4. **Big Data Automation** - ETL process validation
5. **Cloud Management Assessor** - Security compliance monitoring

## 🔮 Future Enhancements

### Planned Features
- **Blog Section** - Technical articles and insights
- **Portfolio Gallery** - Visual project showcase
- **Testimonials** - Client and colleague feedback
- **Resume Download** - PDF generation
- **Analytics** - Visitor tracking and insights
- **Multi-language** - Internationalization support

### Technical Improvements
- **PWA Support** - Progressive Web App features
- **SEO Optimization** - Better search engine visibility
- **Performance** - Image optimization and caching
- **Security** - Enhanced authentication and validation
- **Testing** - Unit and integration tests

## 📞 Contact Information

**Sanket Hambir**
- **Email**: sanket.hambir.77@gmail.com
- **Phone**: +91 7038045359
- **Location**: Pune, Maharashtra, India
- **LinkedIn**: [Sanket Hambir](https://linkedin.com/in/sanket-hambir)
- **GitHub**: [sanket-hambir](https://github.com/sanket-hambir)

---

*Built with ❤️ using React and Spring Boot* 