# Items API: Java REST API With Podman, Helm, and Traefik

This project is a complete sample Spring Boot REST API that can be built with Maven, packaged with Podman, deployed to a Podman-backed local Kubernetes cluster with Helm, and exposed through Traefik on NodePort-style host port `30080`.

## Personas

- Sam - Delivery Coordinator / DevOps Engineer: coordinates the delivery, Podman, Helm, Traefik, NodePort exposure, validation, and cleanup.
- Mike - Business Analyst: requirements, user stories, acceptance criteria, and business validation.
- Priya - Solution Architect: API design, architecture, Helm topology, and Traefik routing.
- John - Java Developer: Spring Boot implementation, validation, service logic, and code quality.
- Eva - QA Engineer: unit tests, API tests, negative scenarios, and test evidence.
- Nora - Security Reviewer: input validation, dependency hygiene, container security, and runtime hardening.
- Leo - Technical Writer: README, API docs, setup guide, validation commands, expected outputs, and cleanup.

## AI-DLC Documentation

The AI-assisted development lifecycle is documented as a set of Markdown artifacts:

- [AI-DLC overview](docs/ai-dlc/README.md)
- [Persona charters](docs/personas/README.md)
- [Initial requirements](docs/requirements/initial-requirements.md)
- [Technical design](docs/architecture/technical-design.md)
- [Architecture diagrams](docs/architecture/architecture-diagrams.md)
- [Requirement intake guide](docs/requirements/requirement-intake-guide.md)
- [Sample business requirements](docs/requirements/sample-business-requirements.md)
- [Sample enhancement request](docs/requirements/sample-enhancement-request.md)
- [Traceability matrix](docs/ai-dlc/traceability-matrix.md)
- [Sam delivery plan from sample requirements](docs/ai-dlc/sam-delivery-plan-from-sample-requirements.md)
- [Final validation evidence](docs/evidence/final-validation-evidence.md)

The earlier combined lifecycle summary is also available at [docs/ai-development-lifecycle.md](docs/ai-development-lifecycle.md). New enhancement requests can use [docs/enhancement-request-template.md](docs/enhancement-request-template.md).

## API

| Method | Path | Description |
| --- | --- | --- |
| `GET` | `/health` | Returns service health. |
| `GET` | `/api/items` | Lists sample items. |
| `POST` | `/api/items` | Creates an item. |

Create item request:

```json
{
  "name": "Desk Lamp",
  "description": "Adjustable LED desk lamp",
  "price": 24.99
}
```

## Prerequisites

- Java 21
- Maven
- Podman
- kind
- kubectl
- Helm

For kind with Podman, use:

```bash
export KIND_EXPERIMENTAL_PROVIDER=podman
```

## Build and Test

```bash
mvn test
mvn package
```

Expected result:

```text
BUILD SUCCESS
```

## Build the Podman Image

```bash
podman build -t items-api:local -f Containerfile .
```

## Create a Podman-Backed kind Cluster

Create a cluster that maps host port `30080` to the kind control-plane container. This mapping is required for `http://localhost:30080`.

```bash
kind create cluster --name items-demo --config deploy/kind-config.yaml
kubectl cluster-info --context kind-items-demo
```

If you already have a suitable kind cluster, use it and make sure its node exposes host port `30080`.

## Load the Image Into kind

```bash
podman save localhost/items-api:local -o /private/tmp/items-api-local.tar
kind load image-archive /private/tmp/items-api-local.tar --name items-demo
```

Podman stores the local image as `localhost/items-api:local`; the archive path makes the image load reliable across Podman-backed kind environments.

## Install Traefik With Helm

```bash
helm repo add traefik https://traefik.github.io/charts
helm repo update
helm upgrade --install traefik traefik/traefik \
  --namespace traefik \
  --create-namespace \
  --values deploy/traefik-values.yaml
```

Verify Traefik:

```bash
kubectl get pods,svc -n traefik
```

Expected service shape:

```text
traefik   NodePort   ...   80:30080/TCP
```

Traefik dashboard:

```bash
curl -I -H 'Host: traefik.localhost' http://localhost:30080/dashboard/
```

Open in a browser:

```text
http://traefik.localhost:30080/dashboard/
```

The dashboard is routed with the `traefik.localhost` host rule so the application routes under `/api` continue to resolve to the Items API.

## Deploy the API With Helm

```bash
helm upgrade --install items-api ./charts/items-api \
  --namespace items-api \
  --create-namespace \
  --set image.repository=localhost/items-api \
  --set image.tag=local
```

Verify resources:

```bash
kubectl get pods,svc,ingress -n items-api
```

Expected result:

```text
pod/items-api-...   1/1   Running
service/items-api   ClusterIP
ingress/items-api
```

## Validate Through Traefik

Application URLs:

```text
http://localhost:30080/health
http://localhost:30080/api/items
http://item-apis.localhost:30080/health
http://item-apis.localhost:30080/api/items
```

The Helm chart also accepts the exact host header `item-apis-localhost` for environments where that name is mapped in local DNS or `/etc/hosts`.

Health:

```bash
curl -s http://localhost:30080/health
curl -s http://item-apis.localhost:30080/health
curl -s -H 'Host: item-apis-localhost' http://localhost:30080/health
```

Expected response shape:

```json
{
  "service": "items-api",
  "status": "UP",
  "timestamp": "<dynamic UTC timestamp>"
}
```

List items:

```bash
curl -s http://localhost:30080/api/items
```

Expected response shape:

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

Create item:

```bash
curl -i -X POST http://localhost:30080/api/items \
  -H 'Content-Type: application/json' \
  -d '{"name":"Desk Lamp","description":"Adjustable LED desk lamp","price":24.99}'
```

Expected response:

```text
HTTP/1.1 201 Created
Location: /api/items/{generated-id}
```

Invalid item:

```bash
curl -i -X POST http://localhost:30080/api/items \
  -H 'Content-Type: application/json' \
  -d '{"name":"","description":"Invalid item","price":0}'
```

Expected response:

```text
HTTP/1.1 400 Bad Request
```

Expected response body includes:

```json
{
  "message": "Request validation failed",
  "validationErrors": {
    "name": "name is required",
    "price": "price must be greater than 0"
  }
}
```

## Useful Checks

```bash
helm lint ./charts/items-api
helm template items-api ./charts/items-api
kubectl describe ingress items-api -n items-api
kubectl logs -n items-api deploy/items-api
```

## Cleanup

Remove the API and Traefik releases:

```bash
helm uninstall items-api -n items-api
helm uninstall traefik -n traefik
kubectl delete namespace items-api traefik
```

Delete the local cluster:

```bash
kind delete cluster --name items-demo
```

Remove the local image:

```bash
podman rmi items-api:local
```
