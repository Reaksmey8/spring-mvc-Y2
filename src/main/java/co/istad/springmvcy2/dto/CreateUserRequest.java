package co.istad.springmvcy2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreateUserRequest(

        @NotBlank(message = "name is required")
        @Size(min = 2, max = 50)
        String name,

<<<<<<< HEAD
        @NotBlank(message = "username is required")
=======
        @NotBlank(message = "name is required")
>>>>>>> 7dabc1135da61c55b61dc2a3eeb4e73c25d84817
        @Size(min = 2, max = 150)
        String username,

        @NotBlank(message = "password is required")
<<<<<<< HEAD
        @Size(min = 12, max = 50)
=======
>>>>>>> 7dabc1135da61c55b61dc2a3eeb4e73c25d84817
        String password,

        @NotBlank(message = "confirm password is required")
        String confirmPassword

) {
}
