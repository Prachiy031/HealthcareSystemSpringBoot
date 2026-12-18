# development secrets
path "secret/data/secret/doctor-service/dev" {
  capabilities = ["read"]
}

# shared/default secrets
path "secret/data/secret/doctor-service" {
  capabilities = ["read"]
}

# Common application secrets
path "secret/data/secret/application" {
  capabilities = ["read"]
}

path "secret/data/secret/application/dev" {
  capabilities = ["read"]
}

# Metadata access
path "secret/metadata/secret/doctor-service" {
  capabilities = ["read", "list"]
}

path "secret/metadata/secret/doctor-service/*" {
  capabilities = ["read", "list"]
}

path "secret/metadata/secret/application" {
  capabilities = ["read", "list"]
}