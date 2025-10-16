package aiss.gitminer.integration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class GitLabMinerClient {

    private final RestTemplate restTemplate;

    @Value("${gitlabminer.base-url}")
    private String baseUrl; // ej: http://localhost:8083

    public GitLabMinerClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Map<String, Object> triggerPushById(Integer gitlabProjectId) {
        String url = baseUrl + "/api/gitlab/projects/" + gitlabProjectId;
        ResponseEntity<Map> res = restTemplate.exchange(url, HttpMethod.GET, HttpEntity.EMPTY, Map.class);
        return res.getBody();
    }
}
