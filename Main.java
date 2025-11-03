public class Main {
    public static void main(String[] args) {
        Person[] people = {
                new Student("Іванов", "Антон", 21, "АД-241", "KB12345678"),
                new Lecturer("Петренко", "Дима", 43, "Програмної інженерії", 18000.00),
                new Student("Сидоренко", "Анна", 19, "АД-241", "KB87654321"),
                new Lecturer("Ковальчук", "Ева", 35, "Вищої математики", 16500.00),
                new Person("Шевченко", "Анатолiй", 45)
        };

        System.out.println("--- Друк інформації про всіх осіб ---");
        for (Person person : people) {
            System.out.println(person.printInfo());
        }
    }
}
class Person {
    protected String surname;
    protected String name;
    protected int age;

    public Person(String surname, String name, int age) {
        this.surname = surname;
        this.name = name;
        this.age = age;
    }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String printInfo() {
        return "Людина " + surname + " " + name + ", вік: " + age;
    }
}
class Student extends Person {
    private String group;
    private String studentID;

    public Student(String surname, String name, int age, String group, String studentID) {
        super(surname, name, age);
        this.group = group;
        this.studentID = studentID;
    }
    public String getGroup() { return group; }
    public void setGroup(String group) { this.group = group; }
    public String getStudentID() { return studentID; }
    public void setStudentID(String studentID) { this.studentID = studentID; }

    @Override
    public String printInfo() {
        return "Студент групи " + group + " " + surname + " " + name +
                ", вік: " + age + ". Номер студентського квитка: " + studentID;
    }
}
class Lecturer extends Person {
    private String department;
    private double salary;

    public Lecturer(String surname, String name, int age, String department, double salary) {
        super(surname, name, age);
        this.department = department;
        this.salary = salary;
    }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String printInfo() {
        return "Викладач кафедри " + department + " " + surname + " " + name +
                ", вік: " + age + ". Зарплата: " + salary;
    }
}