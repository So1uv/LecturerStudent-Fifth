<sup>📒 Readme ver 1.0 08.11.2025 02:40<sup/>



# `Лабораторна робота` `№5` `Поліморфізм та висхідне перетворення`

[![ReadMe](https://img.shields.io/badge/ReadMe-018EF5?logo=readme&logoColor=fff)](https://docs.google.com/document/d/19unIe4WaBjPMkZOxbllCGPG0m37LRf8r/edit?usp=drive_link&ouid=110536394177911584125&rtpof=true&sd=true)
[![](https://img.shields.io/badge/-@Soluvent-%23181717?style=round-square&logo=github)](https://github.com/Soluvent)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJIDEA-000000.svg?logo=intellij-idea&logoColor=white)
![Java](https://img.shields.io/badge/Java-C38330?style=flat&logo=openjdk&logoColor=white)
[![Version: 1.0](https://img.shields.io/badge/Version-1.0-blue.svg)](https://github.com/Soluvent/LecturerStudent-Fifth/edit/main/README.md)

## `📝 Завдання `
### Система "Студент-Викладач"
  - [x] Створити клас Person з полями: прізвище, ім'я, вік
  - [x] Створити клас Student (успадкований від Person) з додатковими полями: група, номер студентського квитка
  - [x] Створити клас Lecturer (успадкований від Person) з додатковими полями: кафедра, зарплата
  - [x] Перевизначити метод printInfo() у кожному класі
  - [x] Використати висхідне перетворення для роботи з масивом різних типів осіб
  - [x] Продемонструвати поліморфізм через виклик методів для об'єктів різних типів

## `🧠 Mindmap `
```mermaid
graph LR;
    A[Клас Person]:::task1 --> B[Поля surname, name, age]:::step1
    B --> C[Гетери та сетери]:::step1
    C --> D[Метод printInfo]:::step1
    D --> E[Базовий конструктор]:::step1
    
    classDef task1 fill:#C8E6C9,stroke:#66BB6A,stroke-width:3px,rx:20,ry:20,color:#1B5E20
    classDef step1 fill:#F1F8F4,stroke:#81C784,stroke-width:2px,rx:16,ry:16,color:#2E7D32
```
```mermaid
graph LR;
    A[Клас Student extends Person]:::task2 --> B[Додаткові поля group, studentID]:::step2
    B --> C[Конструктор з super]:::step2
    C --> D[Перевизначення printInfo]:::step2
    D --> E[Гетери та сетери]:::step2
    
    classDef task2 fill:#B3E5FC,stroke:#4FC3F7,stroke-width:3px,rx:20,ry:20,color:#01579B
    classDef step2 fill:#E1F5FE,stroke:#4DD0E1,stroke-width:2px,rx:16,ry:16,color:#0277BD
```
```mermaid
graph LR;
    A[Клас Lecturer extends Person]:::task3 --> B[Додаткові поля department, salary]:::step3
    B --> C[Конструктор з super]:::step3
    C --> D[Перевизначення printInfo]:::step3
    D --> E[Гетери та сетери]:::step3
    
    classDef task3 fill:#A5D6A7,stroke:#4CAF50,stroke-width:3px,rx:20,ry:20,color:#1B5E20
    classDef step3 fill:#F1F8F4,stroke:#66BB6A,stroke-width:2px,rx:16,ry:16,color:#2E7D32
```
```mermaid
graph LR;
    A[Висхідне перетворення]:::task4 --> B[Створення масиву Person]:::step4
    B --> C[Додавання об'єктів Student]:::step4
    C --> D[Додавання об'єктів Lecturer]:::step4
    D --> E[Додавання об'єктів Person]:::step4
    
    classDef task4 fill:#80DEEA,stroke:#26C6DA,stroke-width:3px,rx:20,ry:20,color:#006064
    classDef step4 fill:#E0F7FA,stroke:#4DD0E1,stroke-width:2px,rx:16,ry:16,color:#00838F
```
```mermaid
graph LR;
    A[Поліморфізм]:::task5 --> B[Цикл по масиву Person]:::step5
    B --> C[Виклик printInfo для кожного]:::step5
    C --> D[Динамічне зв'язування методів]:::step5
    D --> E[Різні реалізації для різних типів]:::step5
    
    classDef task5 fill:#FFCCBC,stroke:#FF7043,stroke-width:3px,rx:20,ry:20,color:#BF360C
    classDef step5 fill:#FBE9E7,stroke:#FF8A65,stroke-width:2px,rx:16,ry:16,color:#D84315
```

## `🛠️ Реалізація коду `

### **Клас Person**
> [!NOTE]
> Базовий клас, що представляє загальну інформацію про людину. Містить три основні поля (прізвище, ім'я, вік), конструктор, гетери/сетери та метод `printInfo()` для виведення інформації. Цей клас є основою для успадкування.

<h4 align="wide">

```java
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
```

### **Клас Student**
> [!NOTE]
> Клас студента, успадкований від Person. Додає два специфічні поля: група та номер студентського квитка. Перевизначає метод `printInfo()` для виведення повної інформації про студента у заданому форматі.

<h4 align="wide">

```java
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
```

### **Клас Lecturer**
> [!NOTE]
> Клас викладача, успадкований від Person. Містить інформацію про кафедру та зарплату. Перевизначає метод `printInfo()` для форматованого виведення інформації про викладача, включаючи його кафедру та зарплату.

<h4 align="wide">

```java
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
```

### **Головний клас з демонстрацією поліморфізму**
> [!NOTE]
> Демонстрація висхідного перетворення (upcasting) та поліморфізму. Масив типу `Person[]` містить об'єкти різних типів: Student, Lecturer та Person. При виклику методу `printInfo()` спрацьовує динамічне зв'язування - викликається метод того класу, до якого належить об'єкт.

<h4 align="wide">

```java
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
```

## `🎯 Ключові концепції `

### Поліморфізм
Ключова особливість ООП, яка дозволяє об'єктам різних класів реагувати на один і той самий виклик методу по-різному. У цій лабораторній роботі:
- Всі об'єкти зберігаються у масиві типу `Person[]`
- При виклику `printInfo()` автоматично викликається правильна реалізація методу
- Компілятор не знає фактичний тип об'єкта, але під час виконання викликається потрібний метод

### Висхідне перетворення (Upcasting)
Автоматичне перетворення посилання на об'єкт похідного класу на посилання базового класу:
```java
Person person = new Student("Іванов", "Антон", 21, "АД-241", "KB12345678");
```
- Завжди безпечне
- Відбувається автоматично
- Зберігає доступ лише до методів базового класу

### Пізнє зв'язування (Late Binding)
Механізм, який визначає, який метод викликати, під час виконання програми, а не під час компіляції:
- Працює для всіх не-final методів
- Дозволяє реалізувати поліморфізм
- Використовує фактичний тип об'єкта, а не тип посилання

### Перевизначення методів (@Override)
Створення нової реалізації методу базового класу у похідному класі:
- Метод повинен мати ту ж сигнатуру
- Анотація `@Override` допомагає уникнути помилок
- Забезпечує специфічну поведінку для кожного типу

## `📊 Приклад виводу `

```
--- Друк інформації про всіх осіб ---
Студент групи АД-241 Іванов Антон, вік: 21. Номер студентського квитка: KB12345678
Викладач кафедри Програмної інженерії Петренко Дима, вік: 43. Зарплата: 18000.0
Студент групи АД-241 Сидоренко Анна, вік: 19. Номер студентського квитка: KB87654321
Викладач кафедри Вищої математики Ковальчук Ева, вік: 35. Зарплата: 16500.0
Людина Шевченко Анатолiй, вік: 45
```

## `✨ Переваги такого підходу `

### Гнучкість коду
- Можна додавати нові типи осіб без зміни існуючого коду
- Один метод обробки для всіх типів

### Розширюваність
- Легко додати нові класи (наприклад, Administrator, Guest)
- Кожен клас реалізує свою логіку

### Читабельність
- Чітка ієрархія класів
- Зрозуміла структура успадкування

### Повторне використання коду
- Базовий функціонал визначений один раз у класі Person
- Похідні класи використовують та розширюють цей функціонал
