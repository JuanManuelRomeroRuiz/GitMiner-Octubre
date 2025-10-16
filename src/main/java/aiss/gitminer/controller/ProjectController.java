package aiss.gitminer.controller;

import aiss.gitminer.model.Project;
import aiss.gitminer.repository.ProjectRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/gitminer/v1/projects")
public class ProjectController {

    private final ProjectRepository repo;

    public ProjectController(ProjectRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Project> create(@RequestBody Project project) {
        if (project.getId() == null || project.getId().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Project id is required");

        Project saved = repo.save(project);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<Project> findAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Project findOne(@PathVariable String id) {
        return repo.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found: " + id)
        );
    }
}
