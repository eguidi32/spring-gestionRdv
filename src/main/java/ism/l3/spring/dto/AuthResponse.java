package ism.l3.spring.dto;

public record AuthResponse(
    String token,
    String type,
    long expiresIn,
    String username
) {
}
