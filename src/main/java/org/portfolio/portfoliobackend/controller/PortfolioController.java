package org.portfolio.portfoliobackend.controller;

import org.portfolio.portfoliobackend.model.Project;
import org.portfolio.portfoliobackend.model.Skill;
import org.portfolio.portfoliobackend.service.PortfolioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/portfolio")
public class PortfolioController {

    @Autowired
    private PortfolioService portfolioService;

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Backend is running smoothly!");
    }

    @GetMapping("/profile")
    public ResponseEntity<Map<String, Object>> getProfile() {
        return ResponseEntity.ok(portfolioService.getProfile());
    }

    @GetMapping("/projects")
    public ResponseEntity<List<Project>> getAllProjects() {
        return ResponseEntity.ok(portfolioService.getAllProjects());
    }

    @GetMapping("/projects/category/{category}")
    public ResponseEntity<List<Project>> getProjectsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(portfolioService.getProjectsByCategory(category));
    }

    @GetMapping("/skills")
    public ResponseEntity<List<Skill>> getAllSkills() {
        return ResponseEntity.ok(portfolioService.getAllSkills());
    }

    @GetMapping("/skills/grouped")
    public ResponseEntity<Map<String, List<Skill>>> getSkillsGrouped() {
        return ResponseEntity.ok(portfolioService.getSkillsGrouped());
    }

    @GetMapping("/skills/category/{category}")
    public ResponseEntity<List<Skill>> getSkillsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(portfolioService.getSkillsByCategory(category));
    }

    @GetMapping("/visitors")
    public ResponseEntity<Map<String, Long>> visitors(HttpServletRequest request) {
        portfolioService.recordVisit(request.getRemoteAddr(), request.getHeader("User-Agent"));
        return ResponseEntity.ok(Map.of("count", portfolioService.getVisitorCount()));
    }
}