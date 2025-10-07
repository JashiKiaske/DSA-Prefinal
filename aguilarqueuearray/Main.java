/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aguilarqueuearray;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args) {
        Student studentQueue = new Student(5);

        studentQueue.enqueue(new Student.StudentData("S001", "Jashi Aguilar", "Information Technology"));
        studentQueue.enqueue(new Student.StudentData("S002", "Dave Sabarley", "Information Technology"));
        studentQueue.enqueue(new Student.StudentData("S003", "James Barrios", "Information Technology"));
        studentQueue.enqueue(new Student.StudentData("S004", "Jhon Dasig", "Information Technology"));

        studentQueue.showAll();

        studentQueue.program();

        studentQueue.dequeue();
        studentQueue.dequeue();

        System.out.println("\nAfter dequeuing two students:");
        studentQueue.showAll();
        studentQueue.program();

        System.out.println("\nPeek front student: " + studentQueue.peek());

        studentQueue.enqueue(new Student.StudentData("S005", "Ethan", "Information Technology"));
        studentQueue.showAll();
    }
}
