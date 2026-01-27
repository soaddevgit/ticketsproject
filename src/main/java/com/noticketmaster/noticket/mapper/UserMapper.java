package com.noticketmaster.noticket.mapper;

import com.noticketmaster.noticket.dto.UserDTO;
import com.noticketmaster.noticket.model.User;

public class UserMapper {

    public UserDTO toDTO(User user) {
        if (user == null)
            return null;

        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
}
