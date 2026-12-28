package com.spring.www.ejercicios.NombreCliente;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CustomerDTO {

    private Integer customerId;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String nationality;
    private String documentCode;
    private String documentNumber;
    private String phoneNumber;
    private String email;
    private String audUser;
    private String codBranch;
    private LocalDateTime audDate;

    public CustomerDTO() {
    }

    public CustomerDTO(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public CustomerDTO(Integer customerId,
                       String firstName,
                       String lastName,
                       LocalDate birthDate,
                       String nationality,
                       String documentCode,
                       String documentNumber,
                       String phoneNumber,
                       String email,
                       String audUser,
                       String codBranch,
                       LocalDateTime audDate) {

        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.nationality = nationality;
        this.documentCode = documentCode;
        this.documentNumber = documentNumber;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.audUser = audUser;
        this.codBranch = codBranch;
        this.audDate = audDate;
    }


    public CustomerDTO(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getDocumentCode() {
        return documentCode;
    }

    public void setDocumentCode(String documentCode) {
        this.documentCode = documentCode;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAudUser() {
        return audUser;
    }

    public void setAudUser(String audUser) {
        this.audUser = audUser;
    }

    public String getCodBranch() {
        return codBranch;
    }

    public void setCodBranch(String codBranch) {
        this.codBranch = codBranch;
    }

    public LocalDateTime getAudDate() {
        return audDate;
    }

    public void setAudDate(LocalDateTime audDate) {
        this.audDate = audDate;
    }
}
