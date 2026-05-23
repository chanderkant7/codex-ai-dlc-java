# Technical Design: Items API

## Overview

The Items API is a small Spring Boot REST service deployed to local Kubernetes using Helm. Traffic enters through Traefik, exposed by a NodePort-style host port on `localhost:30080`.

## Design Goals

- Keep the API simple enough to understand quickly.
- Demonstrate a realistic layered Java service structure.
- Demonstrate repeatable local container and Helm deployment.
- Keep all lifecycle artifacts visible as Markdown.

## Application Components

| Component | Responsibility |
| --- | --- |
| `HealthController` | Provides `GET /health`. |
| `ItemController` | Provides item list and create endpoints. |
| `ItemService` | Owns in-memory item storage and creation logic. |
| `CreateItemRequest` | Defines validated create-item input. |
| `Item` | Defines item response shape. |
| `ErrorResponse` | Defines structured error response shape. |
| `ApiExceptionHandler` | Converts validation and malformed JSON errors into API responses. |

## API Design

### `GET /health`

Response:

```json
{
  "status": "UP",
  "service": "items-api",
  "timestamp": "<dynamic UTC timestamp>"
}
```

### `GET /api/items`

Response:

```json
[
  {
    "id": "11111111-1111-1111-1111-111111111111",
    "name": "Notebook",
    "description": "Hardcover planning notebook",
    "price": 8.99,
    "createdAt": "<dynamic UTC timestamp>"
  }
]
```

### `POST /api/items`

Request:

```json
{
  "name": "Desk Lamp",
  "description": "Adjustable LED desk lamp",
  "price": 24.99
}
```

Validation:

- `name` is required and must be at most 80 characters.
- `description` is optional and must be at most 240 characters.
- `price` must be greater than 0.

## Deployment Design

| Layer | Technology | Purpose |
| --- | --- | --- |
| Build | Maven | Compile, test, and package Spring Boot app. |
| Image | Podman | Build local container image. |
| Local Kubernetes | kind with Podman provider | Run Kubernetes locally. |
| Deployment | Helm | Install/upgrade API and Traefik. |
| Ingress | Traefik | Route `/health` and `/api` traffic. |
| Exposure | NodePort `30080` | Local browser/curl access. |

## Application Host Mapping

The Items API supports these local routes:

- `http://localhost:30080`
- `http://item-apis.localhost:30080`
- `Host: item-apis-localhost` on `http://localhost:30080`

`item-apis.localhost` is browser-friendly because `*.localhost` resolves to the local machine in modern environments. The exact `item-apis-localhost` host rule is also present for environments where that single-label hostname is mapped in local DNS or `/etc/hosts`.

## Traefik Dashboard

The local Traefik dashboard is enabled through the Helm chart's dashboard `IngressRoute`.

Dashboard route:

- `http://traefik.localhost:30080/dashboard/`

The dashboard route uses `Host(`traefik.localhost`)` so Traefik's internal `/api` dashboard endpoint does not conflict with the Items API `/api/items` route on `localhost`.

## Helm Chart Design

The API Helm chart renders:

- Deployment
- ClusterIP Service
- Ingress
- Pod and container security context
- Resource requests and limits
- Liveness and readiness probes

## Security Design

- Container runs as non-root.
- Kubernetes deployment runs as non-root UID/GID.
- Privilege escalation is disabled.
- Linux capabilities are dropped.
- API validation prevents invalid item creation.
- Error responses do not expose stack traces.

## Tradeoffs

- In-memory storage keeps the sample focused, but data is not durable.
- No authentication keeps local validation simple, but production APIs need auth.
- NodePort is appropriate for local demo, while production would typically use a load balancer or ingress controller with TLS.
