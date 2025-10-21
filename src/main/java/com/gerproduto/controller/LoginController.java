package com.gerproduto.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gerproduto.entities.Login;
import com.gerproduto.service.LoginService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class LoginController {
	private final LoginService loginService;

	@Autowired
	public LoginController(LoginService loginService) {
		this.loginService = loginService;
	}

	@GetMapping("{id}")
	public ResponseEntity<Login> buscaLoginContronlId(@PathVariable Long id) {
		Login login = loginService.getLoginById(id);
		if (login != null) {
			return ResponseEntity.ok(login);

		} else {
			return ResponseEntity.notFound().build();
		}
	}

	 @PostMapping("/auth")
	    public ResponseEntity<Login> authenticate(@RequestBody Login loginDetails) {
	        Login authenticatedUser = loginService.authenticate(loginDetails.getUsername(), loginDetails.getPassword());

	        if (authenticatedUser != null) {
	            // Retorna 200 OK com os dados do usuário (sem a senha)
	            authenticatedUser.setPassword(null); // Nunca retorne a senha para o front-end
	            return ResponseEntity.ok(authenticatedUser);
	        }
	        // Retorna 401 Unauthorized se as credenciais estiverem incorretas
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	    } 
	 
	@GetMapping("/")
	public ResponseEntity<List<Login>> buscaTodosLoginsControl() {
		List<Login> Logins = loginService.getAllLogins();
		return ResponseEntity.ok(Logins);
	}

	@PostMapping("/register")
	public ResponseEntity<Login> salvaLoginsControl(@RequestBody @Valid Login login) {
		Login salvaLogin = loginService.salvarLogin(login);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaLogin);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Login> alteraLoginControl(@PathVariable Long id,@RequestBody @Valid Login login) {
		Login alteraLogin= loginService.updateLogin(id, login);
		if (alteraLogin != null) {
			return ResponseEntity.ok(login);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Login> apagaLoginControl(@PathVariable Long id) {
		boolean apagar = loginService.deleteLogin(id);
		if (apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}