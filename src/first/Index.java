package first;

import java.io.*;
import java.util.Scanner;

public class Index {

    static String file_name = "student.txt";
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        try (
            FileWriter fw = new FileWriter(file_name, true);
            BufferedWriter bw = new BufferedWriter(fw);
        ) {
            System.out.print("Enter the student id: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter the student name: ");
            String std_name = sc.nextLine();

            System.out.print("Enter the course name: ");
            String course = sc.nextLine();

            bw.write(id + "," + std_name + "," + course);
            bw.newLine();

            System.out.println("Values created successfully");
        } catch (IOException e) {
            System.out.println("Error occurred while writing file");
        }
    }

    static void viewStudents() {
        try (
            FileReader fr = new FileReader(file_name);
            BufferedReader br = new BufferedReader(fr);
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Data not found");
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");

            System.out.print("Choose any one: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    System.exit(0);
                    break;
                case 2:
                    viewStudents();
                    System.exit(0);
                    break;
                case 3:
                    System.out.println("Thank you!!!");
                    System.exit(0);
                default:
                    System.out.println("Enter a valid option");
            }
        }
    }
}
