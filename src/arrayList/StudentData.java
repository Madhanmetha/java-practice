package arrayList;

import java.util.*;

class Student {
    int age;
    String name;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String toString() {
    	return name+age;
    }

}

public class StudentData {
    public static void main(String[] args) {
    	
    	
    	
        Scanner sc = new Scanner(System.in);
        ArrayList<Object> studentList = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name: ");
            String name = sc.next();
            System.out.print("Enter age: ");
            int age = sc.nextInt();
            Student s = new Student(name, age);
            studentList.add(s.toString());
        }

//        System.out.println(studentList);
        for (Object s : studentList) {
            System.out.println(s);
        }
    }
}
