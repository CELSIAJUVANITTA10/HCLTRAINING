# Day 26 – API Design Review: School Library

## Objective
Design a REST API for a school library on paper, then review and correct 10 poorly designed endpoints.

## Contents
- `docs/school-library-api-design.md` – resources, URL conventions, methods, request/response examples, status codes, and error format.
- `docs/10-bad-endpoints-review.md` – critique of 10 badly designed endpoints and their RESTful replacements.

## How to use
1. Read the API design document.
2. For each resource, identify the noun-based URL and the HTTP method's meaning.
3. Review all 10 bad endpoints and explain why the original design is problematic.
4. Compare each bad endpoint with its corrected version.
5. Use the documents as your Day 26 submission/review notes.

## Design assumptions
- Base URL: `/api/v1`
- JSON request and response bodies.
- Authentication is required for circulation and administrative operations.
- A student can borrow a book only when a copy is available and the student has no borrowing-policy violation.
- The design is a paper exercise; no Spring Boot implementation or database is required.
