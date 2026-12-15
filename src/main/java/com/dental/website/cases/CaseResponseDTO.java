package com.dental.website.cases;

import java.time.Instant;

public record CaseResponseDTO(
        Long id,
        String title,
        String slug,
        CaseCategory category,
        String categoryDisplayName,
        String afterImageUrl,
        boolean published,
        Instant createdAt
) {
}
