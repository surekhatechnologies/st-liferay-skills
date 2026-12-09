---
name: liferay-mvc-portlet-standards
description: Standards for Liferay MVC portlets - MVCPortlet classes, MVC action/render/resource commands, JSP views, taglibs, display contexts, SessionErrors and language keys. Use whenever creating or changing a Liferay portlet, an MVC command, or a JSP in a Liferay module.
---

# Liferay MVC Portlet Standards

Use together with `liferay-java-standards`.

## 1. Module layout
- One portlet per web module: `<name>-web`.
- Packages: `portlet/` (portlet class, keys), `portlet/action/` (MVC commands), `display/context/` (display contexts), `constants/`.
- Resources: `src/main/resources/META-INF/resources/` for JSPs, `content/Language.properties` for text.

## 2. Portlet class
- Extend `MVCPortlet`. Declare `javax.portlet.name`, `javax.portlet.display-name`, `javax.portlet.init-param.template-path=/` and `javax.portlet.init-param.view-template=/view.jsp`.
- Keep the portlet id in a `*PortletKeys` constants class.

## 3. MVC commands
- Name them `<Verb><Thing>MVCActionCommand`, `...MVCRenderCommand`, `...MVCResourceCommand`.
- The `mvc.command.name` is a path such as `/order/save`. The JSP URL uses the same value.
- Keep commands thin: read params, validate, call the service, set `SessionMessages` or `SessionErrors`, redirect. Put everything else in a service or helper.
- Read parameters with `ParamUtil`. Never read raw request attributes for user input.
- Use `SessionErrors.add(...)` with a language key, then `hideDefaultErrorMessage(...)` when you show your own message.
- Redirect after a successful action (post-redirect-get).

## 4. JSP rules
- Start with `<%@ include file="/init.jsp" %>`. Declare taglibs and imports once there.
- Prefer `clay`, `aui`, `liferay-ui` and `liferay-portlet` taglibs over raw HTML.
- No service calls or business logic in scriptlets. Build a `*DisplayContext` in the render command and read it in the JSP.
- Escape every output: `<%= HtmlUtil.escape(value) %>`, `<c:out>`, or `${...}` with escaping.
- Build URLs with `<portlet:actionURL>`, `<portlet:renderURL>`, `<portlet:resourceURL>`. Never concatenate URLs.
- Keep a JSP under about 200 lines. Split with `.jspf` fragments.
- No inline `<style>` or `<script>` blocks of any size. Use `<aui:script>` for page scripts and a CSS file for styles.

## 5. Forms
- Use `<aui:form>` and `<aui:input>` with `name` values that match `ParamUtil` keys.
- Include the redirect and the id of the entity being edited as hidden inputs.
- Show validation errors next to the field with `<liferay-ui:error key="..." message="..." />`.

## 6. Text and i18n
- Every label, message and error is a language key in `Language.properties`, written in kebab-case, for example `order-saved-successfully`.
- Read keys with `<liferay-ui:message key="..." />` or `LanguageUtil.get`.

## 7. Security
- Every action and resource command checks permissions in the service it calls.
- Resource commands that return data must authenticate and must not echo unescaped input.
- Never trust a hidden field for an id without an ownership check.

## 8. Before you say "done"
- Search for scriptlets with logic, unescaped output, hardcoded text, and `System.out`.
- Compile without tests or deployment and say what you ran.

See `references/MVCActionCommand.template.java` for a command skeleton.
