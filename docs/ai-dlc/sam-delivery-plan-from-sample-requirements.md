# Sam Delivery Plan From Sample Business Requirements

## Source of Truth

Sam used [../requirements/sample-business-requirements.md](../requirements/sample-business-requirements.md) as the source of truth for this AI-DLC delivery.

## Sam - Coordinator Summary

Business goal:

Create a complete sample Java REST API that demonstrates an AI-assisted development lifecycle from business intake to local deployment validation.

Delivery scope:

- Spring Boot Java REST API.
- Positive and negative tests.
- Podman container image.
- Helm chart for Kubernetes deployment.
- Traefik ingress with NodePort-style host access on `localhost:30080`.
- Persona-owned AI-DLC documentation and validation evidence.

## Persona Work Assignments

| Persona | Assignment | Output |
| --- | --- | --- |
| Mike - Business Analyst | Convert the sample requirements into user stories and acceptance criteria. | [02-analysis.md](02-analysis.md), [../requirements/initial-requirements.md](../requirements/initial-requirements.md) |
| Priya - Solution Architect | Design API, app structure, Helm topology, Traefik routing, and NodePort flow. | [../architecture/technical-design.md](../architecture/technical-design.md), [../architecture/architecture-diagrams.md](../architecture/architecture-diagrams.md) |
| John - Java Developer | Implement Spring Boot controllers, service, models, validation, and exception handling. | `src/main/java/com/example/itemsapi` |
| Eva - QA Engineer | Validate health, list, create, invalid input, Helm lint, and live route behavior. | [05-testing.md](05-testing.md), [../evidence/final-validation-evidence.md](../evidence/final-validation-evidence.md) |
| Nora - Security Reviewer | Review validation, error handling, container non-root runtime, and Helm security context. | [06-security-review.md](06-security-review.md) |
| Leo - Technical Writer | Document setup, API, AI-DLC, deployment, validation, and cleanup. | [../../README.md](../../README.md), [08-documentation.md](08-documentation.md) |
| Sam - Coordinator / DevOps | Integrate outputs, build image, deploy with Helm, configure Traefik, validate end to end. | [07-deployment.md](07-deployment.md), [09-final-validation.md](09-final-validation.md) |

## Requirement-to-Delivery Mapping

| Requirement From Sample File | Delivery Artifact | Validation |
| --- | --- | --- |
| Provide `GET /health`. | `HealthController` | `healthReturnsUp`, curl `/health` |
| Provide `GET /api/items`. | `ItemController`, `ItemService` | `listItemsReturnsSeedData`, curl `/api/items` |
| Provide `POST /api/items`. | `ItemController`, `CreateItemRequest` | `createItemReturnsCreatedItem`, curl POST |
| Validate item creation input. | Bean Validation annotations | invalid POST test |
| Return structured JSON validation errors. | `ApiExceptionHandler`, `ErrorResponse` | HTTP 400 validation response |
| Use in-memory item storage. | `ItemService` | service test |
| Deploy with Helm. | `charts/items-api` | `helm lint`, `helm upgrade` |
| Route traffic through Traefik. | `deploy/traefik-values.yaml`, Ingress | curl through Traefik |
| Expose Traefik on `30080`. | `deploy/kind-config.yaml`, Traefik NodePort | `localhost:30080/health` |

## Delivery Steps

1. Sam reads the Markdown requirements file and confirms it is the source of truth.
2. Mike confirms user stories, acceptance criteria, assumptions, and out-of-scope items.
3. Priya translates requirements into API and deployment design.
4. John implements the Java API and container-ready app.
5. Eva validates automated tests and runtime API behavior.
6. Nora reviews local security defaults and production hardening gaps.
7. Leo updates README and AI-DLC documentation.
8. Sam builds, deploys, validates, and records delivery evidence.

## Validation Commands

```bash
mvn test
mvn package
helm lint ./charts/items-api
podman build -t items-api:local -f Containerfile .
podman save localhost/items-api:local -o /private/tmp/items-api-local.tar
kind load image-archive /private/tmp/items-api-local.tar --name items-demo
helm upgrade --install traefik traefik/traefik --namespace traefik --create-namespace --values deploy/traefik-values.yaml
helm upgrade --install items-api ./charts/items-api --namespace items-api --create-namespace --set image.repository=localhost/items-api --set image.tag=local
curl -s http://localhost:30080/health
curl -s http://localhost:30080/api/items
```

## Sam's Done Criteria

- Requirements from the sample Markdown file are traceable to code, Helm, docs, and validation.
- Maven tests pass.
- Helm chart lint passes.
- API deploys to local Kubernetes.
- Traefik exposes the API at `localhost:30080`.
- Final evidence is documented.
