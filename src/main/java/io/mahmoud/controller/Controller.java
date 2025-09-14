package io.mahmoud.controller;

import io.mahmoud.model.entity.User;
import io.mahmoud.security.CustomAccessDeniedHandler;
import io.mahmoud.security.annotation.AllowedDomains;
import io.mahmoud.service.userService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authorization.method.AuthorizeReturnObject;
import org.springframework.security.authorization.method.HandleAuthorizationDenied;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class Controller {

    private final userService userService;

    @GetMapping("/profile/{username}")
    public ResponseEntity<User> getProfile(@PathVariable("username") String username, Authentication authentication) {
        User user = userService.findByUsername(username);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/google")
    public String getGoogleEndPoint(Authentication authentication) {return "Hello " + authentication.getName() + " , you are accessing google endpoint";}

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @HandleAuthorizationDenied(handlerClass = CustomAccessDeniedHandler.class)
    @AuthorizeReturnObject
    public ResponseEntity<?> getAllUsers() {return ResponseEntity.ok(userService.getAllUsers());}


    @PreAuthorize("hasRole('ADMIN')")
    @HandleAuthorizationDenied(handlerClass = CustomAccessDeniedHandler.class)
    @GetMapping("/count")
    public ResponseEntity<?> countUsers() {return ResponseEntity.ok(userService.countUsers());}

    @PostMapping
    @AllowedDomains(domains = {"@gmail.com"})
    public ResponseEntity<?> createUser(@RequestBody User user) {return ResponseEntity.ok(userService.createUser(user));}
}
