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
| POST | /api/urls | Here in this API call you send the longUrl and the API returns the shortcode of the sent longUrl. |
| GET | /api/urls/{code} | This call it redirects to the main link which is mapped to the shortcode sent. |
| GET | /api/urls/{code}/stats | This call sends you back the number of times you opened the longUrl and  I am still going to add when i opened last time it will soon be added. |

**Example:**
```
POST /api/urls
Body: https://example.com
Response: [the code you got back]
```

## How it works
- **Short codes:** [Each link is saved in the database first, which gives it a unique number (its id). That number is then converted into a short code using Base62, which uses letters and digits instead of just 0-9. Because every link has a different id, no two links can ever get the same code, so there's no need to check for collisions.]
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
