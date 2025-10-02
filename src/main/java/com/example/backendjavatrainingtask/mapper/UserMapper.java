package com.example.backendjavatrainingtask.mapper;
import com.example.backendjavatrainingtask.DTO.UserDTO;
import com.example.backendjavatrainingtask.models.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;


@Mapper(componentModel = "spring")
@Component
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    User UserDTOToUser(UserDTO userDTO);
    UserDTO toUserDTO(User user);

}
