package es.elpajaroverde.services.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import es.elpajaroverde.security.JwtTokenProvider;
import es.elpajaroverde.services.ILoginService;

@Service
public class LoginServiceImpl implements ILoginService {

    private AuthenticationManager authManager;
    private JwtTokenProvider jwtUtil;
	
	public LoginServiceImpl(AuthenticationManager authManager, JwtTokenProvider jwtUtil) {
		super();
		this.authManager = authManager;
		this.jwtUtil = jwtUtil;
		
	}

	@Override
	public String login(String email, String password) {
		
		Authentication auth = authManager
				.authenticate(new UsernamePasswordAuthenticationToken(email, password));
		
		return jwtUtil.generateToken(auth.getName());
			
	}

}
