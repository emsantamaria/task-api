package com.docencia.tasks.business;

import org.springframework.stereotype.Service;
@Service
public class AuthService {

  private static final String CURRENT_USERNAME = "user";
  private static final String CURRENT_PASSWORD = "pass";
  /**
   * Valida las credenciales 
   * @param username nombre del usuario
   * @param password contraseña del usuario
   * @return true o false 
   */
  public boolean validateCredentials(String username, String password) {
    return CURRENT_USERNAME.equals(username) && CURRENT_PASSWORD.equals(password);
  }
}