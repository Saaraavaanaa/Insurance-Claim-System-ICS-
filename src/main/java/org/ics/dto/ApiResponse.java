package org.ics.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.ics.common.Status;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>
         (
        Status status,
        String message,
        T data
) {
}
