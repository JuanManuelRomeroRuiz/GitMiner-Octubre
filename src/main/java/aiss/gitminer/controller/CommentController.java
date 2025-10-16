package aiss.gitminer.controller;

import aiss.gitminer.model.Comment;
import aiss.gitminer.model.Issue;
import aiss.gitminer.repository.CommentRepository;
import aiss.gitminer.repository.IssueRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/gitminer/v1/comments")
public class CommentController {

    private final CommentRepository commentRepo;
    private final IssueRepository issueRepo;

    public CommentController(CommentRepository commentRepo, IssueRepository issueRepo) {
        this.commentRepo = commentRepo;
        this.issueRepo = issueRepo;
    }

    @GetMapping
    public List<Comment> findAll() {
        return commentRepo.findAll();
    }

    @GetMapping("/{id}")
    public Comment findOne(@PathVariable String id) {
        return commentRepo.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Comment not found: " + id)
        );
    }

    @PostMapping
    public ResponseEntity<Comment> create(@RequestParam String issueId, @Valid @RequestBody Comment comment) {
        Issue issue = issueRepo.findById(issueId).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Issue not found: " + issueId)
        );
        issue.getComments().add(comment);
        issueRepo.save(issue);
        return ResponseEntity.status(HttpStatus.CREATED).body(comment);
    }
}
