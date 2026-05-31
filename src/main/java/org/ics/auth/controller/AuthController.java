package org.ics.auth.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.ics.auth.dto.request.AuthRequest;
import org.ics.auth.dto.response.AuthCreateResponse;
import org.ics.auth.service.AuthService;
import org.ics.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ics/v1/login")
public class AuthController
{
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping(consumes = "application/json")
    public ResponseEntity<ApiResponse<AuthCreateResponse>> login(@RequestBody AuthRequest request, HttpServletRequest httpServletRequest)
    {
        String ipAddress = getClientIp(httpServletRequest);

        String userAgent = httpServletRequest.getHeader("User-Agent");
        AuthCreateResponse response = authService.login(request, ipAddress, userAgent);


        return ResponseEntity.ok(new ApiResponse<>(org.ics.common.Status.SUCCESS,"Login Successful",response));

    }
    private String getClientIp(HttpServletRequest request)
    {

        String xForwardedFor =
                request.getHeader("X-Forwarded-For");

        if (xForwardedFor != null &&
                !xForwardedFor.isEmpty() &&
                !"unknown".equalsIgnoreCase(xForwardedFor)) {

            return xForwardedFor.split(",")[0];
        }

        return request.getRemoteAddr();
    }
}
