package com.example.backendjavatrainingtask.controllers;


import com.example.backendjavatrainingtask.DTO.CompanyDTO;
import com.example.backendjavatrainingtask.DTO.UserDTO;
import com.example.backendjavatrainingtask.models.Company;
import com.example.backendjavatrainingtask.services.CompanyServiceInterface;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping("/companies")
@RestController
@Tag(name = "\uD83D\uDE4B Компании")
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
            tags = "Компании",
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
    public ResponseEntity<List<CompanyDTO>> getAllCompanies() {
        return ResponseEntity.ok(companyService.getCompaniesDTO());
    }
    @Operation(
            tags = "Компании",
            summary = "Поиск компании по id",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Компания найдена",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = Company.class))),
                    @ApiResponse(responseCode = "404", description = "Компания не найдена")
            })
    @GetMapping("/ID/{id}")
    public ResponseEntity <CompanyDTO> getCompanyById(
            @Parameter(description = "Поиск компании с данным id")
            @RequestParam(name = "номер компании") Long id) {
        CompanyDTO company = companyService.findCompanyDTOById(id);
        if (company == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(company);
        }
    }
    @Operation(
            tags = "Компании",
            summary = "Получение списка пользователей компании по ее названию",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Компания найдена",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = Company.class))),
                    @ApiResponse(responseCode = "404", description = "Компания не найдена")
            })
    @GetMapping("/Name/{name}")
    public ResponseEntity<Optional<List<UserDTO>>> getListUsersByNameCompany(
            @Parameter(description = "Название компании")
            @PathVariable String name) {
        Optional<List<UserDTO>> userList = companyService.findUsersByNameCompany(name);
        if (userList.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(userList);
        }
    }

    @Operation(
            tags = "Компании",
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
    public ResponseEntity<Optional<CompanyDTO>> createCompany(@RequestBody CompanyDTO companyDTO) {
        return ResponseEntity.ok(companyService.createCompanyDTO(companyDTO));
    }
    @Operation(
            tags = "Компании",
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
    @PatchMapping
    public ResponseEntity<Optional<CompanyDTO>> updateCompanyDTO(
            @Parameter (description = "Изменение компании с данным id")
            @RequestParam (required = false, name = "номер компании") Long id,
            @RequestBody CompanyDTO newCompanyDTO) {
        Optional<CompanyDTO> company = companyService.updateCompanyDTO(id, newCompanyDTO);
        if (company.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(company);
        }
    }
    @Operation(
            tags = "Компании",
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
    public ResponseEntity <CompanyDTO> removeCompany(
            @Parameter (description = "Удаление компании с данным id")
            @RequestParam (required = false, name = "номер компании") Long id) {
        CompanyDTO companyDTO = companyService.deleteCompanyDTOById(id);
        if (companyDTO == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.ok(companyDTO);
    }


}
