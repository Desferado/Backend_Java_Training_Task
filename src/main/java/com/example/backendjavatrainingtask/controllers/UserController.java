package com.example.backendjavatrainingtask.controllers;

import com.example.backendjavatrainingtask.DTO.CompanyDTO;
import com.example.backendjavatrainingtask.DTO.UserDTO;
import com.example.backendjavatrainingtask.mapper.CompanyMapper;
import com.example.backendjavatrainingtask.models.Company;
import com.example.backendjavatrainingtask.models.User;
import com.example.backendjavatrainingtask.services.UserServiceInterface;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping("/user")
@RestController
public class UserController {
    /**
            * Класс User.
            * В контроллере прописана логика работы с пользователями: Добавление, удаление,
            * редактирование, получение всего списка.
  */
        private final UserServiceInterface userService;
        public UserController(UserServiceInterface userService) {
            this.userService = userService;
        }
    @Operation(
            summary = "Получение списка всех пользователей",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Список всех пользователей",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    array = @ArraySchema(schema = @Schema(implementation = UserDTO.class))))
            })

    @GetMapping("/list")
        public ResponseEntity<List<UserDTO>> getAllUsers() {
            return ResponseEntity.ok(userService.getUsersDTO());
        }
    @Operation(
            summary = "Получение пользователя по ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Пользователь найден",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = UserDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Пользователь не найден")}
    )

    @GetMapping("{id}")
    public ResponseEntity<UserDTO> getUserDTOById(@PathVariable Long id) {
        Optional<UserDTO> userDTO = userService.findUserDTOById(id);
        return userDTO.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Поиск комапании по имени пользователя",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Пользователь найден",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = UserDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Пользователь не найден")})
    @GetMapping("/{firstName}/{lastName}")
    public ResponseEntity<CompanyDTO> getCompanyDTOByUserFirstAndLastName(
            @Parameter(description = "Имя пользователя")
            @PathVariable String firstName,
            @Parameter(description = "Фамилия пользователя")
            @PathVariable String lastName) {
        Optional<CompanyDTO> companyOpt = userService.findCompanyDTOByFirstNameAndLastName(firstName, lastName);
        return companyOpt.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
}
        @Operation(
                summary = "Заведение пользователя в базу",
                responses = {
                        @ApiResponse(
                                responseCode = "200",
                                description = "Пользователь внесен в базу",
                                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = UserDTO.class)
                                )
                        ), @ApiResponse(responseCode = "404", description = "Пользователь не найден")
                })
        @PostMapping
        public ResponseEntity <UserDTO> createUser(@RequestBody UserDTO userDTO) {
            return ResponseEntity.ok(userService.createUserDTO(userDTO));
        }
        @Operation(
                summary = "Изменение пользователя в базе",
                responses = {
                        @ApiResponse(
                                responseCode = "200",
                                description = "Измененеие пользователя в базе",
                                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = UserDTO.class)
                                )
                        )
                })
        @PutMapping
        public ResponseEntity <UserDTO> updateUserDTO(@RequestBody UserDTO newUser) {
            UserDTO userDTO = userService.updateUserDTO(newUser);
            if (userDTO == null) {
                return ResponseEntity.notFound().build();
            } else {
                return ResponseEntity.ok(userDTO);
            }
        }
        @Operation(
                summary = "Удаление пользователя из базы",
                responses = {
                        @ApiResponse(
                                responseCode = "200",
                                description = "Удаление пользователя из базы",
                                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = UserDTO.class)
                                )
                        )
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
