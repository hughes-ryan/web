package com.backend.matchme.dto.endpoints;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record UserProfileBioDTO(@NotNull Long id,
                                @NotNull String bio,
                                Integer age,
                                String gender,
                                List<String> lookingFor,
                                List<String> genderPreference,
                                List<String> interest,
                                String location
) {
}
