package github.commit.message.dto;

import lombok.Data;

@Data
public class GitHubCommitResponse {
    private String sha;

    private Commit commit;

    private Author author;

    @Data
    public static class Commit {

        private String message;

        private CommitAuthor author;
    }

    @Data
    public static class CommitAuthor {

        private String name;
        private String email;
    }

    @Data
    public static class Author {

        private String login;
    }
}