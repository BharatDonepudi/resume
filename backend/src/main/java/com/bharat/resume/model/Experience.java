package com.bharat.resume.model;

import java.util.List;

public record Experience(
        String company,
        String role,
        String startDate,
        String endDate,
        List<String> highlights
) {
}
