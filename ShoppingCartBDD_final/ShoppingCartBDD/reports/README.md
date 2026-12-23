# Generated Reports

The HTML and JSON Cucumber reports are produced automatically when the suite runs
(configured in `src/test/resources/junit-platform.properties`):

- `target/cucumber-reports/report.html`
- `target/cucumber-reports/report.json`

To include the HTML output in the repository, run `mvn clean test` and copy
`target/cucumber-reports/report.html` into this folder.
