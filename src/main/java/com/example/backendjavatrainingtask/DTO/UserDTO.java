package com.example.backendjavatrainingtask.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import jakarta.validation.constraints.NotNull;

import java.util.Objects;

public class UserDTO {
        @JsonProperty("id")
        @NotNull
        private Long id;

        @JsonProperty("firstName")
        @NotNull
        private String firstName;

        @JsonProperty("lastName")
        @NotNull
        private String lastName;

        @JsonProperty("phone")
        @NotNull
        private String phone;

        public UserDTO id(Long id) {
            this.id = id;
            return this;
        }

        /**
         * id пользователя
         *
         * @return id
         */
        @ApiModelProperty(value = "id пользователя")


        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }


        public UserDTO firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        /**
         * имя пользователя
         *
         * @return firstName
         */
        @ApiModelProperty(value = "имя пользователя")


        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public UserDTO lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        /**
         * фамилия пользователя
         *
         * @return lastName
         */
        @ApiModelProperty(value = "фамилия пользователя")


        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public UserDTO phone(String phone) {
            this.phone = phone;
            return this;
        }

        /**
         * телефон пользователя
         *
         * @return phone
         */
        @ApiModelProperty(value = "телефон пользователя")


        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            UserDTO userDTO = (UserDTO) o;
            return Objects.equals(id, userDTO.id) && Objects.equals(firstName, userDTO.firstName) && Objects.equals(lastName, userDTO.lastName) && Objects.equals(phone, userDTO.phone);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, firstName, lastName, phone);
        }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class User {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    firstName: ").append(toIndentedString(firstName)).append("\n");
        sb.append("    lastName: ").append(toIndentedString(lastName)).append("\n");
        sb.append("    phone: ").append(toIndentedString(phone)).append("\n");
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
