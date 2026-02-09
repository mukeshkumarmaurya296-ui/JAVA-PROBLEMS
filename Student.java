class Student {
    String name;
    int age;
    char grade;

    Student() {
        this("Unknown", 0, 'N');
    }

    Student(String name, int age) {
        this(name, age, 'N');
    }

    Student(String name, int age, char grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
}