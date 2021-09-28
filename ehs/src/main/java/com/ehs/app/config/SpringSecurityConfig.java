package com.ehs.app.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.web.access.AccessDeniedHandler;


@Configuration
public class SpringSecurityConfig extends WebSecurityConfigurerAdapter {

    private final AccessDeniedHandler accessDeniedHandler;
    
  
    @Autowired
    public SpringSecurityConfig(AccessDeniedHandler accessDeniedHandler) {
        this.accessDeniedHandler = accessDeniedHandler;     
    }
/**
 * Configuration
 */
    @Override
    protected void configure(HttpSecurity http) throws Exception {
    	http.cors().and().csrf().disable().authorizeRequests()		
		.antMatchers("/ehs")
		.permitAll()
       .and()
        .formLogin().loginProcessingUrl("/login/{emp_code}")
       // .formLogin().loginProcessingUrl("/login/{emp_code}/{emp_pass}")
        .permitAll()
        .and()
        .logout().logoutUrl("logout")
        .permitAll()
        .and()
        .exceptionHandling().accessDeniedHandler(accessDeniedHandler)
        // Fix for H2 console
        .and().headers().frameOptions().disable();
    }

    
}
