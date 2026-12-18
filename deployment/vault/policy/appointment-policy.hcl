path "secret/data/appointment-service" {
  capabilities = ["read"]
}

path "secret/data/appointment-service/**" {
  capabilities = ["read"]
}

path "secret/metadata/appointment-service" {
  capabilities = ["read", "list"]
}

path "secret/data/application" {
  capabilities = ["read"]
}

path "secret/data/application/**" {
  capabilities = ["read"]
}

