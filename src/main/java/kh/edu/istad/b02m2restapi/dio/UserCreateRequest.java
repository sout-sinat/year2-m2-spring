package kh.edu.istad.b02m2restapi.dio;

public record UserCreateRequest(
        String name,
        String username,
        String password
) {
}

