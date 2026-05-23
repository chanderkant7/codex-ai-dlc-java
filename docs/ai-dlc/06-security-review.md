# 06 Security Review - Nora

## Review Summary

Nora reviewed the API and runtime defaults for a local development sample.

## Controls Included

- Request validation for item creation.
- Structured errors without stack traces.
- Non-root container user.
- Kubernetes pod security context with non-root UID/GID.
- Container security context drops Linux capabilities.
- Privilege escalation disabled.
- CPU and memory requests/limits included.
- Liveness and readiness probes configured.

## Known Local-Demo Limitations

- No authentication or authorization.
- No TLS configuration.
- In-memory storage only.
- Image tag is local and mutable.

## Production Recommendations

- Add authentication and authorization.
- Pin image digests in controlled deployments.
- Add TLS and secure ingress configuration.
- Add request size limits and rate limiting.
- Add persistence with migrations.
- Add dependency and container image scanning.
