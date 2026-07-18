package util;

import model.Student;
import java.util.List;

public class MergeSort {

    public static void sortByMarksDescending(List<Student> students) {
        if (students.size() <= 1) return;
        Student[] array = students.toArray(new Student[0]);
        Student[] temp = new Student[array.length];
        mergeSort(array, temp, 0, array.length - 1);
        for (int i = 0; i < array.length; i++) {
            students.set(i, array[i]);
        }
    }

    private static void mergeSort(Student[] array, Student[] temp, int left, int right) {
        if (left >= right) return;
        int mid = (left + right) / 2;
        mergeSort(array, temp, left, mid);
        mergeSort(array, temp, mid + 1, right);
        merge(array, temp, left, mid, right);
    }

    private static void merge(Student[] array, Student[] temp, int left, int mid, int right) {
        for (int i = left; i <= right; i++) temp[i] = array[i];

        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            // Descending order: higher marks first
            if (temp[i].getMarks() >= temp[j].getMarks()) {
                array[k++] = temp[i++];
            } else {
                array[k++] = temp[j++];
            }
        }
        while (i <= mid) array[k++] = temp[i++];
        while (j <= right) array[k++] = temp[j++];
    }
}
