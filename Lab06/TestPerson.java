
public class TestPerson {

    public static void main(String[] args) {
        // Person object
        Person person = new Person("Peter", "123 Main St",
                "555-1234", "peter@email.com");
        System.out.println(person.toString());

        // Student object
        Student student = new Student("Susan", "456 College Ave",
                "555-5678", "susan@student.edu",
                Student.JUNIOR);
        System.out.println(student.toString());

        // Employee object
        Employee employee = new Employee("Eva", "789 Work Blvd",
                "555-9012", "eva@company.com",
                "Office 101", 50000);
        System.out.println(employee.toString());

        // Faculty object
        Faculty faculty = new Faculty("Frank", "321 Campus Dr",
                "555-3456", "frank@university.edu",
                "Science Building 201", 75000,
                "MWF 10-12", "Professor");
        System.out.println(faculty.toString());

        // Staff object
        Staff staff = new Staff("Shane", "654 Admin Way",
                "555-7890", "shane@university.edu",
                "Admin Building 105", 45000,
                "Administrative Assistant");
        System.out.println(staff.toString());
    }
}
