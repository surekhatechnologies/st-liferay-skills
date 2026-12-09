---
name: liferay-java-standards
description: Coding standards for Java in Liferay DXP / Portal 7.x - OSGi components, Service Builder, logging, exceptions, permissions, transactions, configuration and i18n. Use whenever writing, changing or refactoring Liferay Java code such as services, OSGi modules, model listeners, schedulers, REST resources or utilities.
---

# Liferay Java Standards

Apply these rules to all new or changed Liferay Java code. Match the project's Liferay version (`liferay.workspace.product` in `gradle.properties`).

## 1. Style (team choices - edit to taste)
- Use camelCase for every identifier: `logger`, `userLocalService`. Only `static final` constants are UPPER_SNAKE_CASE. Generated Service Builder code is exempt.
- Put braces on every `if`, `else`, `for`, `while`, even for one-line bodies.
- Do not use ternary operators. Use an early return or a small well-named method.
- Keep methods small: one job, at most 30 lines, nesting at most 3, at most 4 parameters.
- Name things for what they hold or do. Avoid `data`, `temp`, `obj`, `process`.

## 2. Naming
- Classes are PascalCase with a Liferay role suffix: `*Portlet`, `*MVCActionCommand`, `*MVCRenderCommand`, `*LocalServiceImpl`, `*ModelListener`, `*Configuration`, `*PortletKeys`.
- Service verbs: `addX`, `updateX`, `deleteX`, `getX` (throws when missing), `fetchX` (returns null).
- Booleans read as questions: `isX`, `hasX`, `canX`.

## 3. Components and dependencies
- Inject with `@Reference`. Do not call `*LocalServiceUtil` inside an `@Component`.
- Every `@Component` declares `service =` and the properties it needs.
- Keep classes under about 400 lines. Split by responsibility, not by size alone.
- In `build.gradle`, Liferay APIs are `compileOnly` with versions from the workspace BOM. Never use `latest`.

## 4. Liferay utilities
- Prefer `ParamUtil`, `GetterUtil`, `Validator`, `StringBundler`, `StringPool`, `ListUtil`, `HtmlUtil` over hand-written parsing and concatenation.
- Check null and empty values with `Validator.isNull` / `Validator.isNotNull`.

## 5. Logging
- Declare the logger as the first member: `private static final Log logger = LogFactoryUtil.getLog(MyClass.class);`
- Guard debug and info calls with `logger.isDebugEnabled()` / `isInfoEnabled()`.
- Build messages with `StringBundler.concat(...)`. Pass the exception as the last argument.
- Never use `System.out` or `printStackTrace`. Never log tokens, passwords or personal data.

## 6. Exceptions
- Throw specific `PortalException` subclasses. Catch narrowly. Never swallow an exception.
- Show users a message through `SessionErrors`, not a stack trace.

## 7. Service Builder
- Put business logic only in `*LocalServiceImpl`. Never edit `*BaseImpl`, `*ModelImpl` or generated persistence.
- Pass `ServiceContext`. Add resources with `resourceLocalService.addResources` for permissioned entities.
- Put `@Indexable` on add, update and delete methods of searchable entities.
- New entities carry `companyId`, `groupId`, `userId`, `userName`, `createDate`, `modifiedDate`.
- Writes that must succeed or fail together belong in one service method (transactional by default).

## 8. Security
- Check permissions in the service layer for every write and every read of non-public data. Hiding a button is not a permission check.
- Validate every input. Never trust a client-supplied id without an ownership check.
- Never put secrets, hostnames or environment URLs in code. Use `@Meta.OCD` configuration, environment variables or a secret store.

## 9. i18n and configuration
- No user-facing text in Java. Use `Language.properties` keys read with `LanguageUtil.get`.
- Tunable values go in a `@Meta.OCD` interface read through `ConfigurationProvider` with the right scope.

## 10. Performance
- No service call inside a loop that one query could replace.
- Paginate with `start, end`. Never use `QueryUtil.ALL_POS` on a table that can grow.
- Use `DynamicQuery` only when a finder cannot do the job.

## Before you say "done"
Search the changed files for leftovers (ignore comments and generated code):

| Look for | Pattern |
|---|---|
| Ternaries | `\?[^?:]*:` (skip generics such as `<?`) |
| Underscore names | `\b_[a-zA-Z]\w*` |
| Null comparisons | `[!=]=\s*null` |
| Service utils in OSGi | `(Local)?ServiceUtil\.` |
| Leftovers | `System\.out`, `printStackTrace` |

Then compile without tests or deployment (for example `./gradlew :modules:<name>:assemble`) and say what you ran.

See `references/examples.md` for before and after snippets.
