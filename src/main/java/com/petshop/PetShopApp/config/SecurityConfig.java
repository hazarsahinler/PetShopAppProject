package com.petshop.PetShopApp.config;

import com.petshop.PetShopApp.config.CustomAuthenticationSuccessHandler;
import lombok.RequiredArgsConstructor; // Lombok import'unu ekle
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor // Manuel constructor yerine bu notasyonu kullanıyoruz.
public class SecurityConfig {

    // @RequiredArgsConstructor sayesinde 'final' olan bu alan için constructor otomatik olarak oluşturulur.
    private final CustomAuthenticationSuccessHandler customAuthenticationSuccessHandler;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // Statik kaynaklara ve KAYIT sayfasına herkesin erişmesine izin ver.
                        .requestMatchers("/css/**", "/js/**", "/img/**", "/lib/**", "/register").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .anyRequest().permitAll()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/perform_login")

                        // --- EN ÖNEMLİ DEĞİŞİKLİK BURADA ---
                        // .defaultSuccessUrl("/admin", true) satırını siliyoruz.
                        // Yerine bizim özel yönlendirme yöneticimizi (handler) kullanıyoruz.
                        .successHandler(customAuthenticationSuccessHandler)

                        .failureUrl("/login?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true")
                        .permitAll()
                );

        return http.build();
    }
}