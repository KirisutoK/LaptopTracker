# JavaFX
> A Java library for building **desktop GUI applications**.
(Think: instead of printing to the console, your program opens a real window the user clicks on)

---

## 1. Event-Driven Programming

A console program runs top to bottom and ends. A JavaFX program opens a window and then **waits**, reacting to what the user does.

| Console App | JavaFX App |
|---|---|
| Runs top to bottom, then ends | Opens a window, then **waits for the user** |
| Your code decides what happens next | The **user's clicks** decide what happens next |

📌 Since Java 11, JavaFX is **not in the JDK**. Add it separately (IntelliJ: **New Project > JavaFX**).

---

## 2. Stage, Scene, Node

Every JavaFX app is a **tree** of objects:

```
Stage            ← the window
 └── Scene       ← the content inside the window
      └── Layout (root)
           ├── Label
           └── Button
```

| Term | Is |
|---|---|
| **Stage** | The window |
| **Scene** | What the window shows. Swap it to change screens |
| **Node** | Anything inside the scene (layouts, buttons, labels) |

---

## 3. The Application Class

Your app **extends `Application`** and overrides **`start(Stage)`**. JavaFX calls `start` for you.

```java
public class HelloApp extends Application {

    @Override
    public void start(Stage stage) {
        Label label = new Label("Hello!");
        VBox root = new VBox(label);

        stage.setScene(new Scene(root, 300, 200));
        stage.setTitle("My Authentication");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);   // starts JavaFX, which then calls start()
    }
}
```

---

## 4. Layouts

A layout decides **where** its children go, so you never place things by exact pixels.

| Layout | Arranges children |
|---|---|
| `VBox` | In a vertical column |
| `HBox` | In a horizontal row |
| `BorderPane` | Top, bottom, left, right, center |
| `GridPane` | In rows and columns: `add(node, column, row)` |
| `StackPane` | On top of each other |

```java
VBox form = new VBox(10);            // 10px spacing between children
form.getChildren().addAll(label, field, button);
```

💡 Layouts nest inside each other: an `HBox` of buttons at the bottom of a `BorderPane`.

---

## 5. Controls

Controls are the pieces the user sees and interacts with.

| Control | Is |
|---|---|
| `Label` | Text to display |
| `Button` | Something to click |
| `TextField` | One line of input (`getText()`) |
| `CheckBox` / `RadioButton` | On/off / pick one of several |
| `ComboBox<T>` | A dropdown (`getValue()`) |
| `TableView<T>` | A table of objects |

---

## 6. Events

An **event handler** is code that runs when something happens. It's a functional interface, so you pass a **lambda** (Lesson 13).

```java
button.setOnAction(e -> label.setText("Clicked!"));
```

`e` is the event object, which holds details like which key was pressed.

---

## 7. Properties and Binding

JavaFX values are **properties**: values that can tell other code when they change.

```java
// Listen: run code whenever the value changes
field.textProperty().addListener((obs, oldV, newV) -> counter.setText(newV.length() + " chars"));

// Bind: keep one value always equal to another
preview.textProperty().bind(field.textProperty());
```

---

## 8. ObservableList and TableView

An **`ObservableList`** is a list that **updates the UI automatically** when it changes.

```java
ObservableList<Ticket> tickets = FXCollections.observableArrayList();
table.setItems(tickets);

tickets.add(new Ticket(101, "Printer jammed"));   // the row appears instantly
```

Each `TableColumn` says **which getter** fills it:
```java
TableColumn<Ticket, String> titleCol = new TableColumn<>("Title");
titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));   // calls getTitle()
```

---

## 9. FXML

**FXML** moves the **layout into an XML file** and keeps the **logic in a Java controller**. That's Single Responsibility (Lesson 11).

```xml
<VBox fx:controller="com.example.TicketController">
    <TextField fx:id="titleField"/>
    <Button text="Save" onAction="#handleSave"/>
</VBox>
```

```java
public class TicketController {
    @FXML private TextField titleField;   // matches fx:id

    @FXML
    private void handleSave() {            // matches #handleSave
        System.out.println(titleField.getText());
    }
}
```

📌 **The rule:** `fx:id` and `#methodName` must match the Java names exactly. **Scene Builder** writes the FXML for you by drag and drop.

---

## 10. CSS Styling

JavaFX is styled with CSS, and every property starts with **`-fx-`**.

```css
.button { -fx-background-color: #2563eb; -fx-text-fill: white; }
```

```java
scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
```

---

## 11. The JavaFX Application Thread

All UI work runs on **one thread**.
- **Slow code on it freezes the window** (file reads, network calls)
- **Changing the UI from another thread throws an exception**

So you run slow work on a background thread, then update the UI with:
```java
Platform.runLater(() -> label.setText("Done!"));
```

---

## 📋 Quick Reference

| Concept | Main Idea |
|---|---|
| Event-driven | The app waits and reacts to the user |
| Stage / Scene / Node | Window / its content / everything inside |
| `Application` | Extend it, override `start(Stage)`, call `launch(args)` |
| Layouts | Decide where children go (`VBox`, `HBox`, `BorderPane`, `GridPane`) |
| Controls | What the user sees and clicks |
| Events | `setOnAction(e -> ...)`, a lambda |
| Properties | Values that report changes. Listen or bind |
| `ObservableList` | A list that updates the UI by itself |
| FXML | Layout in XML, logic in a controller |
| CSS | Styling with `-fx-` properties |
| UI thread | Never block it. Update it with `Platform.runLater` |