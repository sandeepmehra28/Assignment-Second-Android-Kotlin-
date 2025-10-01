# Assignment‑Second‑Android‑Kotlin

This is my second Android assignment in Kotlin. It demonstrates basic quiz / multiple-choice dialog functionality using Android UI components and logic.

---

## 🛠️ Features

- Display multiple-choice questions using `AlertDialog`
- Track user selections via `setMultiChoiceItems`
- Validate the selected answer (ensure only one correct option is picked)
- Show feedback (`Toast`) for correct / incorrect choices
- Support for multiple questions (each handled separately)
- Modular dialog logic for each question

---

## 📂 Project Structure

.
├── app/
│ ├── src/
│ │ ├── main/
│ │ │ ├── java/… (Kotlin source files)
│ │ │ └── res/… (layouts, strings, etc.)
│ └── AndroidManifest.xml
├── .gitignore
├── build.gradle
├── settings.gradle
└── README.md


---

## 🔍 Sample Code Snippet

Here’s an example of how a single question dialog is implemented (simplified):

```kotlin
val options = arrayOf("A) Python", "B) Java", "C) JavaScript", "D) Ruby")
val selectedItems = mutableListOf<Int>()

AlertDialog.Builder(this)
    .setTitle("Which of the following is a statically typed programming language?")
    .setMultiChoiceItems(options, null) { _, index, isChecked ->
        if (isChecked) {
            selectedItems.add(index)
        } else {
            selectedItems.remove(index)
        }
    }
    .setPositiveButton("Submit") { _, _ ->
        val correctIndex = 1 // "B) Java"
        if (selectedItems.size == 1 && selectedItems.contains(correctIndex)) {
            Toast.makeText(this, "✅ Correct answer!", Toast.LENGTH_LONG).show()
        } else {
            Toast.makeText(this, "❌ Wrong answer. Correct is B) Java", Toast.LENGTH_LONG).show()
        }
    }
    .setNegativeButton("Cancel") { dialog, _ -> dialog.dismiss() }
    .show()


✅ How to Run

1.Clone the repository:
 git clone https://github.com/sandeepmehra28/Assignment-Second-Android-Kotlin-.git
2.Open the project in Android Studio.

3.Sync Gradle and build the project.

4.Run the app on an emulator or physical device.



📌 Future Improvements / Roadmap

-Use RadioButtons or single-choice dialogs (so only one can be selected)

-Add score tracking across multiple questions

-Add a results screen summarizing which questions were correct / wrong

-Better UI / styling (Material Components, custom layouts)

-Store questions in data models rather than hardcoding



🧑‍💼 About Me

-Name: Sandeep Mehra

-Education: BCA in Computer Science

-Passionate about Android development, Java/Kotlin, and building learning apps.
