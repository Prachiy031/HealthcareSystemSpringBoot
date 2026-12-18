path "secret/data/patient-service" {
  capabilities = ["read"]
}

path "secret/data/patient-service/**" {
  capabilities = ["read"]
}

path "secret/metadata/patient-service" {
  capabilities = ["read", "list"]
}

path "secret/data/application" {
  capabilities = ["read"]
}

path "secret/data/application/**" {
  capabilities = ["read"]
}


