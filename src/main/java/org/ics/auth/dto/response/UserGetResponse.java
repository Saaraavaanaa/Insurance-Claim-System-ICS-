package org.ics.auth.dto.response;

public record UserGetResponse(
        Long id,
        String first_name,
        String email,
        String last_name,
        String status,
        String role


) {
}
