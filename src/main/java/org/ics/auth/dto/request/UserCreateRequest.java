package org.ics.auth.dto.request;

import org.jetbrains.annotations.NotNull;

public record UserCreateRequest(
        @NotNull
        String first_name,
        @NotNull
        String email,
        @NotNull
        String password,
        String last_name
)
{


}
