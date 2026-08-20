package github.commit.message.controllers;

import github.commit.message.dto.GitHubCommitDTO;
import github.commit.message.services.GitHubCommitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/github-commit-messages")
public class GithubCommitMessageController {

    private final GitHubCommitService gitHubCommitService;

    @GetMapping("/commits/messages")
    public List<GitHubCommitDTO> getMessages(
            @RequestParam String owner,
            @RequestParam String repository,
            @RequestParam String author,
            @RequestParam String branch) {

        return gitHubCommitService.getCommits(
                owner,
                repository,
                branch,
                author
        );
    }
}
