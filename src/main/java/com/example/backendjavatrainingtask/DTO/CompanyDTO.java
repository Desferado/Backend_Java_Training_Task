package com.example.backendjavatrainingtask.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;

import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CompanyDTO that = (CompanyDTO) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(budget, that.budget);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, budget);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Company {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    budget: ").append(toIndentedString(budget)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
