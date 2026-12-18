path "secret/data/notification-service" {
  capabilities = ["read"]
}

path "secret/data/notification-service/**" {
  capabilities = ["read"]
}

path "secret/metadata/notification-service" {
  capabilities = ["read", "list"]
}

path "secret/data/application" {
  capabilities = ["read"]
}

path "secret/data/application/**" {
  capabilities = ["read"]
}
