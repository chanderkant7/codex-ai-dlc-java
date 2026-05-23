# 07 Deployment - Sam

## Deployment Topology

```mermaid
flowchart TD
  Podman["Podman image: localhost/items-api:local"] --> Archive["Image archive"]
  Archive --> Kind["kind cluster: items-demo"]
  HelmApi["Helm release: items-api"] --> Kind
  HelmTraefik["Helm release: traefik"] --> Kind
  Kind --> NodePort["NodePort 30080"]
  NodePort --> Localhost["http://localhost:30080"]
```

## Commands

Build and package:

```bash
mvn package
podman build -t items-api:local -f Containerfile .
```

Create cluster:

```bash
export KIND_EXPERIMENTAL_PROVIDER=podman
kind create cluster --name items-demo --config deploy/kind-config.yaml
```

Load image:

```bash
podman save localhost/items-api:local -o /private/tmp/items-api-local.tar
kind load image-archive /private/tmp/items-api-local.tar --name items-demo
```

Install Traefik:

```bash
helm upgrade --install traefik traefik/traefik \
  --namespace traefik \
  --create-namespace \
  --values deploy/traefik-values.yaml
```

Validate Traefik dashboard:

```bash
curl -I -H 'Host: traefik.localhost' http://localhost:30080/dashboard/
```

Browser URL:

```text
http://traefik.localhost:30080/dashboard/
```

Validate application host mapping:

```bash
curl -s http://item-apis.localhost:30080/health
curl -s http://item-apis.localhost:30080/api/items
curl -s -H 'Host: item-apis-localhost' http://localhost:30080/health
```

Deploy API:

```bash
helm upgrade --install items-api ./charts/items-api \
  --namespace items-api \
  --create-namespace \
  --set image.repository=localhost/items-api \
  --set image.tag=local
```

## Cleanup

```bash
helm uninstall items-api -n items-api
helm uninstall traefik -n traefik
kind delete cluster --name items-demo
```
