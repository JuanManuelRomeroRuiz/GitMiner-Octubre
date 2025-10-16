package aiss.gitminer.controller;

import aiss.gitminer.integration.GitHubMinerClient;
import aiss.gitminer.integration.GitLabMinerClient;
import aiss.gitminer.model.Project;
import aiss.gitminer.repository.ProjectRepository;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/gitminer/v1/import")
public class GitMinerController {

    private final GitHubMinerClient githubMiner;
    private final GitLabMinerClient gitlabMiner;
    private final ProjectRepository projectRepo;

    public GitMinerController(GitHubMinerClient githubMiner, GitLabMinerClient gitlabMiner,
                            ProjectRepository projectRepo) {
        this.githubMiner = githubMiner;
        this.gitlabMiner = gitlabMiner;
        this.projectRepo = projectRepo;
    }

    @GetMapping("/github/{owner}/{repo}")
    public Project importFromGitHub(
            @PathVariable String owner,
            @PathVariable String repo,
            @RequestParam(required = false) Integer sinceCommits,
            @RequestParam(required = false) Integer sinceIssues,
            @RequestParam(required = false) Integer maxPages
    ) {
        githubMiner.triggerPush(owner, repo, sinceCommits, sinceIssues, maxPages);

        String projectId = owner + "/" + repo;

        return projectRepo.findById(projectId).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.ACCEPTED,
                        "Push launched to GitHubMiner; project not found yet in GitMiner. Try again in a moment: " + projectId
                )
        );
    }

    @GetMapping("/gitlab/{gitlabId}")
    public Project importFromGitLab(
            @PathVariable Integer gitlabId,
            @RequestParam String projectId
    ) {
        gitlabMiner.triggerPushById(gitlabId);

        return projectRepo.findById(projectId).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.ACCEPTED,
                        "Push launched to GitLabMiner; project not found yet in GitMiner. Try again in a moment: " + projectId
                )
        );
    }
}
