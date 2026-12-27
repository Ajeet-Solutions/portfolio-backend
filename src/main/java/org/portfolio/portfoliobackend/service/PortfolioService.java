package org.portfolio.portfoliobackend.service;

import org.portfolio.portfoliobackend.model.Project;
import org.portfolio.portfoliobackend.model.Skill;
import org.portfolio.portfoliobackend.model.Visitor;
import org.portfolio.portfoliobackend.repository.ProjectRepository;
import org.portfolio.portfoliobackend.repository.SkillRepository;
import org.portfolio.portfoliobackend.repository.VisitorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PortfolioService {

    @Autowired private ProjectRepository projectRepository;
    @Autowired private SkillRepository skillRepository;
    @Autowired private VisitorRepository visitorRepository;

    public List<Project> getAllProjects() { return projectRepository.findAll(); }
    public List<Project> getProjectsByCategory(String category) { return projectRepository.findByCategory(category); }

    public List<Skill> getAllSkills() { return skillRepository.findAll(); }
    public List<Skill> getSkillsByCategory(String category) { return skillRepository.findByCategory(category); }

    public Map<String, List<Skill>> getSkillsGrouped() {
        return skillRepository.findAll().stream()
                .collect(Collectors.groupingBy(Skill::getCategory));
    }

    public void recordVisit(String ip, String userAgent) {
        Visitor v = new Visitor();
        v.setIpAddress(ip);
        v.setUserAgent(userAgent);
        visitorRepository.save(v);
    }

    public long getVisitorCount() { return visitorRepository.count(); }

    public Map<String, Object> getProfile() {
        return Map.of(
                "name", "Ajeet Singh",
                "location", "Greater Noida, Uttar Pradesh, India",
                "phone", "+91-8960364881",
                "email", "ajeetsingh.dev01@gmail.com",
                "linkedin", "https://linkedin.com/in/ajeetsingh-dev",
                "github", "https://github.com/ajeetsinghcoder",
                "summary", "Entry-level Java Backend Developer and MCA student (expected May 2027) with strong fundamentals in Core Java, OOP, DSA, Spring Boot, Spring Data JPA/Hibernate, Servlets, JDBC, and MySQL. Focused on building clean REST APIs and database-backed applications using Git and Postman.",
                "education", "Master of Computer Applications (MCA) | Aug 2025 - May 2027 (Expected) | GL Bajaj Institute of Technology & Management, Greater Noida (Affiliated to AKTU) | Coursework: OOP (Java), Data Structures & Algorithms, DBMS, Software Engineering (SDLC)",
                "training", "Java & Spring Boot Development Training (College Bootcamp): Core Java, OOP, JDBC, Servlets, Spring Boot, JPA/Hibernate. Problem Solving: Solved 100+ DSA problems in Java covering Arrays, Strings, Linked Lists, Stacks, Queues, Binary Trees, BSTs, and Sorting."
        );
    }
}