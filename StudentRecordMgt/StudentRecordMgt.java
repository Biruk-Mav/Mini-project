package StudentRecordMgt;

import java.util.ArrayList;

class Students {
    //field
    int id;
    String name;
    double CGPA;
    int age;
    String dept;

    //class constructor
    public Students(int id, String name, double CGPA, int age, String dept) {
        //referencing for caller
        this.id = id;
        this.name = name;
        this.CGPA = CGPA;
        this.age = age;
        this.dept = dept;
    }

    //class method to display student info
    public String dispStudInfo() {
        return ("ID " + this.id + ": My name is " + this.name + " with CGPA of " + this.CGPA + " and I am " + this.age + " years old and " + "from the department of " + this.dept);
    }
}

//main method class
class StudentRecordMgt {
    //list that keeps all the records
    static ArrayList<Students> records = new ArrayList<Students>();

    //add a new record
    static void addStudent(Students s) {
        records.add(s);
        System.out.println("Record added");
    }

    //display all records
    static void displayAll() {
        for (Students s : records) {
            System.out.println(s.dispStudInfo());
        }
    }

    //search a record by id
    static Students searchStudent(int id) {
        for (Students s : records) {
            if (s.id == id) {
                return s;
            }
        }
        return null;
    }

    //delete a record by id
    static void deleteStudent(int id) {
        Students s = searchStudent(id);
        if (s != null) {
            records.remove(s);
            System.out.println("Record deleted");
        } else {
            System.out.println("Student not found");
        }
    }

    public static void main(String[] args) {
        //object instantiation
        Students s1 = new Students(1, "Kidist", 3.98, 22, "CS");
        Students s2 = new Students(2, "Biruk", 3.5, 22, "CS");

        //calling the methods
        addStudent(s1);
        addStudent(s2);
        displayAll();

        Students found = searchStudent(2);
        System.out.println(found.dispStudInfo());

        deleteStudent(1);
        displayAll();
    }
}