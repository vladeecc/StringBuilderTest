package org.example;

// Snapshot (memento)

public class Snapshot {
    private final String state;

    public Snapshot(String text) {
        this.state = text;
    }

    public String getSavedText() {
        return state;
    }
}
