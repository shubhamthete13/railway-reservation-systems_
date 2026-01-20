package com.example.railway.dto;

public class LoginDTO {

    private String email;
    private String password;
    private String role; // Added role field

    // Constructor with role
    public LoginDTO(String email, String password, String role) {
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Default constructor
    public LoginDTO() {
    }

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "LoginDTO [email=" + email + ", password=" + password + ", role=" + role + "]";
    }

	public Object getMessage() {
		// TODO Auto-generated method stub
		return null;
	}
}
