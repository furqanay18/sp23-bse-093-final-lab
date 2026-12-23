# Custom Commands (Task 2E)

All commands are run from the project root.

## Run everything
```
mvn clean test
```

## Run by tag (uses -Dcucumber.filter.tags)
Run only smoke scenarios:
```
mvn test "-Dcucumber.filter.tags=@smoke"
```

Run only regression scenarios:
```
mvn test "-Dcucumber.filter.tags=@regression"
```

Run only negative scenarios:
```
mvn test "-Dcucumber.filter.tags=@negative"
```

## Exclude a group
Run everything except negative scenarios:
```
mvn test "-Dcucumber.filter.tags=not @negative"
```

Smoke tests that are not negative:
```
mvn test "-Dcucumber.filter.tags=@smoke and not @negative"
```

## Reports (Task 2F)
After any run, Cucumber writes the reports configured in
`src/test/resources/junit-platform.properties`:

- HTML: `target/cucumber-reports/report.html`
- JSON: `target/cucumber-reports/report.json`

Open the HTML file in a browser to review the run. Copy it into the
`reports/` folder if you want the generated output committed to the repo.
