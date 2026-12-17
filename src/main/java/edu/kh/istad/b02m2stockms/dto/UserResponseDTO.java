package edu.kh.istad.b02m2stockms.dto;

import java.util.UUID;



public record UserResponseDTO (



        UUID id,
        String name,
        Boolean isActive

    )  {}