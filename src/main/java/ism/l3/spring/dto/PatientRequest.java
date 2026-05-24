package ism.l3.spring.dto;

import lombok.Data;

@Data
public class PatientRequest {
    private String nom;
    private String prenom;
    private String telephone;
    private String email;
}
