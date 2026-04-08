//package com.ticket.gateway.security;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.core.Ordered;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.context.ReactiveSecurityContextHolder;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import reactor.core.publisher.Mono;
//
//import java.util.List;
//
//@Component
//@Slf4j
//@RequiredArgsConstructor
//public class JwtAuthFilter implements GlobalFilter, Ordered {
//
//    private final AuthUtil authUtil;
//
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//
//        String path = exchange.getRequest().getURI().getPath();
//        log.info("JwtAuthFilter called for URI: {}", path);
//
//        if (path.startsWith("/api/auth")) {
//            return chain.filter(exchange);
//        }
//
//        String authHeader = exchange.getRequest()
//                .getHeaders()
//                .getFirst(HttpHeaders.AUTHORIZATION);
//
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//            return exchange.getResponse().setComplete();
//        }
//
//        String token = authHeader.substring(7);
//
//        String username = authUtil.getUsernameFromToken(token);
//        List<String> roles = authUtil.getRolesFromToken(token);
//        Long id = authUtil.getCustIdFromToken(token);
//
//        List<SimpleGrantedAuthority> authorities =
//                roles.stream()
//                        .map(SimpleGrantedAuthority::new)
//                        .toList();
//
//        UsernamePasswordAuthenticationToken authentication =
//                new UsernamePasswordAuthenticationToken(username, null, authorities);
//
//
//        ServerHttpRequest mutatedRequest = exchange.getRequest()
//                .mutate()
//                .header("X-Username", username)
//                .header("X-Roles", String.join(",", roles))
//                // .header("X-CustId", String.valueOf(id))
//                .build();
//
//        ServerWebExchange mutatedExchange = exchange.mutate()
//                .request(mutatedRequest)
//                .build();
//
//        log.info("JWT filter executed successfully for user: {}", username);
//
//        return chain.filter(mutatedExchange)
//                .contextWrite(ReactiveSecurityContextHolder.withAuthentication(authentication));
//    }
//
//    @Override
//    public int getOrder() {
//        return 1;
//    }
//}