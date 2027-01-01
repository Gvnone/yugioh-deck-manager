# Yu-Gi-Oh Deck Manager

A web app for Yu-Gi-Oh duelists: browse decks and cards, build your own decks and manage them from your duel room.

![All decks with their archetype, duelist and cards](docs/screenshot.png)

## What it does

- **Decks, duelists and cards.** Everyone can look around and search the decks.
- **Your duel room.** Sign up or log in to see your profile and your own decks.
- **Add, change and remove decks** without reloading the page. The form checks your input before it is sent.
- **Import decks from a CSV file** (admins). The rows are handled in the background, so the page answers right away.
- **REST API** for decks, cards and duelists. The separate
  [client](https://github.com/Gvnone/yugioh-deck-manager-client) uses it too.

![The duel room of Seto Kaiba with his decks](docs/duel-room.png)

Who can do what:

|                              | Guest | Duelist          | Admin       |
|------------------------------|-------|------------------|-------------|
| Look at decks and duelists   | yes   | yes              | yes         |
| Add a deck                   | no    | yes, for yourself | yes        |
| Change or remove a deck      | no    | your own decks   | any deck    |
| See a full duelist profile   | no    | your own         | any profile |
| Import a CSV file            | no    | no               | yes         |

The service checks these rules itself, so hiding a button is not the only protection.

## Built with

Java 21, Spring Boot 4 (MVC, Data JPA, Security, Cache), MapStruct, Thymeleaf, PostgreSQL 18, JavaScript with webpack,
Sass, Bootstrap (Bootswatch Pulse), Joi and anime.js, Docker and Gradle.

## Run it

You need Java 21, Docker and Node.js.

```bash
docker compose up -d
./gradlew bootRun
```

Open http://localhost:8080. Gradle builds the JavaScript and Sass first. The database runs on port 5435 and is made again,
with sample data, at every start.

### Demo logins

| Duelist             | Email                              | Password     | Role    |
|---------------------|------------------------------------|--------------|---------|
| Maximillion Pegasus | `maximillion.pegasus@duel.com`     | `pegasus123` | ADMIN   |
| Seto Kaiba          | `seto.kaiba@duel.com`              | `kaiba123`   | ADMIN   |
| Joey Wheeler        | `joey.wheeler@duel.com`            | `joey123`    | DUELIST |

The login page lists all demo logins. The other duelists have decks but can't log in.

### CSV import

Log in as an admin and open http://localhost:8080/decks/import. One deck per line, with the id of its duelist; there is a
sample in `src/main/resources/test-import.csv`.

```csv
# Name;Archetype;Duelist ID
My imported deck;Spellcaster;1
```

### Work on the front end

The JavaScript is in `src/main/js`.

| Command         | What it does                            |
|-----------------|-----------------------------------------|
| `npm run build` | builds into `src/main/resources/static` |
| `npm run lint`  | ESLint                                  |
| `npm run check` | checks the format with dprint           |
| `npm run fmt`   | formats the code with dprint            |

## Test

The test database uses the same port, so stop the normal one first:

```bash
docker compose down
docker compose -f docker-compose.test.yml up -d
./gradlew test
```

There are unit tests with mocks, and integration tests that run against PostgreSQL and make their own data.

## API

| Request                               | What it does                                          |
|---------------------------------------|-------------------------------------------------------|
| `GET /api/decks?query=toon`           | search decks (the results are cached)                 |
| `GET /api/decks/{id}/cards`           | the cards of a deck                                   |
| `POST /api/decks`                     | add a deck (logged in)                                |
| `PATCH /api/decks/{id}`               | change a deck (owner or admin)                        |
| `DELETE /api/decks/{id}`              | remove a deck (owner or admin)                        |
| `POST /api/cards/client`, `POST /api/decks/client` | add a card or a deck from the separate client, without login |

Without a login a write answers 401, and changing someone else's deck answers 403.

## About

I built this by myself. It is a fan project: Yu-Gi-Oh! and the card pictures belong to their owners.
