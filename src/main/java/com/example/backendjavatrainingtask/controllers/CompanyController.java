package com.example.backendjavatrainingtask.controllers;


import com.example.backendjavatrainingtask.models.Company;
import com.example.backendjavatrainingtask.models.User;
import com.example.backendjavatrainingtask.services.CompanyServiceInterface;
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

@RequestMapping("/company")
@RestController
public class CompanyController {
    /**
     * Класс Company.
     * В контроллере прописана логика работы с компаниями: Добавление, удаление,
     * редактирование, получение всего списка.
     */
    private final CompanyServiceInterface companyService;
    public CompanyController(CompanyServiceInterface companyService) {
        this.companyService = companyService;
    }
    @Operation(
            summary = "Получение списка всех компаний",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Получение списка всех компаний",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    array = @ArraySchema(schema = @Schema(implementation = Company.class))
                            )
                    )
            })
    @GetMapping("/list")
    public ResponseEntity<List<Company>> getAllCompanies() {
        return ResponseEntity.ok(companyService.getCompanies());
    }
    @Operation(
            summary = "Поиск компании по id",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Компания найдена",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = Company.class))),
                    @ApiResponse(responseCode = "404", description = "Компания не найдена")
            })
    @GetMapping("{id}")
    public ResponseEntity <Company> getCompanyById(
            @Parameter(description = "Поиск компании с данным id")
            @RequestParam(required = true, name = "номер компании") Long id) {
        Company company = companyService.findCompanyById(id);
        if (company == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(company);
        }
    }
    @Operation(
            summary = "Получение списка пользователей компании по ее названию",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Компания найдена",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = Company.class))),
                    @ApiResponse(responseCode = "404", description = "Компания не найдена")
            })
    @GetMapping("{name}")
    public ResponseEntity<Optional<List<User>>> getListUsersByCompanyName(
            @Parameter(description = "Название компании")
            @PathVariable String name) {
        Optional<List<User>> userList = companyService.findUsersByNameCompany(name);
        if (userList.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(userList);
        }
    }

    @Operation(
            summary = "Заведение компании в базу",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Компания заведена в базу",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = Company.class)
                            )
                    ), @ApiResponse(responseCode = "404", description = "Компания не найдена")
            })
    @PostMapping
    public ResponseEntity <Company> createCompany(@RequestBody Company company) {
        return ResponseEntity.ok(companyService.createCompany(company));
    }
    @Operation(
            summary = "Изменение компании в базе",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Измененеие компании в базе",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = Company.class)
                            )
                    )
            })
    @PutMapping
    public ResponseEntity <Company> updateCompany(@RequestBody Company newCompany) {
        Company company = companyService.updateCompany(newCompany);
        if (company == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(company);
        }
    }
    @Operation(
            summary = "Удаление компании из базы",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Удаление компании из базы",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = Company.class)
                            )
                    )
            })
    @DeleteMapping("{id}")
    public ResponseEntity <Company> removeCompany(
            @Parameter (description = "Удаление компании с данным id")
            @RequestParam (required = false, name = "номер компании") Long id) {
        Company company = companyService.deleteCompanyById(id);
        if (company == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.ok(company);
    }


}
