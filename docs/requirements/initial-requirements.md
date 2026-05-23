# Initial Requirements: Items API Local AI-DLC Delivery

## Requirement Source

Prompt-based intake coordinated by Sam.

## Business Goal

Create a complete sample Java REST API and demonstrate how an AI-assisted development lifecycle can move the work from business requirements to local deployment validation.

## Personas

- Sam - Delivery Coordinator / DevOps Engineer
- Mike - Business Analyst
- Priya - Solution Architect
- John - Java Developer
- Eva - QA Engineer
- Nora - Security Reviewer
- Leo - Technical Writer

## Functional Requirements

| ID | Requirement | Owner |
| --- | --- | --- |
| FR-001 | Provide `GET /health` endpoint. | John |
| FR-002 | Provide `GET /api/items` endpoint. | John |
| FR-003 | Provide `POST /api/items` endpoint. | John |
| FR-004 | Validate item creation requests. | John, Nora |
| FR-005 | Return structured JSON validation errors. | John |
| FR-006 | Use in-memory item storage. | John |
| FR-007 | Provide unit/API tests for positive and negative scenarios. | Eva |
| FR-008 | Package the API as a Podman image. | Sam |
| FR-009 | Deploy the API locally with Helm. | Sam |
| FR-010 | Route traffic through Traefik. | Sam, Priya |
| FR-011 | Expose Traefik on NodePort-style host port `30080`. | Sam |
| FR-012 | Document the full lifecycle and validation process. | Leo |

## Non-Functional Requirements

| ID | Requirement | Owner |
| --- | --- | --- |
| NFR-001 | Use Java 21 and Spring Boot. | John |
| NFR-002 | Keep the project reproducible on a local workstation. | Sam |
| NFR-003 | Use simple, readable Java conventions. | John |
| NFR-004 | Run the container as non-root. | Nora |
| NFR-005 | Include Kubernetes readiness and liveness probes. | Sam, Nora |
| NFR-006 | Include resource requests and limits in Helm. | Sam, Nora |
| NFR-007 | Keep the sample small and dependency-light. | Priya |

## Acceptance Criteria

- `GET /health` returns HTTP 200 and `status: UP`.
- `GET /api/items` returns HTTP 200 and a JSON array.
- Valid `POST /api/items` returns HTTP 201 and the created item.
- Invalid `POST /api/items` returns HTTP 400 with `validationErrors`.
- `mvn test` passes.
- `helm lint ./charts/items-api` passes.
- The API is reachable at `http://localhost:30080/health`.
- Documentation includes requirements, design, diagrams, deployment, validation, and cleanup.

## Constraints

- Use Podman as the local container runtime.
- Use Helm for Kubernetes deployment.
- Use Traefik for ingress.
- Use kind with the Podman provider for local Kubernetes.
- Use in-memory storage only.

## Out of Scope

- Database persistence.
- Authentication and authorization.
- Production TLS.
- CI/CD pipeline setup.
- Cloud deployment.
