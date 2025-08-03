//package com.example.mobilebankingapi2.security;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.convert.converter.Converter;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.oauth2.jwt.Jwt;
//import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
//import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//
//import java.util.Collection;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//
//    private final PasswordEncoder passwordEncoder;
//
//    private final String ROLE_ADMIN = "ADMIN";
//    private final String ROLE_STAFF = "STAFF";
//    private final String ROLE_CUSTOMER = "CUSTOMER";
//
//    public SecurityConfig(PasswordEncoder passwordEncoder) {
//        this.passwordEncoder = passwordEncoder;
//    }
//
//    @Bean
//    public InMemoryUserDetailsManager configureUsers() {
//        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
//        UserDetails admin = User.builder()
//                .username("admin")
//                .password(passwordEncoder.encode("pwd@123"))
//                .roles(ROLE_ADMIN)
//                .build();
//        manager.createUser(admin);
//
//        UserDetails staff = User.builder()
//                .username("staff")
//                .password(passwordEncoder.encode("pwd@123"))
//                .roles(ROLE_STAFF)
//                .build();
//        manager.createUser(staff);
//
//        UserDetails customer = User.builder()
//                .username("customer")
//                .password(passwordEncoder.encode("pwd@123"))
//                .roles(ROLE_CUSTOMER)
//                .build();
//        manager.createUser(customer);
//
//        return manager;
//    }
//
//
//    @Bean
//    public SecurityFilterChain configureApiSecurity(HttpSecurity http) throws Exception {
//
//        // Make all endpoints secured
//        http.authorizeHttpRequests(endpoints -> endpoints
//                .requestMatchers(HttpMethod.POST, "/api/v1/customers/**")
//                .hasAnyRole(ROLE_ADMIN, ROLE_STAFF)
//                .requestMatchers(HttpMethod.PUT, "/api/v1/customers/**")
//                .hasAnyRole(ROLE_ADMIN, ROLE_STAFF)
//                .requestMatchers(HttpMethod.DELETE, "/api/v1/customers/**")
//                .hasAnyRole(ROLE_ADMIN)
//                .requestMatchers(HttpMethod.GET, "/api/v1/customers/**")
//                .hasAnyRole(ROLE_ADMIN, ROLE_STAFF, ROLE_CUSTOMER)
//                .requestMatchers("/api/v1/accounts/**")
//                .hasAnyRole(ROLE_ADMIN, ROLE_STAFF, ROLE_CUSTOMER)
//                .anyRequest()
//                .authenticated()
//        );
//
//        // Disable form login of web
//        http.formLogin(form -> form.disable());
//
//        // Set security mechanism = HTTP Basic Authentication => JWT, OAUTH2
//        http.httpBasic(Customizer.withDefaults());
//
//        // CSRF common protection -> CSRF token
//        http.csrf(token -> token.disable());
//
//        // Make stateless API
//        http.sessionManagement(session ->
//                session.sessionCreationPolicy(
//                        SessionCreationPolicy.STATELESS
//                ));
//
//        return http.build();
//    }
//
//
//    @Bean
//    public JwtAuthenticationConverter jwtAuthenticationConverter() {
//
//        Converter<Jwt, Collection<GrantedAuthority>> jwtGrantedAuthoritiesConverter = jwt -> {
//            Map<String, Collection<String>> realmAccess = jwt.getClaim("realm_access");
//            Collection<String> roles = realmAccess.get("roles");
//
//            return roles.stream()
//                    .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
//                    .collect(Collectors.toList());
//        };
//
//
//        JwtAuthenticationConverter jwtConverter = new JwtAuthenticationConverter();
//        jwtConverter.setJwtGrantedAuthoritiesConverter(jwtGrantedAuthoritiesConverter);
//
//        return jwtConverter;
//    }
//
////    private final PasswordEncoder passwordEncoder;
////
////    public SecurityConfig(PasswordEncoder passwordEncoder) {
////        this.passwordEncoder = passwordEncoder;
////    }
////
//////    @Bean
//////    public SecurityFilterChain configureApiSecurity(HttpSecurity http) throws Exception {
//////
//////
//////
//////        return http.build();
//////    }
////
////
////
////
////    private final String ROLE_ADMIN = "ADMIN";
////    private final String ROLE_STAFF = "STAFF";
////    private final String ROLE_CUSTOMER = "CUSTOMER";
////
////    @Bean
////    public InMemoryUserDetailsManager configureUser(){
////        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
////        UserDetails admin = User.builder()
////                .username("admin")
////                .password(passwordEncoder.encode("rith72"))
////                .roles(ROLE_ADMIN)
////                .build();
////        manager.createUser(admin);
////
////        UserDetails staff = User.builder()
////                .username("staff")
////                .password(passwordEncoder.encode("rith72"))
////                .roles(ROLE_STAFF)
////                .build();
////        manager.createUser(staff);
////
////        UserDetails customer = User.builder()
////                .username("customer")
////                .password(passwordEncoder.encode("rith72"))
////                .roles(ROLE_CUSTOMER)
////                .build();
////        manager.createUser(customer);
////
////        return manager;
////    }
////
////
////
////    @Bean
////    public SecurityFilterChain configureSecurity(HttpSecurity http) throws Exception {
////        http.authorizeHttpRequests(endpoints -> endpoints
////                .requestMatchers(HttpMethod.POST, "/api/v1/customers/**").hasAnyRole(ROLE_ADMIN, ROLE_STAFF)
////                .requestMatchers(HttpMethod.PUT, "/api/v1/customers/**").hasAnyRole(ROLE_ADMIN, ROLE_STAFF)
////                .requestMatchers(HttpMethod.DELETE, "/api/v1/customers/**").hasAnyRole(ROLE_ADMIN)
////                .requestMatchers(HttpMethod.GET, "/api/v1/customers/**").hasAnyRole(ROLE_ADMIN, ROLE_STAFF, ROLE_CUSTOMER)
////                .requestMatchers("/api/v1/customers/**").hasAnyRole(ROLE_ADMIN, ROLE_STAFF, ROLE_CUSTOMER)
////                .anyRequest()
////                .authenticated());
////
////        // Disable form login of web
////        http.formLogin(form -> form.disable());
////
////        // Set security mechanism = HTTP Basic Authentication => JWT, OAUTH2
////        http.httpBasic(Customizer.withDefaults());
////
////        // CSRF common protection -> CSRF token
////        http.csrf(token -> token.disable());
////
////        // Make stateless API
////        http.sessionManagement(session ->
////                session.sessionCreationPolicy(
////                        SessionCreationPolicy.STATELESS
////                ));
////
////
////        return http.build();
////    }
//
//}
