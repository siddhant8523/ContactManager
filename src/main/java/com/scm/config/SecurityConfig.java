package com.scm.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.scm.services.impl.SecurityCustomUserDetailService;

import lombok.RequiredArgsConstructor;


@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final LoginSuccessHandler loginSuccessHandler;
    
    private final SecurityCustomUserDetailService userDetailService;
    
    private final OAuthenticationSuccessHandler  handler;

    //Authentication Provider Configuration
    @Bean
    public DaoAuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider daoAuthenticationProvider=new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(userDetailService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return daoAuthenticationProvider;
        
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity)throws Exception{
        httpSecurity.authorizeHttpRequests(autherize ->{
            autherize.requestMatchers("/user/**").authenticated();
            autherize.anyRequest().permitAll();
        });
        
        httpSecurity.formLogin(formLogin ->{
            //We can also do chain method accessing 
            formLogin.loginPage("/login");
            formLogin.loginProcessingUrl("/authenticate");
                formLogin.successHandler(loginSuccessHandler); 
            formLogin.usernameParameter("email");
            formLogin.passwordParameter("password");
        });



        //OAuth Authentication
        httpSecurity.oauth2Login(oauth ->{
            oauth.loginPage("/login");
            oauth.successHandler(handler);
        });

        //Log out Configuration
        httpSecurity.csrf(AbstractHttpConfigurer::disable);
            httpSecurity.logout(logout ->{
                logout.logoutUrl("/do-logout");
                logout.logoutSuccessUrl("/login?logout=true");
        });
        return httpSecurity.build();
    }

    //password encoder Using BCrypt
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
