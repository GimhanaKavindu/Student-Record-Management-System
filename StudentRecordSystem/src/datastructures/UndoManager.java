package datastructures;

import model.Student;
import java.util.Stack;

public class UndoManager {

    private final Stack<Student> deletedHistory = new Stack<>();

    public void recordDeletion(Student student) {
        deletedHistory.push(student);
    }

    public boolean hasUndo() {
        return !deletedHistory.isEmpty();
    }

    public Student undoLastDeletion() {
        if (deletedHistory.isEmpty()) return null;
        return deletedHistory.pop();
    }

    public int historySize() {
        return deletedHistory.size();
    }
}
