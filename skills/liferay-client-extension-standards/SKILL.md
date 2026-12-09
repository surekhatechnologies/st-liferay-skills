---
name: liferay-client-extension-standards
description: Standards for Liferay client extensions on DXP 7.4+ - choosing the extension type, client-extension.yaml, naming and ERCs, custom elements, global JS/CSS, theme CSS, fragments, batch data, and OAuth 2 for microservices. Use whenever creating or changing a client extension, or when asked how to extend Liferay without an OSGi module.
---

# Liferay Client Extension Standards

New frontend and integration work on DXP 7.4+ is a client extension, not a new OSGi module, theme module or portlet, unless the project says otherwise. For Object Action microservices, use the `enterprise-object-action-cx` skill.

## 1. Pick the right type

| Need | Type |
|---|---|
| New UI widget | `customElement` |
| Embed an external page | `iframe` |
| Site-wide JavaScript or CSS | `globalJS`, `globalCSS` |
| Theme styling, favicon, icons | `themeCSS`, `themeFavicon`, `themeSpritemap` |
| Ship fragments | `fragment` (ZIP of fragment collections) |
| Seed Objects, picklists, data | `batch` |
| Instance or site settings | `configuration` |
| Call Liferay from a service | `oAuthApplicationUserAgent` or `oAuthApplicationHeadlessServer` |
| React to an Object event | `objectAction` |

Pick the smallest type that works. Do not combine unrelated types in one module.

## 2. Layout and naming
- Place each extension under `client-extensions/<name>/`.
- Use lowercase kebab-case for folders and for every external reference code (ERC).
- One `client-extension.yaml` per module. Each key at the top is the extension id.
- Keep names meaningful: `order-status-badge`, not `cx1`.

## 3. client-extension.yaml
- Always set `name` and `type`. Add `description` only if it helps a reader.
- For custom elements set `htmlElementName` (kebab-case, with a hyphen), `urls` pointing to the built JS, and `instanceable` as needed.
- Use ERCs for anything another extension or script references.
- Never hardcode portal hostnames, client secrets or tokens.
- Do not set `.serviceAddress` to a production host. Local values stay in `.dev` style overrides or environment configuration.

## 4. Custom elements (React, Vue, plain JS)
- Register one custom element per extension and keep it self-contained.
- Read data through Liferay headless APIs with `Liferay.Util.fetch` or the platform session, not hardcoded tokens.
- Take text from `Liferay.Language.get` or element attributes, not literals.
- Scope CSS to the element. No global selectors.
- Hash built file names so CDN caches do not serve stale code.

## 5. Microservice extensions (Spring Boot)
- Authenticate every endpoint with OAuth 2 JWT validation using Spring Security Resource Server. Do not disable it for local runs.
- Read configuration from environment variables or `application.properties` placeholders, never literal secrets.
- Return structured JSON and proper HTTP status codes. Log with a configured logger, not `System.out`.

## 6. Fragments and theme CSS
- Fragment configuration lives in `configuration.json`. Editable fields use `data-lfr-editable-*`.
- Scope fragment JS to `fragmentElement` and CSS under the fragment root class.
- Theme CSS uses Clay and design tokens. Do not override Liferay core class names with `!important`.

## 7. Prohibited
- New OSGi bundles, ServiceBuilder modules or `ModelListener` classes where a client extension can do the job.
- Secrets, tokens or environment URLs in YAML, source or build files.
- Copying code or names from another project.

## 8. Before you say "done"
- Check the YAML keys against the template or Liferay docs for the type.
- Build with `./gradlew :client-extensions:<name>:assemble` and say what you ran. Do not deploy unless asked.
