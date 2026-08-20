package github.commit.message.services;

import github.commit.message.config.GitHubClient;
import github.commit.message.dto.GitHubCommitDTO;
import github.commit.message.dto.GitHubCommitResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GitHubCommitService {
    private final GitHubClient gitHubClient;

    public List<GitHubCommitDTO> getCommits(
            String owner,
            String repository,
            String branch,
            String author
    ) {

        List<GitHubCommitResponse> commits =
                gitHubClient.getCommitsForToday(
                        owner,
                        repository,
                        branch,
                        author
                );

        return commits.stream()
                .map(this::mapToDTO)
                .toList();
    }

    private GitHubCommitDTO mapToDTO(
            GitHubCommitResponse commit) {

        return GitHubCommitDTO.builder()
                .sha(commit.getSha())
                .message(commit.getCommit().getMessage())
                .author(
                        commit.getAuthor() != null
                                ? commit.getAuthor().getLogin()
                                : null
                )
                .build();
    }
}
