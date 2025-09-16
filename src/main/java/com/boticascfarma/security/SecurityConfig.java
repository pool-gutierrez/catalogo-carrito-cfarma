package com.boticascfarma.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.boticascfarma.service.impl.ClienteServiceImpl;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

	@Autowired
	private ClienteServiceImpl clienteServiceImpl;
	
	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.userDetailsService(clienteServiceImpl);
		auth.authenticationProvider(daoAuthenticationProvider());
	}

	@Override
	protected void configure(HttpSecurity http) throws Exception {
		http.authorizeRequests()
		    .antMatchers("/","/producto/**","/login","/cuenta/registrar").permitAll()
		    .antMatchers("/cuenta","/cuenta/").authenticated()
		    .antMatchers("/carrito/**").authenticated()
		    .antMatchers("/pedido/**").authenticated();
	
		http.authorizeRequests().and().formLogin().loginPage("/login").permitAll()
			.usernameParameter("correo").passwordParameter("contrasena").defaultSuccessUrl("/")
			.failureUrl("/login?error");
		
		http.rememberMe().key("uniqueAndSecret").rememberMeParameter("chkRemenber")
			.tokenValiditySeconds(86400)
			.and().logout().permitAll().logoutUrl("/logout")
			.deleteCookies("JSESSIONID","remember-me").clearAuthentication(true).invalidateHttpSession(true);
	
		http.authorizeRequests().and()
	    	.exceptionHandling().accessDeniedPage("/login?denied");
	}
	
	@Bean
	public BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public DaoAuthenticationProvider daoAuthenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(clienteServiceImpl);
		provider.setPasswordEncoder(bCryptPasswordEncoder());
		return provider;
	}	
}
