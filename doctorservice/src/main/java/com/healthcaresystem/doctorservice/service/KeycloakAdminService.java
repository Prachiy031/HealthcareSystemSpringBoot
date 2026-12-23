package com.healthcaresystem.doctorservice.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import com.healthcaresystem.doctorservice.config.KeycloakAdminConfig;
import com.healthcaresystem.doctorservice.feignclient.KeycloakAdminClient;

/* Prepares client id, grant type, client_secret and generate service-account access token 
 * assign realm role
 * 
 * */
@Service
public class KeycloakAdminService {

    private final KeycloakAdminClient keycloakAdminClient;
    private final KeycloakAdminConfig keycloakAdminConfig;

    public KeycloakAdminService(
            KeycloakAdminClient keycloakAdminClient,
            KeycloakAdminConfig keycloakAdminConfig) {

        this.keycloakAdminClient = keycloakAdminClient;
        this.keycloakAdminConfig = keycloakAdminConfig;
    }

    // Generate service-account access token
    public String getAdminAccessToken() {

        // Prepare form data
        MultiValueMap<String, String> formData =
                new LinkedMultiValueMap<>();

        formData.add("grant_type", "client_credentials");
        formData.add("client_id", keycloakAdminConfig.getClientId());
        formData.add("client_secret", keycloakAdminConfig.getClientSecret());

        // Request access token from Keycloak
        Map<String, Object> tokenResponse =
                keycloakAdminClient.getAdminToken(
                        keycloakAdminConfig.getRealm(),
                        formData
                );

        // Extract access token
        Object accessToken = tokenResponse.get("access_token");

        if (accessToken == null) {
            throw new IllegalStateException(
                    "Unable to obtain Keycloak admin access token");
        }

        return accessToken.toString();
    }
    
    public String getUserType(String userId) {

        String authorization = "Bearer " + getAdminAccessToken();

        Map<String, Object> userDetails =
                keycloakAdminClient.getUserDetails(
                        keycloakAdminConfig.getRealm(),
                        userId,
                        authorization
                );

        Map<String, Object> attributes =
                (Map<String, Object>) userDetails.get("attributes");

        if (attributes == null || attributes.get("userType") == null) {
            throw new IllegalStateException(
                    "userType attribute not found in Keycloak");
        }

        Object userTypeValue = attributes.get("userType");

        // Keycloak user attributes are commonly returned as lists
        String userType;

        if (userTypeValue instanceof List<?>) {
            List<?> values = (List<?>) userTypeValue;

            if (values.isEmpty()) {
                throw new IllegalStateException("userType is empty");
            }

            userType = values.get(0).toString();
        } else {
            userType = userTypeValue.toString();
        }

        return userType.toUpperCase();
    }
    
    public void assignRealmRole(String userId, String roleName) {

        String authorization = "Bearer " + getAdminAccessToken();

        // Retrieve the existing realm role
        Map<String, Object> roleDetails =
                keycloakAdminClient.getRealmRole(
                        keycloakAdminConfig.getRealm(),
                        roleName,
                        authorization
                );

        String roleId = roleDetails.get("id").toString();

        // Retrieve roles already assigned to this user
        List<Map<String, Object>> existingRoles =
                keycloakAdminClient.getUserRealmRoles(
                        keycloakAdminConfig.getRealm(),
                        userId,
                        authorization
                );

        // Check whether the role is already assigned
        boolean alreadyAssigned = existingRoles.stream()
                .anyMatch(role ->
                        roleName.equals(role.get("name")));

        if (alreadyAssigned) {
            return;
        }

        // Prepare role mapping
        Map<String, Object> roleMapping = new HashMap<>();
        roleMapping.put("id", roleId);
        roleMapping.put("name", roleName);

        List<Map<String, Object>> rolesToAssign =
                new ArrayList<>();

        rolesToAssign.add(roleMapping);

        // Assign the realm role
        keycloakAdminClient.assignRealmRole(
                keycloakAdminConfig.getRealm(),
                userId,
                authorization,
                rolesToAssign
        );
    }
    
    public void assignRoleBasedOnUserType(String userId) {

        String userType = getUserType(userId);

        if (!"DOCTOR".equals(userType)) {
            throw new IllegalArgumentException(
                    "Only DOCTOR registration is supported by Doctor Service");
        }

        assignRealmRole(userId, "DOCTOR");
    }
}
