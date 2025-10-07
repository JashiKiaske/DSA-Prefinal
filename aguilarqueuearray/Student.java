/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aguilarqueuearray;

/**
 *
 * @author User
 */
public class Student {

    // Inner class to hold student information
    public static class StudentData {
        String studentId;
        String studentName;
        String programName;

        public StudentData(String studentId, String studentName, String programName) {
            this.studentId = studentId;
            this.studentName = studentName;
            this.programName = programName;
        }

        @Override
        public String toString() {
            return "ID: " + studentId + ", Name: " + studentName + ", Program: " + programName;
        }
    }

    private StudentData[] studentQueue; // Array to hold queue of StudentData
    private int front; // index of front element
    private int rear;  // index of rear element
    private int capacity; // max capacity

    // Constructor to initialize queue capacity
    public Student(int capacity) {
        this.capacity = capacity;
        this.studentQueue = new StudentData[capacity];
        this.front = 0;
        this.rear = -1;
    }

    // Check if queue is full
    private boolean isFull() {
        return rear == capacity - 1;
    }

    // Check if queue is empty
    private boolean isEmpty() {
        return rear < front;
    }

    // Enqueue operation: add student to rear
    public void enqueue(StudentData newStudent) {
        if (isFull()) {
            System.out.println("Queue is full. Cannot enqueue student: " + newStudent);
            return;
        }
        studentQueue[++rear] = newStudent;
        System.out.println("Enqueued: " + newStudent);
    }

    // Dequeue operation: remove from front
    public StudentData dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Nothing to dequeue.");
            return null;
        }
        StudentData temp = studentQueue[front];
        studentQueue[front] = null; // Optional: help GC
        front++;

        // Reset pointers if queue is empty to reuse array from start
        if (isEmpty()) {
            front = 0;
            rear = -1;
        }
        System.out.println("Dequeued: " + temp);
        return temp;
    }

    // Peek operation: return front element without removing
    public StudentData peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Nothing at front.");
            return null;
        }
        return studentQueue[front];
    }

    // Show all students currently in queue
    public void showAll() {
        if (isEmpty()) {
            System.out.println("Queue is empty. No students to show.");
            return;
        }
        System.out.println("Students in queue:");
        for (int i = front; i <= rear; i++) {
            System.out.println(studentQueue[i]);
        }
    }

    // Display students grouped by program
    public void program() {
        if (isEmpty()) {
            System.out.println("Queue is empty. No students to display.");
            return;
        }
        // Group students by program name
        java.util.Map<String, java.util.List<StudentData>> groupMap = new java.util.HashMap<>();

        for (int i = front; i <= rear; i++) {
            StudentData s = studentQueue[i];
            groupMap.computeIfAbsent(s.programName, k -> new java.util.ArrayList<>()).add(s);
        }

        System.out.println("Students grouped by program:");
        for (java.util.Map.Entry<String, java.util.List<StudentData>> entry : groupMap.entrySet()) {
            System.out.println("Program: " + entry.getKey());
            for (StudentData s : entry.getValue()) {
                System.out.println("  " + s);
            }
            System.out.println();
        }
    }
}