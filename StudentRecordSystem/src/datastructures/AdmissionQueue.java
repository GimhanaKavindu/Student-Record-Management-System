package datastructures;

import model.Student;
import java.util.LinkedList;
import java.util.Queue;

public class AdmissionQueue {

    private final Queue<Student> pendingRequests = new LinkedList<>();

    public void addRequest(Student student) {
        pendingRequests.offer(student);
    }

    public boolean hasPending() {
        return !pendingRequests.isEmpty();
    }

    public Student processNext() {
        return pendingRequests.poll();
    }

    public Student peekNext() {
        return pendingRequests.peek();
    }

    public int pendingCount() {
        return pendingRequests.size();
    }
}
