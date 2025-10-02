package com.example.backendjavatrainingtask.mapper;
import com.example.backendjavatrainingtask.DTO.UserDTO;
import com.example.backendjavatrainingtask.models.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;


@Mapper(componentModel = "spring")
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
    @Mapping(target = "id", source = "id")
    User UserDTOToUser(UserDTO userDTO);
    @Mapping(target = "id", ignore = true)
    UserDTO toUserDTO(User user);

//    void updateUserDTOToUser(UpdateUserDTO updateUserDTO, @MappingTarget User user);

  //  UpdateUserDTO userToUpdateUserDTO(User user);
}
