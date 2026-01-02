package com.Omkar.springbootrest.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // breaking the spring security..
    // disables csrf security
    // let me handle the thing in an stateless manner.

    // Dynamic database connectivity
    // Authentication provider is something that we owe to connect to the database so better than InMemory and suitable for production.
    @Autowired
    private UserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(customizer -> customizer.disable());
        http.authorizeHttpRequests(request -> request.anyRequest().authenticated());
        http.httpBasic(Customizer.withDefaults());
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12); // strength must match
    }


//    @Bean
//    public AuthenticationProvider authProvider() {
//        // PASS THE SERVICE INSIDE THE CONSTRUCTOR
//        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
//
//        // Set the password encoder (this still uses a setter usually, or check if it needs to be in constructor too)
//        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
//
//        return provider;
//    }
}

    // this works for static values.

//    @Bean
//    public UserDetailsService userDetailsService(){ // spring secuirty checks for this like an overcomes
//
//        UserDetails user = User
//                .withDefaultPasswordEncoder()
//                .username("Omkar")
//                .password("Omkar@123")
//                .roles("USER")
//                .build();
//
//        UserDetails admin = User
//                .withDefaultPasswordEncoder()
//                .username("admin")
//                .password("admin@123")
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(user, admin); // not an database generated way not a safe way in production.
//    }


        // this is the imperative way to learn the behind scene of stateless csrf.

//        Customizer<CsrfConfigurer<HttpSecurity>> custCsrf = new Customizer<CsrfConfigurer<HttpSecurity>> (){
//           @Override
//           public void customize(CsrfConfigurer<HttpSecurity> configurer){
//                configurer.disable();
//           }
//        };
//
//         http.csrf(custCsrf);
//
//         Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry> custHttp = new Customizer<AuthorizeHttpRequestsConfigurer<org.springframework.security.config.annotation.web.builders.HttpSecurity>.AuthorizationManagerRequestMatcherRegistry>() {
//             @Override
//             public void customize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry registry) {
//                 registry.anyRequest().authenticated();
//             }
//         };



