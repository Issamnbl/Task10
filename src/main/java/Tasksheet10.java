class Student {
    private String firstName;
    private String lastName;

    public Student(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Method to print full name
    public void printFullName() {
        System.out.println(firstName + " " + lastName);
    }
}

public class Tasksheet10 {
    public static void main(String[] args) {
        Student[] students = new Student[] {
                new Student("Issa", "Manibale"),
                new Student("Kate", "Gonzales"),
                new Student("Stacey", "Panginiban"),
        };

        for (Student s : students) {
            s.printFullName();
        }
    }
}
