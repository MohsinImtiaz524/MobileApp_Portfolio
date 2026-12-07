# Mohsin Imtiaz — Android Portfolio

Native Android portfolio built with Java, XML layouts, Material Components, fragments, RecyclerView and SQLite. The existing theme, colours and navigation remain in place.

## Content

- Home: introduction, location, direct contact links and featured projects.
- About: supplied professional summary and BS Software Engineering (Student).
- Skills: all 24 technologies, each with an initially collapsed explanation.
- Projects: all five projects, each with an initially collapsed overview, features and technology information. Client-based projects have a label.
- Contact: email, WhatsApp, GitHub, LinkedIn username and location.

Filters, old portrait, statistics, testimonials, employment history, services, collaboration status, copy-email actions and unsupported social profiles were removed.

## Updating content

- `app/src/main/res/values/strings.xml`: identity, education, contact details and interface copy.
- `app/src/main/res/values/links.xml`: confirmed external contact URLs. LinkedIn remains empty until its profile URL is confirmed.
- `app/src/main/assets/portfolio.json`: project descriptions, features, confirmed technology tags and individual skill explanations.
- `data/PortfolioSeeder.java`: maps these sources into SQLite through the existing data layer. Increment `DATABASE_VERSION` in `PortfolioDatabase.java` when changing seeded content so existing installs refresh it. The database contains bundled portfolio content only.

Project repository/demo URLs are unavailable and hidden. Stacks are only confirmed for ZYRUS AI; no other project has inferred technology tags. Orbit OS retains the conditional wording for AI assistance. No institution or employment dates were supplied.

## Build and checks

Use Android Studio with the SDK/toolchain configured by this project, or run:

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest lintDebug
```

There is no separate JavaScript type-check command: Java compilation is part of the Android build. No new dependencies were introduced.

Application namespace and ID: `com.mohsin.portfolio`. This installs separately from the previous owner's app.
