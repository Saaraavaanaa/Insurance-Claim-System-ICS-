package org.ics.auth.dto.response;

public record UserCreateResponse(
        Long id,
        String first_name,
        String email,
        String last_name,
        String status
)
{
}
