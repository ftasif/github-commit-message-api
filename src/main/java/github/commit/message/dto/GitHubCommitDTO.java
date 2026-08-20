package github.commit.message.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GitHubCommitDTO {
    String sha;
    String message;
    String author;
}
