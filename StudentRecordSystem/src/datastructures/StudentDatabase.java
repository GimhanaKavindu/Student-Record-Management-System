package datastructures;

import model.Student;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentDatabase {

    private final Map<String, Student> studentMap = new HashMap<>();
    private final StudentBST studentTree = new StudentBST();
    private final UndoManager undoManager = new UndoManager();

    public boolean addStudent(Student student) {
        if (studentMap.containsKey(student.getId())) {
            return false; // duplicate ID
        }
        studentMap.put(student.getId(), student);
        studentTree.insert(student);
        return true;
    }

    public Student searchByIdHash(String id) {
        return studentMap.get(id);
    }

    public Student searchByIdTree(String id) {
        return studentTree.search(id);
    }

    public boolean deleteStudent(String id) {
        Student student = studentMap.remove(id);
        if (student == null) return false;
        studentTree.delete(id);
        undoManager.recordDeletion(student);
        return true;
    }

    public boolean undoLastDelete() {
        Student student = undoManager.undoLastDeletion();
        if (student == null) return false;
        studentMap.put(student.getId(), student);
        studentTree.insert(student);
        return true;
    }

    public boolean hasUndoAvailable() {
        return undoManager.hasUndo();
    }

    public List<Student> getAllSortedById() {
        return studentTree.inOrder();
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(studentMap.values());
    }

    public int totalStudents() {
        return studentMap.size();
    }
}
