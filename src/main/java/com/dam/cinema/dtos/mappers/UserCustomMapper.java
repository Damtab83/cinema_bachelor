package com.dam.cinema.dtos.mappers;

import com.dam.cinema.dtos.requests.UserCustomRequestDto;
import com.dam.cinema.dtos.responses.UserCustomResponseDto;
import com.dam.cinema.entities.UserCustom;
import org.springframework.stereotype.Component;

@Component
public class UserCustomMapper {

    public UserCustom toEntity(UserCustomRequestDto dto) {
        UserCustom user = new UserCustom();
        user.setFirstname(dto.firstname());
        user.setLastname(dto.lastname());
        user.setEmail(dto.email());
        user.setRole(dto.role());
        return user;
    }

    public UserCustomResponseDto toResponseDto(UserCustom user) {
        return new UserCustomResponseDto(
                user.getUserCustomId(),
                user.getFirstname(),
                user.getLastname(),
                user.getEmail(),
                user.getRole()
        );
    }
}
