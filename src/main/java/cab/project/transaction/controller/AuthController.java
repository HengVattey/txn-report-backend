package cab.project.transaction.controller;
import cab.project.transaction.dto.AuthRequest;
import cab.project.transaction.util.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authenticationManager, UserDetailsService userDetailsService, JwtUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/token")
    public ResponseEntity<?> CreateOrRefreshToken(
            @RequestBody(required = false) AuthRequest authRequest,

            HttpServletRequest httpRequest
    ) {

        System.out.println("Success!");
        final String authHeader = httpRequest.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String oldToken = authHeader.substring(7);
            try {
                String newJwt = jwtUtil.refreshToken(oldToken);
                return ResponseEntity.ok(Map.of("token", newJwt));
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid or expired token for refresh"));
            }
        }

        if (authRequest != null && authRequest.getPassword() != null) {
            try {
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
                );
                final UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getUsername());
                final String jwt = jwtUtil.generateToken(userDetails);
                return ResponseEntity.ok(Map.of("token", jwt));
            } catch (BadCredentialsException e) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid username or password"));
            }
        }
        return ResponseEntity.badRequest().body(Map.of("error", "Invalid request. Provide either credentials in the body or a Bearer token in the header."));
    }
}