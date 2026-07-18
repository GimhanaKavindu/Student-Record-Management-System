package datastructures;

import model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentBST {

    private class Node {
        Student student;
        Node left, right;
        Node(Student student) { this.student = student; }
    }

    private Node root;

    public void insert(Student student) {
        root = insertRec(root, student);
    }

    private Node insertRec(Node node, Student student) {
        if (node == null) return new Node(student);
        int cmp = student.getId().compareTo(node.student.getId());
        if (cmp < 0) node.left = insertRec(node.left, student);
        else if (cmp > 0) node.right = insertRec(node.right, student);
        else node.student = student; // update if ID already exists
        return node;
    }

    public Student search(String id) {
        Node current = root;
        while (current != null) {
            int cmp = id.compareTo(current.student.getId());
            if (cmp == 0) return current.student;
            current = cmp < 0 ? current.left : current.right;
        }
        return null;
    }

    public void delete(String id) {
        root = deleteRec(root, id);
    }

    private Node deleteRec(Node node, String id) {
        if (node == null) return null;
        int cmp = id.compareTo(node.student.getId());
        if (cmp < 0) {
            node.left = deleteRec(node.left, id);
        } else if (cmp > 0) {
            node.right = deleteRec(node.right, id);
        } else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            Node successor = node.right;
            while (successor.left != null) successor = successor.left;
            node.student = successor.student;
            node.right = deleteRec(node.right, successor.student.getId());
        }
        return node;
    }

    public List<Student> inOrder() {
        List<Student> result = new ArrayList<>();
        inOrderRec(root, result);
        return result;
    }

    private void inOrderRec(Node node, List<Student> result) {
        if (node == null) return;
        inOrderRec(node.left, result);
        result.add(node.student);
        inOrderRec(node.right, result);
    }
}
