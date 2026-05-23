# AI-DLC Overview

AI-DLC means AI-assisted development lifecycle for this project. Sam coordinates the lifecycle and keeps the work traceable from business requirement intake through design, implementation, testing, deployment, validation, security review, and documentation.

## Lifecycle Phases

| Phase | Owner | Primary Output |
| --- | --- | --- |
| 01 Intake | Sam, Mike | Requirement summary and source-of-truth decision |
| 02 Analysis | Mike | User stories and acceptance criteria |
| 03 Architecture | Priya | API contract and deployment topology |
| 04 Implementation | John | Java source code and container assets |
| 05 Testing | Eva | Unit/API tests and test evidence |
| 06 Security Review | Nora | Validation and runtime hardening notes |
| 07 Deployment | Sam | Podman, kind, Helm, and Traefik deployment |
| 08 Documentation | Leo | README, runbook, and expected outputs |
| 09 Final Validation | Sam | End-to-end validation summary |

## Source of Truth

Sam can start from either:

- a direct natural-language prompt
- a Markdown requirement file in `docs/requirements/`

When both are provided, Sam treats the Markdown file as the source of truth unless the prompt explicitly overrides it.

## Included AI-DLC Artifacts

- [01-intake.md](01-intake.md)
- [02-analysis.md](02-analysis.md)
- [03-architecture.md](03-architecture.md)
- [04-implementation.md](04-implementation.md)
- [05-testing.md](05-testing.md)
- [06-security-review.md](06-security-review.md)
- [07-deployment.md](07-deployment.md)
- [08-documentation.md](08-documentation.md)
- [09-final-validation.md](09-final-validation.md)
- [traceability-matrix.md](traceability-matrix.md)
- [sam-delivery-plan-from-sample-requirements.md](sam-delivery-plan-from-sample-requirements.md)
- [../requirements/initial-requirements.md](../requirements/initial-requirements.md)
- [../architecture/technical-design.md](../architecture/technical-design.md)
- [../architecture/architecture-diagrams.md](../architecture/architecture-diagrams.md)
