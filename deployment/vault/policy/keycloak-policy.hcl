path "secret/data/keycloak" {
  capabilities = ["read"]
}

path "secret/data/keycloak/**" {
  capabilities = ["read"]
}

path "secret/metadata/keycloak" {
  capabilities = ["read", "list"]
}

path "secret/data/application" {
  capabilities = ["read"]
}

path "secret/data/application/**" {
  capabilities = ["read"]
}