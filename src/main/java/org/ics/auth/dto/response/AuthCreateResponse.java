package org.ics.auth.dto.response;

public record AuthCreateResponse(
        String access_token,
        String token_type,
        Long expires_in
)
{
}
