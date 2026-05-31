package org.ics.auth.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.ics.auth.dto.response.UserGetResponse;
import org.ics.common.Status;
import org.ics.auth.dto.request.UserCreateRequest;
import org.ics.auth.dto.response.UserCreateResponse;
import org.ics.auth.service.UserService;
import org.ics.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/ics/v1")
public class UserController
{
    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping(path = {"/signup/admin", "/signup/cx"}, consumes = "application/json")

    public ResponseEntity<ApiResponse<UserCreateResponse>> createUser(@RequestBody UserCreateRequest request, HttpServletRequest httpServletRequest)
    {
            String requestURI = httpServletRequest.getRequestURI();
        UserCreateResponse response = userService.createUser(request, requestURI);
        return ResponseEntity.status(201).body(new ApiResponse<>(Status.SUCCESS,"User Created Successfully",response));
    }

   @GetMapping("/users/{id}")
   @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<UserGetResponse>> getUserById(@PathVariable Long id)
   {
       UserGetResponse response = userService.getUserById(id);
       return ResponseEntity.ok(new ApiResponse<>(Status.SUCCESS,"User Retrieved Successfully",response));
   }
   @GetMapping("/users/search")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<UserGetResponse>>> getUsers(@RequestParam(required = false) String status)
   {
         List<UserGetResponse> response = userService.getUsersByStatus(status);
         return ResponseEntity.ok(new ApiResponse<>(Status.SUCCESS,"Users Retrieved Successfully",response));
   }

}
