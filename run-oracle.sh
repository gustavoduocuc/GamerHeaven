#!/usr/bin/env bash
set -euo pipefail

if [ ! -f .env ]; then
  echo ".env not found. Copy .env.example -> .env and fill values before running."
  exit 1
fi

# Export variables from .env (supports quoted values)
set -a
# shellcheck source=/dev/null
. ./.env
set +a

JVM_ARGS=""

if [ -n "${TRUSTSTORE-}" ] && [ -f "${TRUSTSTORE}" ]; then
  JVM_ARGS="$JVM_ARGS -Djavax.net.ssl.trustStore=${TRUSTSTORE} -Djavax.net.ssl.trustStorePassword=${TRUSTSTORE_PASSWORD:-changeit}"
fi

if [ -n "${DB_DRIVER-}" ]; then
  JVM_ARGS="$JVM_ARGS -Dspring.datasource.driver-class-name=${DB_DRIVER}"
fi

JVM_ARGS="$JVM_ARGS -Dspring.datasource.url='${DB_URL}' -Dspring.datasource.username='${DB_USER}' -Dspring.datasource.password='${DB_PASSWORD}'"

echo "Starting app with JVM args: ${JVM_ARGS}"
exec ./mvnw spring-boot:run -Dspring-boot.run.jvmArguments="${JVM_ARGS}"

