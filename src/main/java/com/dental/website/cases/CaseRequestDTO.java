package com.dental.website.cases;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CaseRequestDTO(

        @NotBlank(message = "Titlul trebuie să conțină între 20 și 80 caractere!")
        @Size(min = 20, max = 80, message = "Titlul trebuie să conțină între 20 și 80 de caractere")
        String title,

        @NotBlank(message = "Descrierea trebuie să conțină între 50 și 700 caractere!")
        @Size(min = 50, max = 700, message = "Descrierea trebuie să conțină între 50 și 700 de caractere")
        String description,

        @NotNull(message = "Categoria este obligatorie")
        CaseCategory category,

        @Size(max = 500)
        String beforeImageUrl,

        @Size(max = 500)
        String afterImageUrl,

        @Size(max = 255)
        String beforeImageAlt,

        @Size(max = 160)
        String metaDescription,

        @Size(max = 255)
        String afterImageAlt,

        @Size(max = 100)
        String treatmentDuration
) {
}
