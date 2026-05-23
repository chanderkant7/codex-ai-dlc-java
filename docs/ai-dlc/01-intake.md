# 01 Intake - Sam and Mike

## Sam - Coordinator Intake

Input type: Markdown file-based requirement.

Source of truth:

- [../requirements/sample-business-requirements.md](../requirements/sample-business-requirements.md)

Original intent:

- Create a complete sample Java REST API.
- Build and test it locally.
- Package it with Podman.
- Deploy it to a local Podman-backed Kubernetes environment using Helm.
- Expose it through Traefik with NodePort-style routing on `localhost:30080`.
- Use named personas and an AI-assisted development lifecycle.
- Treat the sample business requirements Markdown file as the authoritative intake artifact for this delivery.

Assumptions:

- Spring Boot is acceptable for the Java REST API.
- Maven is acceptable as the Java build tool.
- kind with the Podman provider is acceptable for local Kubernetes.
- In-memory data storage is acceptable for the sample.
- Traefik can be installed from the official Helm chart.

Constraints:

- Keep the implementation small and reproducible.
- Avoid external databases or unnecessary services.
- Use local validation commands that can be rerun by a developer.

## Mike - Business Intake

Business outcome:

Provide a working reference implementation that demonstrates how a Java API can move through a modern AI-DLC from requirements to local Kubernetes deployment.

Primary users:

- Java developers
- Platform engineers
- QA engineers
- Solution architects
- Technical leads evaluating AI-assisted delivery workflows
