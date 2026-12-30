# LaptopTracker

A desktop app for tracking the laptops managed by the Finger Lakes Community College IT HelpDesk. It is being built to replace a OneNote tracker with something faster to search and easier to keep up to date.

> [!NOTE]
> **Status:** early development. The project setup is done, and the laptop list is next.

## Planned Features

- [ ] Add, edit, search and filter laptops
- [ ] Track status: available, checked out, in repair, retired
- [ ] Check laptops out and in, and highlight overdue ones
- [ ] Staff login with Admin and Staff roles
- [ ] Activity log of who changed what
- [ ] CSV import and export
- [ ] Tags and notes

## Built With

- Java 25
- JavaFX 25 (FXML)
- Maven
- ControlsFX and Ikonli
- JUnit 5
- PostgreSQL (planned)

## Getting Started

**You need:** [JDK 25](https://www.oracle.com/java/technologies/downloads/), Git and IntelliJ IDEA.

1. Clone the project, using the link from the green **Code** button on GitHub:

   ```bash
   git clone <url>
   ```

2. Open the folder in IntelliJ and wait for Maven to finish loading.
3. Open `Launcher.java` and click the green arrow beside `main`.

Run `Launcher`, not `HelloApplication`.

**Expected warning:** you will see "Unsupported JavaFX configuration" when the app starts. It's safe to ignore. We removed `module-info.java` because it caused library errors, so please don't add it back.

## Project Structure

```text
docs/                 Guides and cheat sheets
src/main/java/        Application code
src/main/resources/   FXML screens and styles
pom.xml               Libraries and build settings
```

## How We Work

1. Pick an issue and assign it to yourself.
2. Update `main`, then create a branch:

   ```bash
   git switch main
   git pull
   git switch -c feature/<short-name>
   ```

3. Commit in small steps, then push your branch:

   ```bash
   git push -u origin feature/<short-name>
   ```

4. Open a pull request and write `Closes #<issue number>` in the description.
5. Merge after a teammate has reviewed and run it.

See the [docs folder](docs) for Git and Markdown help.

## Data and Privacy

Never commit real student names, serial numbers or passwords. Use made-up data for development and screenshots.

## Team

- Christ Dampog
- Riley
- Ava