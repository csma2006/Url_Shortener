# URL Shortener

A web service that turns long URLs into short links and counts how often each link is opened.

**Live demo:** soon

## Features
- Shorten a long URL into a short code
- Opening a short link redirects to the original URL
- Click tracking with a stats endpoint
- Input validation and clear JSON error responses
- Added Rate limiter allow 8 request per minute from an ip.

## Tech Stack
Java 17, Spring Boot, Spring Data JPA, PostgreSQL (Neon), Docker, Render

## API

| Method | Path | Description |
|--------|------|-------------|
| POST | /api/urls | Send a long URL as plain text, get a short code back (400 if the URL is invalid) |
| GET | /api/urls/{code} | Redirects (302) to the original URL, or 404 if the code doesn't exist |
| GET | /api/urls/{code}/stats | Returns the click count for a code |

## How it works
- **Short codes:** Each link is saved first, which gives it a unique id. That id is converted to a short code with Base62 (letters and digits), so two links can never get the same code.
- **Click tracking:** Every click is saved as its own row in a separate table, so I keep when and from what browser each click came, not just a total.
- **Errors:** A single global exception handler turns failures (unknown code, invalid URL) into consistent JSON responses.

## Run locally
1. Install JDK 17 and PostgreSQL.
2. clone the repository into your computer.
3. Set the environment variables `DATABASE_URL`, `DATABASE_USERNAME` and `DATABASE_PASSWORD`.
4. Run `./mvnw spring-boot:run`

## Limitations and next steps
- Codes are sequential, so they can be guessed
- The same URL can receive several different codes
- Planned: caching, and user accounts
