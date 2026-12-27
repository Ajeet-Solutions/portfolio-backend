package org.portfolio.portfoliobackend.config;

import org.portfolio.portfoliobackend.model.Project;
import org.portfolio.portfoliobackend.model.Skill;
import org.portfolio.portfoliobackend.repository.ProjectRepository;
import org.portfolio.portfoliobackend.repository.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired private SkillRepository skillRepository;
    @Autowired private ProjectRepository projectRepository;

    @Override
    public void run(String... args) {
        // stale (null/blank name) rows hatao
        skillRepository.findAll().stream()
                .filter(s -> s.getName() == null || s.getName().isBlank())
                .forEach(skillRepository::delete);
        if (skillRepository.count() == 0) {
            skillRepository.saveAll(List.of(
                    new Skill("Java (Core Java)","Programming Languages"), new Skill("SQL","Programming Languages"),
                    new Skill("Spring Boot","Backend Frameworks"), new Skill("Spring Framework","Backend Frameworks"),
                    new Skill("Spring Data JPA","Backend Frameworks"), new Skill("Hibernate","Backend Frameworks"),
                    new Skill("REST APIs","Backend Frameworks"), new Skill("Servlets","Backend Frameworks"), new Skill("JDBC","Backend Frameworks"),
                    new Skill("MySQL","Database"), new Skill("DBMS","Database"), new Skill("CRUD","Database"), new Skill("Joins & Indexing","Database"),
                    new Skill("OOP","CS Fundamentals & DSA"), new Skill("SDLC","CS Fundamentals & DSA"), new Skill("Arrays","CS Fundamentals & DSA"),
                    new Skill("Strings","CS Fundamentals & DSA"), new Skill("Linked Lists","CS Fundamentals & DSA"), new Skill("Stacks","CS Fundamentals & DSA"),
                    new Skill("Queues","CS Fundamentals & DSA"), new Skill("Binary Trees","CS Fundamentals & DSA"), new Skill("BST","CS Fundamentals & DSA"),
                    new Skill("Hashing","CS Fundamentals & DSA"), new Skill("Sorting","CS Fundamentals & DSA"),
                    new Skill("Git","Tools & IDEs"), new Skill("GitHub","Tools & IDEs"), new Skill("Postman","Tools & IDEs"),
                    new Skill("IntelliJ IDEA","Tools & IDEs"), new Skill("Eclipse IDE","Tools & IDEs"), new Skill("VS Code","Tools & IDEs")
            ));
        }
        projectRepository.findAll().stream()
                .filter(p -> p.getTitle() == null || p.getTitle().isBlank())
                .forEach(projectRepository::delete);
        if (projectRepository.count() == 0) {
            projectRepository.save(new Project(
                    "TaskFlow API: Role-Based Task and Sprint Tracker Backend","Featured",
                    "Layered architecture (Controller, Service, Repository) with User, Project, Task, and Comment entities.",
                    "RESTful CRUD endpoints using DTOs, input validation, pagination & filtering, global exception handling; normalized MySQL schema tested with Postman.",
                    List.of("Java","Spring Boot","Spring Data JPA","Hibernate","MySQL","REST APIs","Postman")));
        }
    }
}