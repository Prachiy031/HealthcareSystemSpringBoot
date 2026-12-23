package com.healthcaresystem.doctorservice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;


/* 
 * It holds the configuration needed by Doctor Service to communicate with Keycloak
 */
@ConfigurationProperties(prefix = "keycloak.admin")
public class KeycloakAdminConfig {

    private String serverUrl;
    private String realm;
    private String clientId;
    private String clientSecret;

    public String getServerUrl() {
        return serverUrl;
    }

    public void setServerUrl(String serverUrl) {
        this.serverUrl = serverUrl;
    }

    public String getRealm() {
        return realm;
    }

    public void setRealm(String realm) {
        this.realm = realm;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public void setClientSecret(String clientSecret) {
        this.clientSecret = clientSecret;
    }
}
