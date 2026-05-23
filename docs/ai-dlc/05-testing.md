# 05 Testing - Eva

## Test Strategy

Eva validates both application behavior and negative scenarios.

Test types:

- Controller/API tests using `MockMvc`.
- Service tests using deterministic fixed time.
- Helm chart lint and template rendering.
- Live curl validation through Traefik.

## Automated Test Coverage

| Test | Coverage |
| --- | --- |
| `healthReturnsUp` | `GET /health` returns service status |
| `listItemsReturnsSeedData` | `GET /api/items` returns sample data |
| `createItemReturnsCreatedItem` | valid `POST /api/items` returns 201 |
| `createItemRejectsInvalidInput` | invalid `POST /api/items` returns field errors |
| `createTrimsInputAndStoresItem` | service trims and stores values |

## Commands

```bash
mvn test
helm lint ./charts/items-api
helm template items-api ./charts/items-api
```

## Expected Results

- Maven tests pass.
- Helm chart has zero lint failures.
- Helm template renders Deployment, Service, and Ingress.
