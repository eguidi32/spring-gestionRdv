package ism.l3.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ism.l3.spring.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
