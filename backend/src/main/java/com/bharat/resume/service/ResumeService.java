package com.bharat.resume.service;

import com.bharat.resume.model.Education;
import com.bharat.resume.model.Experience;
import com.bharat.resume.model.Resume;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResumeService {

    public Resume getResume() {
        return new Resume(
                "Bharat Vamsi Donepudi",
                "Senior Software Engineer",
                "609-906-6088",
                "bharatvamsi.donepudi@gmail.com",
                "https://www.linkedin.com/in/bharatvamsidonepudi/",
                "Senior Software Engineer with 10+ years of experience building scalable enterprise applications, backend services, distributed platforms, and React-based user interfaces.",
                List.of(
                        "Java",
                        "Python",
                        "C++",
                        "C",
                        "JavaScript",
                        "Spring Boot",
                        "Spring MVC",
                        "Spring Web Services",
                        "Hibernate",
                        "JPA",
                        "Microservices",
                        "REST APIs",
                        "SOAP",
                        "React",
                        "HTML",
                        "CSS",
                        "JSON",
                        "XML",
                        "MySQL",
                        "Jenkins",
                        "Git",
                        "SVN",
                        "SonarQube",
                        "Maven",
                        "Jira",
                        "IntelliJ",
                        "Linux",
                        "Agile",
                        "CI/CD"
                ),
                List.of(
                        new Experience(
                                "Infinite Computer Solutions",
                                "Senior Software Engineer",
                                "Feb 2016",
                                "Feb 2026",
                                List.of(
                                        "Designed and developed software for Nokia Wave Suite Planner to model, simulate, and validate multi-layer optical transport networks.",
                                        "Built backend services in Java and Python for network design validation, vendor compatibility checks, and rule-based verification workflows.",
                                        "Implemented backend microservices during a monolith-to-microservices migration to improve modularity and maintainability.",
                                        "Contributed to React-based web application development, including component structure, hooks, routing, and API integration."
                                )
                        ),
                        new Experience(
                                "NetNumber Inc",
                                "Software Developer Intern",
                                "May 2015",
                                "Aug 2015",
                                List.of(
                                        "Designed and developed custom Jenkins plugins in Java to improve CI/CD pipeline productivity.",
                                        "Built and maintained an advanced Email Notification plugin for automated communications within Jenkins environments.",
                                        "Authored test case scenarios to detect issues early and improve plugin reliability."
                                )
                        ),
                        new Experience(
                                "Deloitte US-India Offices",
                                "Business Technology Analyst",
                                "Nov 2012",
                                "Dec 2013",
                                List.of(
                                        "Designed and developed core Java modules in VMware's Subscription Delivery Portal.",
                                        "Used Spring MVC, Spring Web Services, Hibernate, MySQL, and Maven to deliver maintainable backend systems.",
                                        "Extended the Configurator module to support dynamic PDF generation for subscription service statements."
                                )
                        ),
                        new Experience(
                                "Global Logic",
                                "Analyst",
                                "Sep 2011",
                                "Oct 2012",
                                List.of(
                                        "Supported product operations and stakeholder communication for a large-scale client engagement.",
                                        "Worked directly with global stakeholders and end users to improve onboarding, training, and support processes.",
                                        "Managed project transitions and reporting to maintain visibility and alignment across stakeholders."
                                )
                        )
                ),
                List.of(
                        new Education(
                                "Master of Science in Computer Science",
                                "University of Massachusetts Lowell",
                                "2015"
                        ),
                        new Education(
                                "Bachelor's in Electronics and Communication",
                                "DRK Institution of Science and Technology, India",
                                "2011"
                        )
                )
        );
    }
}
