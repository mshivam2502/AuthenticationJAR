package org.authentication;

import org.authentication.DTO.ValidationResult;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String hashedPass = PasswordUtility.hashPassword("12345Shiva");

        System.out.println("Checking is Login Credentials valid: ");
        System.out.println(PasswordUtility.isAuthenticated("12345Shiva",hashedPass));

        JwtUtility jwtUtility = new JwtUtility();

        String authToken = jwtUtility.generateAuthToken("shiva","Admin");

        System.out.println(authToken);

        System.out.println("Validating Auth token: ");
        ValidationResult validationResult = jwtUtility.validateAuthToken(authToken);
        System.out.println(validationResult.getUsername() + "\n\n" + validationResult.getRole()
                + "\n\n" + validationResult.isAuthenticated());

    }
}