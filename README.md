# liferay-skills-demo

A demo plugin for Claude Code with a small set of Liferay skills: coding standards for Java, MVC portlets and client extensions, a scored code review, and one worked example that scaffolds an Object Action microservice.

It accompanies the blog *Writing Custom Liferay Skills for AI Coding Agents*.

## Skills

| Skill | Use it for |
|---|---|
| `liferay-java-standards` | Java in OSGi modules and Service Builder: style, logging, exceptions, permissions, configuration, i18n |
| `liferay-mvc-portlet-standards` | MVC portlets, MVC commands, JSPs, forms, language keys |
| `liferay-client-extension-standards` | Choosing and writing client extensions on DXP 7.4+ |
| `liferay-code-review` | Scoring Liferay code out of 10 against the standards and a requirement |
| `enterprise-object-action-cx` | The blog's worked example: Object Action Spring Boot client extension |

Each skill covers one job. Claude loads a skill only when your prompt matches its `description`.

## Install

```
/plugin marketplace add surekhatechnologies/st-liferay-skills
/plugin install liferay-skills-demo@liferay-skills-demo
```

## Try it

In a Liferay Workspace, run `claude` and ask without naming a skill:

- *Create a new Liferay Object Action microservice client extension named order-approval that validates incoming order payloads and logs the order external reference code.* The module should land in `client-extensions/order-approval-etc-spring-boot/`, use the `ent-ua-` and `ent-oa-` ERC prefixes, and validate the JWT.
- *Add an MVC action command that saves an order.* It should follow the thin-command pattern in `liferay-mvc-portlet-standards`.
- *Review my changes against this requirement: ...* It should return a score out of 10 with HIGH, MEDIUM and LOW findings.

## Layout

```
.claude-plugin/                       plugin and marketplace manifests
skills/
  liferay-java-standards/             SKILL.md + references/examples.md
  liferay-mvc-portlet-standards/      SKILL.md + references/MVCActionCommand.template.java
  liferay-client-extension-standards/ SKILL.md
  liferay-code-review/                SKILL.md
  enterprise-object-action-cx/        SKILL.md + references/client-extension.template.yaml
```

## Make it yours

The style rules (camelCase, no ternaries, braces everywhere, the `ent-` prefixes) are team choices. Change them in the `SKILL.md` files to match your own conventions.
