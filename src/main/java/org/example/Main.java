package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
        TextEditor editor = new TextEditor("Ваш автомобиль - ");

        Snapshot snapshot = editor.save();

        editor.append("Nissan");
        System.out.println(editor.getText());

        editor.restore(snapshot);
        System.out.println(editor.getText());

        editor.append("Toyota");
        System.out.println(editor.getText());

        editor.undo();
        System.out.println(editor);
    }
}
