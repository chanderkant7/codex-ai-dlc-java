# 03 Architecture - Priya

## Application Architecture

```mermaid
flowchart LR
  Client["curl / browser"] --> Traefik["Traefik NodePort :30080"]
  Traefik --> Ingress["Kubernetes Ingress"]
  Ingress --> Service["items-api Service :8080"]
  Service --> Pod["Spring Boot Pod"]
  Pod --> Controller["Controller Layer"]
  Controller --> ItemService["ItemService"]
  ItemService --> Memory["In-memory item list"]
```

## API Contract

| Method | Path | Request | Response |
| --- | --- | --- | --- |
| `GET` | `/health` | none | service status |
| `GET` | `/api/items` | none | item array |
| `POST` | `/api/items` | item JSON | created item |

## Container Architecture

- Runtime image: `eclipse-temurin:21-jre-alpine`
- App jar: `/app/items-api.jar`
- Runtime user: non-root `app`
- Port: `8080`

## Kubernetes and Helm Design

- Deployment manages one API replica.
- ClusterIP Service exposes the pod internally on port `8080`.
- Ingress uses class `traefik`.
- Helm values control image, resources, probes, and security context.

## Traefik Routing

Traefik is installed with Helm and exposed as a NodePort service:

- Kubernetes service port: `80`
- NodePort: `30080`
- kind host mapping: `localhost:30080 -> NodePort 30080`

Routes:

- `/health` -> `items-api:8080`
- `/api` -> `items-api:8080`
