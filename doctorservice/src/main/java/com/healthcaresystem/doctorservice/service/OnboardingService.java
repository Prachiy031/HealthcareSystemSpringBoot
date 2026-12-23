package com.healthcaresystem.doctorservice.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.healthcaresystem.doctorservice.model.Doctor;
import com.healthcaresystem.doctorservice.repository.DoctorServiceRepository;

@Service
public class OnboardingService {

    private final DoctorServiceRepository doctorRepository;
    private final KeycloakAdminService keycloakAdminService;

    public OnboardingService(
            DoctorServiceRepository doctorRepository,
            KeycloakAdminService keycloakAdminService) {

        this.doctorRepository = doctorRepository;
        this.keycloakAdminService = keycloakAdminService;
    }

    public void completeDoctorOnboarding(String keycloakUserId) {

        // Verify that the user has already created a Doctor profile
        Optional<Doctor> doctor =
                doctorRepository.findByKeycloakUserId(keycloakUserId);

        if (doctor.isEmpty()) {
            throw new IllegalArgumentException(
                    "Doctor profile not found. Please create your profile first.");
        }

        // Assign the actual DOCTOR realm role in Keycloak
        keycloakAdminService.assignRoleBasedOnUserType(keycloakUserId);
    }
}