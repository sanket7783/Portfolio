package com.sanket.portfolio.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/portfolio")
@CrossOrigin(origins = "http://localhost:3000")
public class PortfolioController {
    
    @GetMapping("/profile")
    public ResponseEntity<Map<String, Object>> getProfile() {
        Map<String, Object> profile = new HashMap<>();
        profile.put("name", "Sanket Hambir");
        profile.put("title", "Senior Associate (Java)");
        profile.put("email", "sanket.hambir.77@gmail.com");
        profile.put("phone", "7038045359");
        profile.put("location", "Pune, India");
        profile.put("summary", "Dedicated Software Developer with a background in developing custom applications. Skilled in system integration, application performance optimization, and database development.");
        profile.put("linkedin", "https://linkedin.com/in/sanket-hambir");
        profile.put("github", "https://github.com/sanket-hambir");
        
        return ResponseEntity.ok(profile);
    }
    
    @GetMapping("/experience")
    public ResponseEntity<List<Map<String, Object>>> getExperience() {
        List<Map<String, Object>> experience = new ArrayList<>();
        
        // Senior Associate at Synechron
        Map<String, Object> synechron = new HashMap<>();
        synechron.put("company", "Synechron");
        synechron.put("position", "Senior Associate");
        synechron.put("duration", "Jul 2023 - Present");
        synechron.put("location", "Pune");
        synechron.put("description", "Developed and maintained banking applications focused on OTC stocks using Kafka, MQ, Oracle DB, OpenShift, and Spring Boot microservices.");
        synechron.put("achievements", Arrays.asList(
            "Created REST APIs with Spring Boot to revamp and modernize legacy APIs",
            "Collaborated for jenkins pipeline modification and deployment",
            "Supported DevOps in upgrading server security certificates and managing vulnerabilities"
        ));
        experience.add(synechron);
        
        // Software Engineer at Pubmatic
        Map<String, Object> pubmatic = new HashMap<>();
        pubmatic.put("company", "Pubmatic");
        pubmatic.put("position", "Software Engineer");
        pubmatic.put("duration", "Jun 2020 - Jul 2023");
        pubmatic.put("location", "Pune");
        pubmatic.put("description", "Designed and developed REST APIs using Spring Boot, MySQL, MyBatis, and IntelliJ.");
        pubmatic.put("achievements", Arrays.asList(
            "Migrated CI jobs to Dockerized Jenkins environments for improved efficiency",
            "Optimized MySQL queries, including indexing and complex joins, to enhance performance"
        ));
        experience.add(pubmatic);
        
        // SDET at Pubmatic (Contract)
        Map<String, Object> pubmaticContract = new HashMap<>();
        pubmaticContract.put("company", "Pubmatic (Contract with Mymo)");
        pubmaticContract.put("position", "SDET");
        pubmaticContract.put("duration", "Sep 2019 - Jun 2020");
        pubmaticContract.put("location", "Pune");
        pubmaticContract.put("description", "Developed an automation framework for data ingestion and data warehousing tools.");
        pubmaticContract.put("achievements", Arrays.asList(
            "Designed and implemented a monitoring system for big data environments"
        ));
        experience.add(pubmaticContract);
        
        // Software Engineer Trainee at Incedo
        Map<String, Object> incedo = new HashMap<>();
        incedo.put("company", "Incedo Inc.");
        incedo.put("position", "Software Engineer Trainee");
        incedo.put("duration", "Aug 2018 - Sep 2019");
        incedo.put("location", "Pune");
        incedo.put("description", "Contributed to cybersecurity projects leveraging Python, Django, AWS, and JavaScript.");
        incedo.put("achievements", Arrays.asList(
            "Contributed to security compliance plugin for cloud infrastructure monitoring"
        ));
        experience.add(incedo);
        
        return ResponseEntity.ok(experience);
    }
    
    @GetMapping("/projects")
    public ResponseEntity<List<Map<String, Object>>> getProjects() {
        List<Map<String, Object>> projects = new ArrayList<>();
        
        // Trade Ingestion Application
        Map<String, Object> tradeIngestion = new HashMap<>();
        tradeIngestion.put("name", "Trade Ingestion Application");
        tradeIngestion.put("technologies", Arrays.asList("Java", "Spring Boot", "Kafka", "Oracle SQL"));
        tradeIngestion.put("description", "Contributed to an application with multiple components focused on ingesting OTC trade data from various clearing houses using MQ and Spring Boot applications.");
        tradeIngestion.put("achievements", Arrays.asList(
            "Implemented REST APIs that consume data from Kafka topics, process it, and then post it to the database and additional Kafka topics",
            "Managed the security certificate upgrade for the project"
        ));
        projects.add(tradeIngestion);
        
        // Trade Billing Application
        Map<String, Object> tradeBilling = new HashMap<>();
        tradeBilling.put("name", "Trade Billing Application");
        tradeBilling.put("technologies", Arrays.asList("Java", "Spring Boot", "Kafka", "Oracle SQL"));
        tradeBilling.put("description", "Developed and maintained an application that processes data from an ingestion application to calculate client charges.");
        tradeBilling.put("achievements", Arrays.asList(
            "Resolved production bugs and implemented enhancements",
            "Addressed and remediated security vulnerabilities in Java code"
        ));
        projects.add(tradeBilling);
        
        // Prebid Modules
        Map<String, Object> prebidModules = new HashMap<>();
        prebidModules.put("name", "Prebid Modules");
        prebidModules.put("technologies", Arrays.asList("Spring Boot", "REST API", "MySQL", "Git"));
        prebidModules.put("description", "Led a project that enabled users to access new features before official application support, using Prebid modules integrated with custom code snippets via Java APIs.");
        prebidModules.put("achievements", Arrays.asList(
            "Managed the project end-to-end, delivering on time and meeting expectations",
            "Facilitated early user testing of features, allowing for feedback prior to official release"
        ));
        projects.add(prebidModules);
        
        // Migration of Jenkins jobs to Docker
        Map<String, Object> jenkinsMigration = new HashMap<>();
        jenkinsMigration.put("name", "Migration of Jenkins jobs to Docker");
        jenkinsMigration.put("technologies", Arrays.asList("Docker", "Linux", "Jenkins", "Kubernetes"));
        jenkinsMigration.put("description", "Migrated the deployment pipeline to Docker and Kubernetes using Groovy.");
        jenkinsMigration.put("achievements", Arrays.asList(
            "Resulted in reduced failures and eliminating deployment dependencies"
        ));
        projects.add(jenkinsMigration);
        
        // Profile Management API improvement
        Map<String, Object> profileAPI = new HashMap<>();
        profileAPI.put("name", "Profile Management API improvement");
        profileAPI.put("technologies", Arrays.asList("Spring Boot", "REST API", "MySQL", "Git"));
        profileAPI.put("description", "Enhanced API functionality by implementing pagination for existing API responses and optimizing data retrieval from seven different tables.");
        profileAPI.put("achievements", Arrays.asList(
            "Added search and sort capabilities, improving user navigation and efficiency"
        ));
        projects.add(profileAPI);
        
        // AutoRefresh ads
        Map<String, Object> autoRefresh = new HashMap<>();
        autoRefresh.put("name", "AutoRefresh ads");
        autoRefresh.put("technologies", Arrays.asList("Spring Boot", "REST API", "MySQL", "Git"));
        autoRefresh.put("description", "Implemented REST API changes to support a feature allowing users to initiate a new auction if they spent significant time on the webpage.");
        projects.add(autoRefresh);
        
        // Floor Feature
        Map<String, Object> floorFeature = new HashMap<>();
        floorFeature.put("name", "Floor Feature");
        floorFeature.put("technologies", Arrays.asList("Spring Boot", "REST API", "MySQL", "Git"));
        floorFeature.put("description", "Implemented REST API changes to integrate configurations for the floor feature wrapper binary used in ad auctions.");
        floorFeature.put("achievements", Arrays.asList(
            "Enhanced user monetization by improving ad auctions, rejecting low-price bids through the floor feature"
        ));
        projects.add(floorFeature);
        
        // Big Data Automation frameworks
        Map<String, Object> bigDataAutomation = new HashMap<>();
        bigDataAutomation.put("name", "Big Data Automation frameworks");
        bigDataAutomation.put("technologies", Arrays.asList("Python", "Scala", "Spark", "Kafka"));
        bigDataAutomation.put("description", "Developed and maintained big data automation frameworks to validate ETL process changes.");
        bigDataAutomation.put("achievements", Arrays.asList(
            "Managed and supported a proprietary data warehouse system"
        ));
        projects.add(bigDataAutomation);
        
        // Master Monitoring Service
        Map<String, Object> monitoringService = new HashMap<>();
        monitoringService.put("name", "Master Monitoring Service");
        monitoringService.put("technologies", Arrays.asList("Python", "Prometheus", "Java", "Grafana"));
        monitoringService.put("description", "Developed a monitoring service that utilizes daemon programs to track the status of running processes on deployed servers and pushes the data to Prometheus Gateway.");
        monitoringService.put("achievements", Arrays.asList(
            "Integrated with Grafana to periodically fetch the data from Prometheus, generating visualizations and setting up alerts for potential issues"
        ));
        projects.add(monitoringService);
        
        // Cloud Management Assessor (CMA)
        Map<String, Object> cma = new HashMap<>();
        cma.put("name", "Cloud Management Assessor (CMA)");
        cma.put("technologies", Arrays.asList("Python", "Django", "AWS", "Microservice", "Git"));
        cma.put("description", "Contributed as a Python developer to a security compliance plugin used for monitoring an organization's cloud infrastructure.");
        cma.put("achievements", Arrays.asList(
            "The plugin scans system configurations via API endpoints, assesses security levels, and provides recommendations for enhancing security"
        ));
        projects.add(cma);
        
        // Common Messaging Service
        Map<String, Object> messagingService = new HashMap<>();
        messagingService.put("name", "Common Messaging Service");
        messagingService.put("technologies", Arrays.asList("Python", "Django", "AWS", "Microservice", "Git"));
        messagingService.put("description", "Contributed as a Python developer to a Django-based microservice application designed for sharing information between microservices and stakeholders.");
        messagingService.put("achievements", Arrays.asList(
            "Took ownership of a feature that allows blocking stakeholders based on their reception behavior"
        ));
        projects.add(messagingService);
        
        return ResponseEntity.ok(projects);
    }
    
    @GetMapping("/skills")
    public ResponseEntity<Map<String, List<Map<String, Object>>>> getSkills() {
        Map<String, List<Map<String, Object>>> skills = new HashMap<>();
        
        // Programming Languages
        List<Map<String, Object>> languages = Arrays.asList(
            createSkill("Java", "Experienced"),
            createSkill("Python", "Experienced"),
            createSkill("JavaScript", "Intermediate")
        );
        
        // Frameworks & Libraries
        List<Map<String, Object>> frameworks = Arrays.asList(
            createSkill("Spring Boot", "Experienced"),
            createSkill("Django", "Experienced"),
            createSkill("React", "Intermediate")
        );
        
        // Databases
        List<Map<String, Object>> databases = Arrays.asList(
            createSkill("MySQL", "Experienced"),
            createSkill("Oracle SQL", "Experienced"),
            createSkill("H2", "Intermediate")
        );
        
        // DevOps & Tools
        List<Map<String, Object>> devops = Arrays.asList(
            createSkill("Jenkins", "Experienced"),
            createSkill("Docker", "Experienced"),
            createSkill("Kubernetes", "Intermediate"),
            createSkill("Git", "Experienced"),
            createSkill("OpenShift", "Experienced")
        );
        
        // Cloud & Platforms
        List<Map<String, Object>> cloud = Arrays.asList(
            createSkill("AWS", "Intermediate"),
            createSkill("Kafka", "Experienced"),
            createSkill("Prometheus", "Intermediate"),
            createSkill("Grafana", "Intermediate")
        );
        
        // Methodologies
        List<Map<String, Object>> methodologies = Arrays.asList(
            createSkill("Agile", "Experienced"),
            createSkill("Microservices", "Experienced"),
            createSkill("REST APIs", "Experienced")
        );
        
        skills.put("languages", languages);
        skills.put("frameworks", frameworks);
        skills.put("databases", databases);
        skills.put("devops", devops);
        skills.put("cloud", cloud);
        skills.put("methodologies", methodologies);
        
        return ResponseEntity.ok(skills);
    }
    
    @GetMapping("/education")
    public ResponseEntity<List<Map<String, Object>>> getEducation() {
        List<Map<String, Object>> education = new ArrayList<>();
        
        Map<String, Object> degree = new HashMap<>();
        degree.put("degree", "B.E. Computer Science");
        degree.put("institution", "Gharda Institute of Technology");
        degree.put("duration", "Jun 2014 - Jun 2018");
        degree.put("gpa", "7.8");
        
        Map<String, Object> certification = new HashMap<>();
        certification.put("certification", "ElitX 2020");
        certification.put("institution", "Scaler");
        certification.put("duration", "Jun 2020");
        
        education.add(degree);
        education.add(certification);
        
        return ResponseEntity.ok(education);
    }
    
    private Map<String, Object> createSkill(String name, String level) {
        Map<String, Object> skill = new HashMap<>();
        skill.put("name", name);
        skill.put("level", level);
        return skill;
    }
} 