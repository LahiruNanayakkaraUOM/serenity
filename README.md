# Plants QA - Serenity BDD & Cucumber

Automated tests for Plant List UI and API using **Serenity BDD** and **Cucumber**.

## Structure

```
src/test/
├── java/com/plants/qa/
│   ├── api/              # API client and DTOs
│   ├── config/           # Test configuration (base URL, credentials)
│   ├── pages/            # Page Objects (Login, Plant List, Add Plant)
│   ├── runner/           # Cucumber JUnit runner
│   ├── steps/            # Step definitions (UI, API, hooks)
│   └── support/          # Scenario context
└── resources/
    ├── features/         # Gherkin feature files
    │   ├── ui/user/      # UI User tests (search, filter, sort, Low badge)
    │   ├── ui/admin/     # UI Admin tests (Add/Edit/Delete visibility, Add plant)
    │   ├── api/user/     # API User tests (paged, search, filter, 403 create/delete)
    │   └── api/admin/    # API Admin tests (create, delete, update, validation)
    ├── serenity.conf     # Serenity base URL and settings
    ├── cucumber.properties
    └── junit-platform.properties
```

## Prerequisites

- **Java 17**
- **Maven 3.8+**
- Application under test running (e.g. `http://localhost:8080`)

## Configuration

- **Base URL**: Set in `src/test/resources/serenity.conf` (`webdriver.base.url`, `rest.base.url`). Override with `-Dwebdriver.base.url=...` and `-Drest.base.url=...`.
- **Credentials**: Set in `serenity.conf` or `TestConfig`: `admin.username`, `admin.password`, `user.username`, `user.password`. Defaults: admin/admin, user/user.
- **Auth API**: `AuthApiClient` assumes login endpoint `POST /api/auth/login` with JSON `{"username","password"}` and response containing `token` or `access_token`. Adjust in `AuthApiClient` if your API differs.

## Run tests

```bash
# All scenarios
mvn verify

# Only UI tests
mvn verify -Dcucumber.filter.tags="@ui"

# Only API tests
mvn verify -Dcucumber.filter.tags="@api"

# Only User role tests
mvn verify -Dcucumber.filter.tags="@user"

# Only Admin role tests
mvn verify -Dcucumber.filter.tags="@admin"

# Single test case (e.g. TC_PLT_UI_USER_01)
mvn verify -Dcucumber.filter.tags="@TC_PLT_UI_USER_01"
```

## Reports

- **Serenity**: `target/site/serenity/index.html`
- **Cucumber**: `build/reports/cucumber/report.html` (if configured)

## Test cases covered

| ID | Type | Description |
|----|------|-------------|
| TC_PLT_UI_USER_01–07 | UI User | Search by name, No plants found, Category filter, Price sort, Low badge |
| TC_PLT_UI_ADMIN_01–06 | UI Admin | Add Plant / Edit / Delete visibility, Add plant, Name validation, Cancel |
| TC_PLT_API_USER_01–05 | API User | Paged list, Search, Category filter, 403 create, 403 delete |
| TC_PLT_API_ADMIN_01–05 | API Admin | Create plant, Quantity validation, Delete, Update category, Reject parent category |

## Selectors

UI selectors are generic (e.g. `input[name='name']`, `table tbody tr`). If your app uses different IDs or classes, update the **Page Objects** in `src/test/java/com/plants/qa/pages/` (and optionally add `data-testid` attributes in the app).
