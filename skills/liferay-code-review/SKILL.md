---
name: liferay-code-review
description: Score Liferay / Java code out of 10 against the liferay-java-standards, MVC portlet and client extension rules, and against the original requirement, then list concrete fixes. Use whenever Liferay code needs a review, rating, score or quality check, especially right after code was generated from a requirement, even if the user only says "review this" or "rate it".
---

# Liferay Code Review

Review only. Do not edit code, create branches or commit. Report findings and wait for the user to confirm any fix.

## 1. Gather
- Identify the changed files (diff, staged changes, or the paths the user names).
- Ask for the requirement or ticket if it was not given. Review without it, but say the requirement check was skipped.

## 2. Score (total 10)

| Area | Points | Look for |
|---|---|---|
| Requirement match | 3 | Every acceptance point is implemented. Nothing extra or missing. |
| Standards | 2 | Naming, braces, no ternary, small methods, Liferay utilities, logging. |
| Architecture | 2 | Right layer for each job, `@Reference` injection, thin MVC commands, client extension where it fits. |
| Security | 2 | Permission checks in the service, validated input, escaped output, no secrets. |
| Maintainability | 1 | Readable names, no dead code, language keys, configuration instead of constants. |

Give a score for each area and a total. Be strict: a missing permission check or a hardcoded secret caps the total at 6.

## 3. Findings
List each finding as:

`HIGH | MEDIUM | LOW - file:line - what is wrong - how to fix`

- HIGH: breaks the requirement, security risk, data loss, or blocks release.
- MEDIUM: standards or architecture breach that will cause trouble later.
- LOW: naming, style, small cleanups.

## 4. Output format
1. Score table with the total out of 10.
2. Requirement check: each acceptance point as met, partly met, or missing.
3. Findings, HIGH first.
4. A short prioritised action list.
5. What you could not check, such as tests you did not run.

## 5. Rules for the reviewer
- Cite file and line for every finding. Do not report what you did not see in the code.
- Do not claim tests pass unless you ran them. Do not run tests, build or deploy without asking.
- Hold fixes until the user confirms.
