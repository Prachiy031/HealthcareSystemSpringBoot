package com.healthcaresystem.doctorservice.feignclient;


import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

/* Contains endpoints for connecting to keycloak admin client for authentication and role assignment to created user */
@FeignClient(
    name = "keycloak-admin",
    url = "${keycloak.admin.server-url}"
)
public interface KeycloakAdminClient {

    /* Obtain service-account access token not user-acc token */
    @PostMapping(
        value = "/realms/{realm}/protocol/openid-connect/token",
        consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE
    )
    Map<String, Object> getAdminToken(
        @PathVariable("realm") String realm,
        @RequestBody MultiValueMap<String, String> formData
    );

    /* Fetch registered user details */
    @GetMapping("/admin/realms/{realm}/users/{userId}")
    Map<String, Object> getUserDetails(
        @PathVariable("realm") String realm,
        @PathVariable("userId") String userId,
        @RequestHeader("Authorization") String authorization
    );

    /* Fetch existing realm role */
    @GetMapping("/admin/realms/{realm}/roles/{roleName}")
    Map<String, Object> getRealmRole(
        @PathVariable("realm") String realm,
        @PathVariable("roleName") String roleName,
        @RequestHeader("Authorization") String authorization
    );

    /* Assign realm role to registered user */
    @PostMapping(
        value = "/admin/realms/{realm}/users/{userId}/role-mappings/realm",
        consumes = MediaType.APPLICATION_JSON_VALUE
    )
    void assignRealmRole(
        @PathVariable("realm") String realm,
        @PathVariable("userId") String userId,
        @RequestHeader("Authorization") String authorization,
        @RequestBody List<Map<String, Object>> roles
    );
    
   /* Fetch roles already assigned to the user */
    @GetMapping("/admin/realms/{realm}/users/{userId}/role-mappings/realm")
    List<Map<String, Object>> getUserRealmRoles(
            @PathVariable("realm") String realm,
            @PathVariable("userId") String userId,
            @RequestHeader("Authorization") String authorization
    );
}
