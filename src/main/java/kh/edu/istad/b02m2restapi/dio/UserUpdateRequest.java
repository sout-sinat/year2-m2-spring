package kh.edu.istad.b02m2restapi.dio;

public record UserUpdateRequest(
        String name,
        Boolean isActive
) {
}
