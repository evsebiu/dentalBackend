package com.dental.website.cases;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Pageable;
import java.util.Optional;

@Repository
public interface DentalCaseRepository extends JpaRepository<DentalCase, Long>{

    Optional<DentalCase> findBySlugAndPublishedTrue(String slug);
    Page<DentalCase> findByPublishedTrue(Pageable pageable);
    boolean existsBySlug(String slug);
}
