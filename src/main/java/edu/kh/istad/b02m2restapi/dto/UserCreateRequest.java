package edu.kh.istad.b02m2restapi.dto;

public record UserCreateRequest(

        String username,
        String password,
        String name

) { }
