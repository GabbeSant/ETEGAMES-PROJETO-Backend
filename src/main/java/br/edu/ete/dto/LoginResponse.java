package br.edu.ete.dto;
public record LoginResponse(String accessToken, String tokenType, long expiresIn) {}
