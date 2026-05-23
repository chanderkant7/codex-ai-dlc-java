# Final Validation Evidence

## Environment

- Local Kubernetes: kind with Podman provider.
- Cluster used for final validation: `items-demo`.
- Traefik endpoint: `http://localhost:30080`.

## Command Evidence

```text
mvn test
Result: BUILD SUCCESS, 5 tests passed

mvn package
Result: BUILD SUCCESS

helm lint ./charts/items-api
Result: 1 chart linted, 0 chart(s) failed

podman build -t items-api:local -f Containerfile .
Result: image tagged localhost/items-api:local

helm upgrade --install traefik traefik/traefik ...
Result: deployed

helm upgrade --install items-api ./charts/items-api ...
Result: deployed
```

## Runtime Evidence

```text
kubectl get svc traefik -n traefik
Result: NodePort 80:30080/TCP

curl -s http://localhost:30080/health
Result: HTTP 200 with status UP

curl -s http://localhost:30080/api/items
Result: HTTP 200 with item list

curl -i -X POST http://localhost:30080/api/items ...
Result: HTTP 201 Created

curl -i -X POST http://localhost:30080/api/items with invalid body
Result: HTTP 400 with validationErrors
```

## Sam Execution Pass - 2026-05-20 13:39 IST

Sam used [../personas/sam-coordinator.md](../personas/sam-coordinator.md) to coordinate an implementation and deployment pass using [../requirements/sample-business-requirements.md](../requirements/sample-business-requirements.md) as the source of truth.

Build and deploy evidence:

```text
mvn package
Result: BUILD SUCCESS, 5 tests passed

helm lint ./charts/items-api
Result: 1 chart linted, 0 chart(s) failed

podman build -t items-api:local -f Containerfile .
Result: localhost/items-api:local available

kind load image-archive /private/tmp/items-api-local.tar --name items-demo
Result: image loaded into kind cluster

helm upgrade --install traefik traefik/traefik ...
Result: release traefik upgraded to revision 3

helm upgrade --install items-api ./charts/items-api ...
Result: release items-api upgraded to revision 2

kubectl rollout restart deployment/items-api -n items-api
Result: deployment restarted and successfully rolled out
```

Live route evidence:

```text
kubectl get svc traefik -n traefik
Result: traefik NodePort 80:30080/TCP

kubectl get pods,svc,ingress -n items-api
Result: items-api pod 1/1 Running, ClusterIP service, Traefik ingress

curl -s http://localhost:30080/health
Result: HTTP 200 with status UP

curl -s http://localhost:30080/api/items
Result: HTTP 200 with seeded item list

curl -i -X POST http://localhost:30080/api/items with valid body
Result: HTTP 201 Created

curl -i -X POST http://localhost:30080/api/items with invalid body
Result: HTTP 400 Bad Request with validationErrors.name and validationErrors.price
```

## Traefik Dashboard Evidence - 2026-05-20 15:06 IST

Sam enabled the Traefik dashboard through the Traefik Helm chart using a dedicated host rule:

```text
Host(`traefik.localhost`) && (PathPrefix(`/dashboard`) || PathPrefix(`/api`))
```

Validation evidence:

```text
helm upgrade --install traefik traefik/traefik ...
Result: release traefik upgraded to revision 4

kubectl get ingressroute -n traefik
Result: traefik-dashboard exists

curl -s -o /private/tmp/traefik-dashboard.html -w '%{http_code}' -H 'Host: traefik.localhost' http://localhost:30080/dashboard/
Result: 200

curl -s -H 'Host: traefik.localhost' http://localhost:30080/api/version
Result: Traefik version JSON returned

curl -s http://localhost:30080/health
Result: Items API still returns status UP

curl -s http://localhost:30080/api/items
Result: Items API route still returns item list
```

## Application Host Mapping Evidence - 2026-05-20 15:10 IST

Sam mapped the Items API to a named local application host while keeping the original `localhost:30080` route.

Configured application routes:

```text
http://localhost:30080
http://item-apis.localhost:30080
Host: item-apis-localhost on http://localhost:30080
```

Validation evidence:

```text
helm lint ./charts/items-api
Result: 1 chart linted, 0 chart(s) failed

helm upgrade --install items-api ./charts/items-api ...
Result: release items-api upgraded to revision 3

kubectl get ingress items-api -n items-api -o yaml
Result: ingress includes host rules for item-apis.localhost and item-apis-localhost

curl -s http://item-apis.localhost:30080/health
Result: HTTP 200 with status UP

curl -s http://item-apis.localhost:30080/api/items
Result: HTTP 200 with item list

curl -s -H 'Host: item-apis-localhost' http://localhost:30080/health
Result: HTTP 200 with status UP

curl -s http://localhost:30080/health
Result: original localhost route still returns status UP

curl -s -o /private/tmp/traefik-dashboard.html -w '%{http_code}' -H 'Host: traefik.localhost' http://localhost:30080/dashboard/
Result: dashboard route still returns 200
```
