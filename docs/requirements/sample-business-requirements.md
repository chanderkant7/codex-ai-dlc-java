# Business Requirements: Items API Local Delivery

## Business Goal

Create a complete sample Java REST API that demonstrates an AI-assisted development lifecycle from business intake to local deployment validation.

## User Stories

- As a developer, I want a sample Java REST API, so that I can understand the expected project structure.
- As a QA engineer, I want positive and negative tests, so that I can validate behavior quickly.
- As a platform engineer, I want Podman, Helm, and Traefik assets, so that I can deploy the API locally using Kubernetes-style workflows.
- As a technical lead, I want persona-owned AI-DLC artifacts, so that I can inspect how work flows from requirements to validation.

## Functional Requirements

- Provide `GET /health`.
- Provide `GET /api/items`.
- Provide `POST /api/items`.
- Validate item creation input.
- Return structured JSON validation errors.
- Use in-memory item storage.
- Deploy with Helm.
- Route traffic through Traefik.
- Expose Traefik on local NodePort-style host port `30080`.

## Non-Functional Requirements

- The project must be reproducible on a local machine.
- The app must run on Java 21.
- The container must run as non-root.
- Helm templates must be lintable and renderable.
- Documentation must include build, test, deploy, validate, and cleanup commands.

## Acceptance Criteria

- Given the app is deployed, when a user calls `GET /health`, then the response is HTTP 200 with `status: UP`.
- Given the app is deployed, when a user calls `GET /api/items`, then the response is HTTP 200 with a JSON array.
- Given a valid item payload, when a user calls `POST /api/items`, then the response is HTTP 201 with the created item.
- Given an invalid item payload, when a user calls `POST /api/items`, then the response is HTTP 400 with field-level validation errors.
- Given Traefik is deployed, when a user calls `http://localhost:30080/health`, then the request reaches the API.

## Constraints

- Use Podman as the local container runtime.
- Use Helm for Kubernetes deployment.
- Use Traefik for ingress/routing.
- Keep storage in-memory.

## Assumptions

- kind with the Podman provider is available.
- Maven is available.
- Helm and kubectl are available.

## Out of Scope

- Database persistence.
- Authentication.
- Production TLS.
- CI/CD pipeline setup.
