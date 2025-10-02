package com.example.backendjavatrainingtask.controllers;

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
                                    array = @ArraySchema(schema = @Schema(implementation = User.class))))
            })

    @GetMapping("/list")
        public ResponseEntity<List<User>> getAllUsers() {
            return ResponseEntity.ok(userService.getUsers());
        }
    @Operation(
            summary = "Получение пользователя по ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Пользователь найден",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = User.class))),
                    @ApiResponse(responseCode = "404", description = "Пользователь не найден")}
    )

    @GetMapping("{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        Optional<User> user = userService.findUserById(id);
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Поиск комапании по имени пользователя",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Пользователь найден",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = User.class))),
                    @ApiResponse(responseCode = "404", description = "Пользователь не найден")})
    @GetMapping("/{firstName}/{secondName}")
    public ResponseEntity<Company> getCompanyByUserFirstAndSecondName(
            @Parameter(description = "Имя пользователя")
            @PathVariable String firstName,
            @Parameter(description = "Фамилия пользователя")
            @PathVariable String secondName) {
        Optional<Company> companyOpt = userService.findCompanyByFirstNameAndSecondName(firstName, secondName);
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
                                        schema = @Schema(implementation = User.class)
                                )
                        ), @ApiResponse(responseCode = "404", description = "Пользователь не найден")
                })
        @PostMapping
        public ResponseEntity <User> createUser(@RequestBody User User) {
            return ResponseEntity.ok(userService.createUser(User));
        }
        @Operation(
                summary = "Изменение пользователя в базе",
                responses = {
                        @ApiResponse(
                                responseCode = "200",
                                description = "Измененеие пользователя в базе",
                                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = User.class)
                                )
                        )
                })
        @PutMapping
        public ResponseEntity <User> updateUser(@RequestBody User newUser) {
            User User = userService.updateUser(newUser);
            if (User == null) {
                return ResponseEntity.notFound().build();
            } else {
                return ResponseEntity.ok(User);
            }
        }
        @Operation(
                summary = "Удаление пользователя из базы",
                responses = {
                        @ApiResponse(
                                responseCode = "200",
                                description = "Удаление пользователя из базы",
                                content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                        schema = @Schema(implementation = User.class)
                                )
                        )
                })
        @DeleteMapping("{id}")
        public ResponseEntity<Optional<User>> removeUser(
                @Parameter (description = "Удаление пользователя с данным id")
                @RequestParam (required = false, name = "номер пользователя") Long id) {
            Optional<User> User = userService.deleteUserById(id);
            if (User.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
            return ResponseEntity.ok(User);
        }


}
