package com.example.backendjavatrainingtask.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

public class CompanyDTO {
    @JsonProperty("id")
    private Long id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("budget")
    private Long budget;

    public CompanyDTO id (Long id) {
        this.id = id;
        return this;
    }
    /**
     * id компании
     *
     * @return id
     */
    @ApiModelProperty(value = "id компании")


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CompanyDTO name (String name) {
        this.name = name;
        return this;
    }

    /**
     * Название компании
     *
     * @return name
     */
    @ApiModelProperty(value = "название компании")


    public String name() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CompanyDTO budget (Long budget) {
        this.budget = budget;
        return this;
    }

    /**
     * Бюджет компании
     *
     * @return budget
     */
    @ApiModelProperty(value = "бюджет компании")


    public Long getBudget() {
        return budget;
    }

    public void setBudget(Long budget) {
        this.budget = budget;
    }
}
