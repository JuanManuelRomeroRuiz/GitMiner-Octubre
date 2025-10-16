package aiss.gitminer.controller;

import aiss.gitminer.model.Commit;
import aiss.gitminer.model.Project;
import aiss.gitminer.repository.CommitRepository;
import aiss.gitminer.repository.ProjectRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/gitminer/v1/commits")
public class CommitController {

    private final CommitRepository commitRepo;
    private final ProjectRepository projectRepo;

    public CommitController(CommitRepository commitRepo, ProjectRepository projectRepo) {
        this.commitRepo = commitRepo;
        this.projectRepo = projectRepo;
    }

    @GetMapping
    public List<Commit> findAll() {
        return commitRepo.findAll();
    }

    @GetMapping("/{id}")
    public Commit findOne(@PathVariable String id) {
        return commitRepo.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Commit not found: " + id)
        );
    }

    @PostMapping
    public ResponseEntity<Commit> create(@RequestParam String projectId, @Valid @RequestBody Commit commit) {
        Project project = projectRepo.findById(projectId).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found: " + projectId)
        );
        project.getCommits().add(commit);
        projectRepo.save(project);
        return ResponseEntity.status(HttpStatus.CREATED).body(commit);
    }
}
