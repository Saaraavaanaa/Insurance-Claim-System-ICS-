package org.ics.policy.dto;

public record PolicyMemberDto(
        String name,
        String relationship,
        int age,
        String gender
) {
}
