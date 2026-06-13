package org.example;
// Originator

import java.util.Stack;

public class TextEditor {
    private StringBuilder currentText;
    private final Stack<String> history;

    public TextEditor(String initialText) {

        this.currentText = new StringBuilder(initialText);
        this.history = new Stack<>();
    }

    public void append(String text) {
        currentText.append(text);
    }

    public void delete(int start, int end) {
        currentText.delete(start, end);
    }
    public void undo() {
        if (!history.isEmpty()) currentText = new StringBuilder(history.pop());
        else {
            System.out.println("Ваш автомобиль");
        }
    }

    public Snapshot save() {

        return new Snapshot(currentText.toString());
    }


    public void restore(Snapshot snapshot) {
        this.currentText = new StringBuilder(snapshot.getSavedText());
    }

    public String getText() {
        return currentText.toString();
    }
}
