package com.dental.website.cases;

import java.time.Instant;

public record CaseSummaryResponseDTO(
        Long id,
        String title,
        String slug,
        CaseCategory category,
        String categoryDisplayName,
        String afterImageUrl,
        String afterImageAlt,
        boolean published,
        Instant createdAt
) {
}
