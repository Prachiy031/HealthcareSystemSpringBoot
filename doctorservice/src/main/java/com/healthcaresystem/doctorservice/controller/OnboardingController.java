package com.healthcaresystem.doctorservice.controller;

package com.healthcaresystem.doctorservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthcaresystem.doctorservice.service.OnboardingService;

@RestController
@RequestMapping("/api/v1/onboarding")
public class OnboardingController {

    private final OnboardingService onboardingService;

    public OnboardingController(OnboardingService onboardingService) {
        this.onboardingService = onboardingService;
    }

    @PostMapping("/complete")
    public ResponseEntity<String> completeOnboarding(
            @AuthenticationPrincipal Jwt jwt) {

        String keycloakUserId = jwt.getSubject();

        onboardingService.completeDoctorOnboarding(keycloakUserId);

        return ResponseEntity.ok(
                "Doctor onboarding completed. Please obtain a fresh access token.");
    }
}