package com.api.gateway.server.api_gateway;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;
import reactor.core.publisher.Mono;

@Configuration
public class SecurityConfig {

    @Autowired
    private  RoleConverter roleConverter;
    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity httpSecurity) {
        httpSecurity
                .cors(Customizer.withDefaults())
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(exchange -> exchange
//                        .pathMatchers(HttpMethod.GET).hasRole("USER")
//                        .pathMatchers(HttpMethod.PUT).hasRole("ADMIN")
//                        .pathMatchers(HttpMethod.POST).hasRole("ADMIN")
//                        .pathMatchers(HttpMethod.DELETE).hasRole("ADMIN")
                        .anyExchange()
                        .permitAll() )  /// .authenticated() we can use for secure

                .oauth2ResourceServer(config -> config.jwt(
                        jwt -> jwt.jwtAuthenticationConverter(roleExtractor())


                ));

        return httpSecurity.build();
    }
    private Converter<Jwt, ? extends Mono<? extends AbstractAuthenticationToken>> roleExtractor(){
        var jwtAuthenticationConvertor = new JwtAuthenticationConverter();
        jwtAuthenticationConvertor.setJwtGrantedAuthoritiesConverter(roleConverter);
        return new ReactiveJwtAuthenticationConverterAdapter(jwtAuthenticationConvertor);
    }

}
