package es.elpajaroverde.controllers;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import es.elpajaroverde.dtos.request.LoginRequestDTO;
import es.elpajaroverde.services.ILoginService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@Controller
@RequestMapping("/auth")
public class LoginController {
	
	private ILoginService service;

	public LoginController(ILoginService service) {
		super();
		this.service = service;
	}

	@GetMapping("/login")
    public String mostrarLogin() {
        return "auth/login"; 
    }

    @PostMapping("/login")
    public String procesarLogin(@ModelAttribute LoginRequestDTO req, 
                                HttpServletResponse response,
                                Model model) {
    	try {
            String token = service.login(req.getEmail(), req.getPassword());

            Cookie cookie = new Cookie("jwt", token);
            cookie.setHttpOnly(true);
            cookie.setPath("/");
            cookie.setMaxAge(86400);
            cookie.setSecure(true);
            response.addCookie(cookie);

            return "redirect:/private/dashboard";

        } catch (BadCredentialsException e) {
            model.addAttribute("error", "Credenciales incorrectas");
            return "auth/login";
        }
    }
}
