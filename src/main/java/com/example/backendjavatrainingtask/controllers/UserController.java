package com.example.backendjavatrainingtask.controllers;

import com.example.backendjavatrainingtask.DTO.CompanyDTO;
import com.example.backendjavatrainingtask.DTO.UserDTO;
import com.example.backendjavatrainingtask.services.UserServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping("/users")
@RestController
@Tag(name = "\uD83D\uDE4B Пользователи")
public class UserController {
    /**
            * Класс User.
            * В контроллере прописана логика работы с пользователями: Добавление, удаление,
            * редактирование, получение всего списка
  */
        private final UserServiceImpl userService;
        public UserController(UserServiceImpl userService) {
            this.userService = userService;
        }
    @Operation(
            tags = "Пользователи",
            summary = "Получение списка всех пользователей",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Список всех пользователей"),
                    @ApiResponse(responseCode = "404", description = "Пользователи не найдены"),
                    @ApiResponse(responseCode = "500", description = "Ошибка на стороне сервера")

            })

    @GetMapping("/list")
        public ResponseEntity<List<UserDTO>> getAllUsersDTO() {
            return ResponseEntity.ok(userService.getUsersDTO());
        }
    @Operation(
            tags = "Пользователи",
            summary = "Получение пользователя по ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Пользователь найден"),
                    @ApiResponse(responseCode = "404", description = "Пользователь не найден"),
                    @ApiResponse(responseCode = "500", description = "Ошибка на стороне сервера")}
    )

    @GetMapping("{id}")
    public ResponseEntity<UserDTO> getUserDTOById(
            @Parameter(description = "Идентификатор пользователя", required = true)
            @PathVariable Long id) {
        Optional<UserDTO> userDTO = userService.findUserDTOById(id);
        return userDTO.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(
            tags = "Пользователи",
            summary = "Поиск комапании по имени пользователя")
    @GetMapping("/Name/{firstName}/{lastName}")
    public ResponseEntity<CompanyDTO> getCompanyDTOByUserFirstAndLastName(
            @Parameter(description = "Имя пользователя", required = true)
            @PathVariable String firstName,
            @Parameter(description = "Фамилия пользователя", required = true)
            @PathVariable String lastName) {
        Optional<CompanyDTO> companyOpt = userService.findCompanyDTOByFirstNameAndLastName(firstName, lastName);
        return companyOpt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
}
        @Operation(
                tags = "Пользователи",
                summary = "Заведение пользователя в базу",
                responses = {
                        @ApiResponse(responseCode = "200", description = "Пользователь внесен"),
                        @ApiResponse(responseCode = "500", description = "Ошибка на стороне сервера")
                })
        @PostMapping
        public ResponseEntity <UserDTO> createUser(@RequestBody UserDTO userDTO) {
            return ResponseEntity.ok(userService.createUserDTO(userDTO));
        }
        @Operation(
                tags = "Пользователи",
                summary = "Изменение пользователя в базе",
                responses = {
                        @ApiResponse(responseCode = "200", description = "Изменение пользователя в базе"),
                        @ApiResponse(responseCode = "404", description = "Пользователь не найден"),
                        @ApiResponse(responseCode = "500", description = "Ошибка на стороне сервера")
                })
        @PatchMapping
        public ResponseEntity <UserDTO> updateUserDTO(
                @Parameter (description = "Изменение пользователя с данным id")
                @RequestParam (required = false, name = "номер пользователя") Long id,
                @RequestBody UserDTO newUserDTO) {
            UserDTO userDTO = userService.updateUserDTO(id,newUserDTO);
            if (userDTO == null) {
                return ResponseEntity.notFound().build();
            } else {
                return ResponseEntity.ok(userDTO);
            }
        }
        @Operation(
                tags = "Пользователи",
                summary = "Удаление пользователя из базы",
                responses = {
                        @ApiResponse(responseCode = "200", description = "Пользователь удален из базы"),
                        @ApiResponse(responseCode = "404", description = "Пользователь не найден"),
                        @ApiResponse(responseCode = "500", description = "Ошибка на стороне сервера")
                })
        @DeleteMapping("{id}")
        public ResponseEntity<Optional<UserDTO>> removeUserDTO(
                @Parameter (description = "Удаление пользователя с данным id")
                @RequestParam (required = false, name = "номер пользователя") Long id) {
            Optional<UserDTO> userDTO = userService.deleteUserDTOById(id);
            if (userDTO.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
            return ResponseEntity.ok(userDTO);
        }


}
