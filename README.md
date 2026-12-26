# URL Shortener

Shortens the long Url.

**Live demo:** Not Yet only backend deployed.

## Features
- [Shorten a long URL into a short code]
- [Redirects the short link to the original]
- [Counts clicks for each link]
- [What happens on invalid input or an unknown code?]

## Tech Stack
Java 17, Spring Boot, Spring Data JPA, PostgreSQL (Neon), Docker, Render

## API

| Method | Path | What it does |
|--------|------|--------------|
| POST | /api/urls | [what you send, what comes back] |
| GET | /api/urls/{code} | [what happens] |
| GET | /api/urls/{code}/stats | [what comes back] |

**Example:**
```
POST /api/urls
Body: https://example.com
Response: [the code you got back]
```

## How it works
- **Short codes:** [In your own words: where does the code come from, and why can't two links get the same one?]
- **Click tracking:** [Why is there a separate ClickEvent table instead of a counter?]
- **Errors:** [How do unknown codes and bad URLs get turned into responses?]

## Run it locally
1. Install JDK 17 and PostgreSQL.
2. Set these environment variables: `DATABASE_URL`, `DATABASE_USERNAME`, `DATABASE_PASSWORD`
3. Run `./mvnw spring-boot:run`

## Limitations / next steps
- [Codes are sequential, so they can be guessed]
- [Same URL can get several codes]
- [Things you plan to add: rate limiting, Redis caching, login]
