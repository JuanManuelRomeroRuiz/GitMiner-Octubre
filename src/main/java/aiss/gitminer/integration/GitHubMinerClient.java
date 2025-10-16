package aiss.gitminer.integration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class GitHubMinerClient {

    private final RestTemplate restTemplate;

    @Value("${githubminer.base-url}")
    private String baseUrl; // ej: http://localhost:8082

    public GitHubMinerClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Map<String, Object> triggerPush(String owner, String repo,
                                           Integer sinceCommits, Integer sinceIssues, Integer maxPages) {
        String url = String.format("%s/githubminer/%s/%s?sinceCommits=%d&sinceIssues=%d&maxPages=%d",
                baseUrl, owner, repo,
                sinceCommits != null ? sinceCommits : 5,
                sinceIssues != null ? sinceIssues : 20,
                maxPages != null ? maxPages : 2);

        ResponseEntity<Map> res = restTemplate.exchange(url, HttpMethod.POST, new HttpEntity<>(null), Map.class);
        return res.getBody();
    }
}
