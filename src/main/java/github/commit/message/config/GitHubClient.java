package github.commit.message.config;

import github.commit.message.dto.GitHubCommitResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.List;

@Component
public class GitHubClient {
    private final WebClient webClient;

    public GitHubClient(
            @Qualifier("gitHubWebClient")
            WebClient webClient) {
        this.webClient = webClient;
    }

    public List<GitHubCommitResponse> getCommitsForToday(
            String owner,
            String repository,
            String branch,
            String author) {

        ZoneId zone = ZoneId.of("Asia/Kolkata");

        LocalDate today = LocalDate.parse("2020-01-01");
        LocalDate endDate = LocalDate.parse("2027-01-01");

        Instant startOfDay = today
                .atStartOfDay(zone)
                .toInstant();

        Instant endOfDay = endDate
                .plusDays(1)
                .atStartOfDay(zone)
                .minusNanos(1)
                .toInstant();

        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/repos/{owner}/{repository}/commits")
                        .queryParam("sha", branch)
                        .queryParam("author", author)
                        .queryParam("since", startOfDay.toString())
                        .queryParam("until", endOfDay.toString())
                        .build(owner, repository))
                .retrieve()
                .bodyToFlux(GitHubCommitResponse.class)
                .collectList()
                .block();
    }

}
