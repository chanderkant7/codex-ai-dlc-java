# Architecture Diagrams

## System Context

```mermaid
flowchart LR
  User["Developer / Tester"] --> Curl["curl or browser"]
  Curl --> Localhost["localhost:30080\nitem-apis.localhost:30080"]
  Localhost --> Traefik["Traefik Ingress Controller"]
  Traefik --> API["Items API"]
```

## Local Deployment Topology

```mermaid
flowchart TD
  subgraph Host["Local machine"]
    Podman["Podman"]
    Browser["curl / browser"]
    Browser --> Port["localhost:30080\nitem-apis.localhost:30080"]
  end

  subgraph Kind["kind cluster: items-demo"]
    TraefikSvc["Traefik Service\nNodePort 30080"]
    TraefikPod["Traefik Pod"]
    Dashboard["Traefik Dashboard\ntraefik.localhost"]
    Ingress["Ingress\n/health and /api"]
    ApiSvc["items-api Service\nClusterIP :8080"]
    ApiPod["items-api Pod\nSpring Boot :8080"]
  end

  Podman --> Kind
  Port --> TraefikSvc
  TraefikSvc --> TraefikPod
  TraefikPod --> Dashboard
  TraefikPod --> Ingress
  Ingress --> ApiSvc
  ApiSvc --> ApiPod
```

## Request Flow

```mermaid
sequenceDiagram
  participant Client as Client
  participant NodePort as localhost:30080
  participant Traefik as Traefik
  participant Ingress as Kubernetes Ingress
  participant Service as items-api Service
  participant API as Spring Boot API

  Client->>NodePort: GET /api/items
  NodePort->>Traefik: HTTP request
  Traefik->>Ingress: Match /api route
  Ingress->>Service: Forward to service port 8080
  Service->>API: Forward to pod targetPort 8080
  API-->>Service: JSON response
  Service-->>Ingress: JSON response
  Ingress-->>Traefik: JSON response
  Traefik-->>Client: HTTP 200
```

## AI-DLC Coordination Flow

```mermaid
flowchart TD
  Sam["Sam\nCoordinator"] --> Mike["Mike\nBusiness Analyst"]
  Sam --> Priya["Priya\nSolution Architect"]
  Sam --> John["John\nJava Developer"]
  Sam --> Eva["Eva\nQA Engineer"]
  Sam --> Nora["Nora\nSecurity Reviewer"]
  Sam --> Leo["Leo\nTechnical Writer"]

  Mike --> Req["Requirements and acceptance criteria"]
  Priya --> Design["Technical design and topology"]
  John --> Code["Java API and Containerfile"]
  Eva --> Tests["Tests and validation evidence"]
  Nora --> Security["Security review"]
  Leo --> Docs["README and AI-DLC docs"]

  Req --> Sam
  Design --> Sam
  Code --> Sam
  Tests --> Sam
  Security --> Sam
  Docs --> Sam

  Sam --> Final["Final deployed and validated API"]
```

## Component Diagram

```mermaid
flowchart LR
  HealthController["HealthController"] --> HealthResponse["Health JSON"]
  ItemController["ItemController"] --> ItemService["ItemService"]
  ItemController --> Validator["Bean Validation"]
  Validator --> ApiExceptionHandler["ApiExceptionHandler"]
  ApiExceptionHandler --> ErrorResponse["ErrorResponse JSON"]
  ItemService --> Items["In-memory List<Item>"]
```
