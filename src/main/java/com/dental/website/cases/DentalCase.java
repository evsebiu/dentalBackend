package com.dental.website.cases;

import com.dental.website.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "dental_case")

public class DentalCase extends BaseEntity {


    @Column(nullable = false, length = 200)
    private String title;


    @Column(nullable = false, unique = true, length = 220)
    private String slug;


    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private CaseCategory category;

    @Column(length = 500)
    private String beforeImageUrl;

    @Column(length = 500)
    private String afterImageUrl;

    private String beforeImageAlt;

    @Column(length = 160)
    private String metaDescription;

    private String afterImageAlt;

    @Column(length = 100)
    private String treatmentDuration;

    @Column(nullable = false)
    private boolean published;


}
