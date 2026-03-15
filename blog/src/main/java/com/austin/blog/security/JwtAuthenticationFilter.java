package com.austin.blog.security;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.filter.OncePerRequestFilter;

import com.austin.blog.service.AuthenticationService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final AuthenticationService authenticationService;

    // URLs públicas que não requerem autenticação
    private static final List<String> PUBLIC_URLS = Arrays.asList(
        "/api/v1/auth/login",
        "/api/v1/posts",
        "/api/v1/categories",
        "/api/v1/tags",
        "/actuator"
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
                                    throws ServletException, IOException {
        
        String requestPath = request.getRequestURI();
        
        // Não valida token para URLs públicas
        if (!isPublicUrl(requestPath)) {
            try {
                String token = extractToken(request);
                if (token != null && !token.isEmpty()) {
                    UserDetails userDetails = authenticationService.validateToken(token);
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                    );
                    SecurityContextHolder.getContext().setAuthentication(authentication);

                    if (userDetails instanceof BlogUserDetails) {
                        request.setAttribute("userId", ((BlogUserDetails) userDetails).getId());
                    }
                }
            } catch (Exception e) {
                // Log the exception or handle it as needed
                System.out.println("Token validation failed: " + e.getMessage());
            }
        }
        
        filterChain.doFilter(request, response);
    }

    private String extractToken(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    private boolean isPublicUrl(String requestPath) {
        return PUBLIC_URLS.stream()
            .anyMatch(requestPath::startsWith);
    }

}
