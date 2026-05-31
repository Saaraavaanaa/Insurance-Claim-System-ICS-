package org.ics.auth.dto.request;

public record AuthRequest(
        String email,
        String password
) {
}
