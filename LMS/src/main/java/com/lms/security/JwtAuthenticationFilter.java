package com.lms.security;

import com.lms.service.CustomUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
          final String authHeader=request.getHeader("Authorization");
          String username=null;
          String jwt=null;

          if(authHeader!=null && authHeader.startsWith("Bearer")){
              jwt=authHeader.substring(7);
              username=jwtUtil.extractUsername(jwt);
          }

        if (request.getMethod().equalsIgnoreCase("OPTIONS")) {
            filterChain.doFilter(request, response);
            return;
        }

        System.out.println("Request Path: " + request.getServletPath());
        System.out.println("Authorization Header: " + authHeader);


        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            var userDetails = userDetailsService.loadUserByUsername(username);

            if (jwtUtil.validateToken(jwt)) {
                // Use authorities from UserDetails (already fixed)
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }



        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        System.out.println("Path in shouldNotFilter: " + path);

        // Public endpoints — bypass JWT check
        return  path.equals("/courseRequests/submit") ||
                path.startsWith("/auth/") ||
                path.startsWith("/category/getAllCategories") ||
                path.startsWith("/subcategory/getByCategory") ||
                path.startsWith("/courses/getBySubcategory") ||
                path.startsWith("/v3/api-docs") ||
                path.startsWith("/swagger-ui");
    }

}
