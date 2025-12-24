package com.app.user.auth.controller;
import com.app.user.auth.dto.request.UserRegistrationRequest;
import com.app.user.auth.dto.response.UserRegistrationResponse;
import com.app.user.global.security.UserType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class AuthController {
    @GetMapping("auth/{type}/register")
    public UserRegistrationResponse registerApplication(
            @PathVariable String type,
            @RequestParam (defaultValue = "false") Boolean isAdmin,
            @RequestBody UserRegistrationRequest userRegistrationRequest
            ) {
        UserType userType = UserType.fromType(type);
        if (isAdmin){
            return new UserRegistrationResponse(
                    "admin-"+userType.getType()+"-001",
                    "sample-refresh-token-admin-"+userType.getType(),
                    "sample-access-token-admin-"+userType.getType()
            );
        }
        return "Authentication Service is running." + userType;
    }

}
