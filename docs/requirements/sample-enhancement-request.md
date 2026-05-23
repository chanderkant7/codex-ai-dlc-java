# Enhancement Request: Add Item Lookup by ID

## Business Goal

Allow API consumers to retrieve a single item by its ID after listing or creating items.

## User Stories

- As an API consumer, I want to call `GET /api/items/{id}`, so that I can retrieve one item without loading the full list.
- As a QA engineer, I want a not-found scenario, so that missing IDs are handled predictably.

## Functional Requirements

- Add `GET /api/items/{id}`.
- Return HTTP 200 with item JSON when the item exists.
- Return HTTP 404 with structured JSON when the item does not exist.
- Add tests for found and not-found scenarios.
- Update README and API documentation.

## Non-Functional Requirements

- Preserve existing endpoints and behavior.
- Keep in-memory storage for this sample.
- Keep the Helm deployment unchanged unless required.

## Acceptance Criteria

- Given an existing item ID, when `GET /api/items/{id}` is called, then the API returns HTTP 200 and the item.
- Given a missing item ID, when `GET /api/items/{id}` is called, then the API returns HTTP 404 and a structured error response.
- Existing tests continue to pass.

## Constraints

- Do not add a database.
- Do not change the existing route prefix.

## Assumptions

- Item IDs are UUID values.

## Out of Scope

- Update item.
- Delete item.
- Search or pagination.
