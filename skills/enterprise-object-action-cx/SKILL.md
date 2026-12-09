---
name: enterprise-object-action-cx
description: Scaffolds a Spring Boot microservice client extension for Liferay Object Actions using our team's naming, YAML, and JWT security conventions. Use whenever asked to create an Object Action webhook, microservice client extension, or external Object event handler.
---

# Enterprise Object Action Client Extension Standard

Follow these steps strictly when generating a Liferay Object Action microservice client extension.

## 1. Module Placement and Naming
- Place the module under `client-extensions/<name>-etc-spring-boot/`.
- Use lowercase kebab-case for all directory names and external reference codes (ERCs).
- Prefix every `oAuthApplicationUserAgent` ERC with `ent-ua-` and every `objectAction` ERC with `ent-oa-`.

## 2. Configuration File Rules
- Copy the structure from `references/client-extension.template.yaml` into `client-extension.yaml`.
- Set `type: objectAction` for the action block and `type: oAuthApplicationUserAgent` for security.
- Never hardcode portal hostnames, ports, or client secrets inside `client-extension.yaml` or `application.properties`.

## 3. Spring Boot Controller Standards
- Expose the webhook endpoint under `/o/c/actions/<action-name>` accepting `POST` requests with JSON payloads.
- Validate the incoming Liferay OAuth 2 JWT token using Spring Security Resource Server before processing any payload fields.
- Return HTTP 200 with a structured JSON body containing `status` and `processedERC` fields.

## 4. Prohibited Patterns
- Do not generate OSGi bundles, ServiceBuilder modules, or legacy ModelListener classes for Object events.
- Do not bypass JWT validation in local dev profiles.
