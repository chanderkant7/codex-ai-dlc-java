# Traceability Matrix

| Requirement | Persona Owner | Implementation Artifact | Validation Artifact |
| --- | --- | --- | --- |
| Health endpoint | John | `HealthController` | `healthReturnsUp`, curl `/health` |
| List items endpoint | John | `ItemController`, `ItemService` | `listItemsReturnsSeedData`, curl `/api/items` |
| Create item endpoint | John | `ItemController`, `CreateItemRequest` | `createItemReturnsCreatedItem`, curl POST |
| Validation errors | John, Nora | `CreateItemRequest`, `ApiExceptionHandler` | `createItemRejectsInvalidInput`, invalid curl POST |
| Podman image | Sam | `Containerfile` | `podman build` |
| Helm deployment | Sam, Priya | `charts/items-api` | `helm lint`, `helm template`, `helm upgrade` |
| Traefik NodePort | Sam, Priya | `deploy/traefik-values.yaml`, `deploy/kind-config.yaml` | `kubectl get svc traefik`, curl `localhost:30080` |
| Security defaults | Nora | Helm `securityContext`, `podSecurityContext`, `Containerfile` | security review notes |
| Documentation | Leo | `README.md`, `docs/` | final review and runnable commands |
