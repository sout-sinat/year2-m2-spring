package kh.edu.istad.b02m2restapi.dio;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String username,
        Boolean isActive
) {
}
