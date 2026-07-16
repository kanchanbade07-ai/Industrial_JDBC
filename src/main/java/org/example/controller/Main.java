package org.example.controller;

import java.util.ArrayList;
import java.util.Scanner;

import  org.example.entity.Student;
import  org.example.service.StudentService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService service = new StudentService();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1.Add Student");
            System.out.println("2.Display Students");
            System.out.println("3.Search Student");
            System.out.println("4.Update Student");
            System.out.println("5.Delete Student");
            System.out.println("6.Exit");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    Student s = new Student();

                    System.out.print("Enter Id : ");
                    s.setId(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    s.setName(sc.nextLine());

                    System.out.print("Enter Age : ");
                    s.setAge(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Course : ");
                    s.setCourse(sc.nextLine());

                    System.out.print("Enter Marks : ");
                    s.setMarks(sc.nextDouble());

                    if (service.addStudent(s) > 0)
                        System.out.println("Student Added Successfully");
                    else
                        System.out.println("Failed");

                    break;

                case 2:

                    ArrayList<Student> list = service.getAllStudents();

                    for (Student st : list) {

                        System.out.println(st.getId() + " "
                                + st.getName() + " "
                                + st.getAge() + " "
                                + st.getCourse() + " "
                                + st.getMarks());
                    }

                    break;

                case 3:

                    System.out.print("Enter Student Id : ");
                    int id = sc.nextInt();

                    Student st = service.searchStudent(id);

                    if (st != null)
                        System.out.println(st.getId() + " " + st.getName() + " "
                                + st.getAge() + " " + st.getCourse() + " "
                                + st.getMarks());
                    else
                        System.out.println("Student Not Found");

                    break;

                case 4:

                    Student u = new Student();

                    System.out.print("Enter Id : ");
                    u.setId(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    u.setName(sc.nextLine());

                    System.out.print("Enter Age : ");
                    u.setAge(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Course : ");
                    u.setCourse(sc.nextLine());

                    System.out.print("Enter Marks : ");
                    u.setMarks(sc.nextDouble());

                    if (service.updateStudent(u) > 0)
                        System.out.println("Updated Successfully");
                    else
                        System.out.println("Update Failed");

                    break;

                case 5:

                    System.out.print("Enter Student Id : ");
                    int sid = sc.nextInt();

                    if (service.deleteStudent(sid) > 0)
                        System.out.println("Deleted Successfully");
                    else
                        System.out.println("Delete Failed");

                    break;

                case 6:

                    System.out.println("Thank You");
                    sc.close();
                    System.exit(0);
            }
        }
    }
}