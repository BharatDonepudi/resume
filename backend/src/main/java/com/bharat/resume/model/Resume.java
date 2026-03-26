package com.bharat.resume.model;

import java.util.List;

public record Resume(
        String name,
        String title,
        String phone,
        String email,
        String linkedin,
        String summary,
        List<String> skills,
        List<Experience> experiences,
        List<Education> education
) {
}
