package by.iba.diploma_101_back.config;

import by.iba.diploma_101_back.service.AuthService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthService authService) throws Exception {
        http.cors().and().csrf().disable();

        http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        http.addFilterBefore(new AuthCookieFilter(authService), UsernamePasswordAuthenticationFilter.class);
        http.exceptionHandling().authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED));

        http.authorizeRequests()
                .antMatchers("/", "/style.css", "/error", "/api/auth/**").permitAll()
                .antMatchers(HttpMethod.GET,
                        "/api/doctors/**",
                        "/api/departments",
                        "/api/offers",
                        "/api/services/**",
                        "/api/specializations",
                        "/api/schedules/**",
                        "/api/reviews/**").permitAll()
                .antMatchers(HttpMethod.POST, "/api/callback", "/api/reviews").permitAll()
                .anyRequest().authenticated();

        return http.build();
    }

}
