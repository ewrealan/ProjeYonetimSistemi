package com.emre.projeyonetimsistemi.config;

import com.emre.projeyonetimsistemi.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        // Public endpoint'leri atla
        final String requestPath = request.getServletPath();
        if (requestPath.startsWith("/api/v1/auth/") || 
            requestPath.startsWith("/swagger-ui") || 
            requestPath.startsWith("/v3/api-docs")) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            // 1. Authorization header'ını kontrol et
            final String authHeader = request.getHeader("Authorization");
            
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                filterChain.doFilter(request, response);
                return;
            }

            // 2. Token'ı ayıkla
            final String jwt = authHeader.substring(7);
            
            // 3. Kullanıcı adını token'dan çıkar
            final String username = jwtService.extractUsername(jwt);

            // 4. Kullanıcı zaten authenticate edilmemişse
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                
                // Veritabanından kullanıcıyı yükle
                UserDetails userDetails = this.userDetailsService.loadUserByUsername(username);

                // 5. Token geçerliliğini kontrol et
                if (jwtService.isTokenValid(jwt, userDetails)) {
                    
                    // Authentication token oluştur
                    UsernamePasswordAuthenticationToken authToken = 
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );
                    
                    authToken.setDetails(
                            new WebAuthenticationDetailsSource().buildDetails(request)
                    );

                    // Security context'e kaydet
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                    
                    log.debug("Kullanıcı authenticate edildi: {}", username);
                } else {
                    log.warn("Geçersiz token: {}", username);
                }
            }

        } catch (Exception e) {
            log.error("JWT Authentication hatası: {}", e.getMessage());
            // Token geçersizse filtreyi geçmesine izin ver, 
            // SecurityConfig 401 döndürecek
        }

        // Filtreleme zincirine devam et
        filterChain.doFilter(request, response);
    }
}
