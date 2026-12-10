package edu.kh.istad.b02m2restapi.dto;

public record UserDeleteRequest(

        String username,
        String password,
        String name

) {}
