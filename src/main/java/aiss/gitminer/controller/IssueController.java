package aiss.gitminer.controller;

import aiss.gitminer.model.Issue;
import aiss.gitminer.model.Project;
import aiss.gitminer.repository.IssueRepository;
import aiss.gitminer.repository.ProjectRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/gitminer/v1/issues")
public class IssueController {

    private final IssueRepository issueRepo;
    private final ProjectRepository projectRepo;

    public IssueController(IssueRepository issueRepo, ProjectRepository projectRepo) {
        this.issueRepo = issueRepo;
        this.projectRepo = projectRepo;
    }

    @PostMapping
    public ResponseEntity<Issue> create(
            @RequestParam String projectId,
            @RequestBody Issue issue
    ) {
        Project project = projectRepo.findById(projectId).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found: " + projectId)
        );

        project.getIssues().add(issue);
        Project saved = projectRepo.save(project);

        Issue created = issue;
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<Issue> findAll() {
        return issueRepo.findAll();
    }

    @GetMapping("/{id}")
    public Issue findOne(@PathVariable String id) {
        return issueRepo.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Issue not found: " + id)
        );
    }
}
