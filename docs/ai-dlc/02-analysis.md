# 02 Analysis - Mike

## Business Goal

Deliver a runnable sample that proves a Spring Boot API can be implemented, tested, containerized, deployed with Helm, routed through Traefik, and validated locally.

## User Stories

- As a developer, I want `GET /health`, so that I can verify the service is running.
- As an API consumer, I want `GET /api/items`, so that I can retrieve sample item data.
- As an API consumer, I want `POST /api/items`, so that I can create a sample item.
- As a QA engineer, I want validation errors for bad requests, so that negative scenarios are testable.
- As a platform engineer, I want a Helm chart, so that the API can be deployed consistently.
- As a platform engineer, I want Traefik exposed through NodePort `30080`, so that I can validate ingress routing locally.

## Acceptance Criteria

- `GET /health` returns HTTP 200 and `status: UP`.
- `GET /api/items` returns HTTP 200 and an array of items.
- `POST /api/items` with valid input returns HTTP 201 and a created item.
- `POST /api/items` with an empty name or non-positive price returns HTTP 400 with field-level errors.
- The API image builds with Podman.
- The API deploys with Helm.
- Traefik routes `/health` and `/api/items` from `localhost:30080`.

## Out of Scope

- Persistent database storage.
- Authentication and authorization.
- Production TLS certificates.
- CI/CD pipeline automation.
