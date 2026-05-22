package hw3;

import java.util.Arrays;
import java.util.Scanner;

public class hw3 {
    public static void main(String[] args) {
        User Denis = new User(1, "denisovv@mail.ru", "1412", "Denis", "Ligay");
        User David = new User(2, "davidovv@mail.ru", "4546", "David", "Yakubov");
        User Bekarys = new User(3, "beksrysss@mail.ru", "7879", "Bekarys", "Zaulanbai");

        User denis1 = new Staff(4, "denisovv@mail.ru", "1412", "Denis", "Ligay", 450000);
        User david1 = new Staff(5, "davidovv@mail.ru", "4546", "David", "Yakubov", 78000);
        User bekarys1 = new Staff(6, "beksrysss@mail.ru", "7879", "Bekarys", "Zaulanbai", 85621 );

        User denis2 = new Student(7, "denisovv@mail.ru", "1412", "Denis", "Ligay", 3.9);
        User david2 = new Student(8, "davidovv@mail.ru", "4546", "David", "Yakubov", 3.5 );
        User bekarys2 = new Student(9, "beksrysss@mail.ru", "7879", "Bekarys", "Zaulanbai", 2.9);

        denis1.addSubjects("biology");
        david1.addSubjects("chemistry");
        bekarys1.addSubjects("math");
        denis2.addCourses("2");
        david2.addCourses("7");
        bekarys2.addCourses("1");
        denis1.show();
        david1.show();
        bekarys1.show();
        denis2.show();
        david2.show();
        bekarys2.show();

        User[] users = new User[15];
        users[0] = Denis;
        users[1] = David;
        users[2] = Bekarys;
        users[3] = denis1;
        users[5] = david1;
        users[6] = bekarys1;
        users[7] = denis2;
        users[8] = david2;
        users[9] = bekarys2;
        Menu menu = new Menu(users);

    }
}

    class User {
        protected int id;
        protected String login;
        protected String password;
        protected String name;
        protected String surname;

        public User(int id, String login, String password, String name, String surname) {
            this.id = id;
            this.login = login;
            this.password = password;
            this.name = name;
            this.surname = surname;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getLogin() {
            return login;
        }

        public void setLogin(String login) {
            this.login = login;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getSurname() {
            return surname;
        }

        public void setSurname(String surname) {
            this.surname = surname;
        }

        @Override
        public String toString() {
            return "User{" +
                    "id=" + id +
                    ", login='" + login + '\'' +
                    ", password='" + password + '\'' +
                    ", name='" + name + '\'' +
                    ", surname='" + surname + '\'' +
                    '}';
        }

        public void addSubjects(String subject){

        }
        public void addCourses(String course){

        }
        public void show(){

        }
    }

    class Staff extends User {
        private double salary;
        private String subjects[] = new String[100];
        protected int indexOfSubjects = 0;

        public Staff(int id, String login, String password, String name, String surname, double salary) {
            super(id, login, password, name, surname);
            this.salary = salary;
        }

        public int getIndexOfSubjects() {
            return indexOfSubjects;
        }

        public void setIndexOfSubjects(int indexOfSubjects) {
            this.indexOfSubjects = indexOfSubjects;
        }

        public double getSalary() {
            return salary;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }

        @Override
        public String toString() {
            return "Staff{" +
                    ", salary=" + salary +
                    ", id=" + id +
                    ", login='" + login + '\'' +
                    ", name='" + name + '\'' +
                    ", password='" + password + '\'' +
                    ", surname='" + surname + '\'' +
                    '}';
        }

        public void addSubjects(String subject) {
           subjects[indexOfSubjects] = subject;
           indexOfSubjects++;
        }

        public void show() {
            for(int i = 0;i<indexOfSubjects;i++){
                System.out.println(subjects[i]);
            }
        }
    }

    class Student extends User {
        private double gpa;
        public String courses[] = new String[100];
        private int indexOfCourses = 0;

        public Student(int id, String login, String password, String name, String surname, double gpa) {
            super(id, login, password, name, surname);
            this.gpa = gpa;

        }

        public double getGpa() {
            return gpa;
        }

        public void setGpa(double gpa) {
            this.gpa = gpa;
        }

        public int getIndexOfCourses() {
            return indexOfCourses;
        }

        public void setIndexOfCourses(int indexOfCourses) {
            this.indexOfCourses = indexOfCourses;
        }

        @Override
        public String toString() {
            return "Student{" +
                    ", gpa=" + gpa +
                    ", id=" + id +
                    ", login='" + login + '\'' +
                    ", name='" + name + '\'' +
                    ", password='" + password + '\'' +
                    ", surname='" + surname + '\'' +
                    '}';
        }

        public void addCourses(String course) {
            courses[indexOfCourses] = course;
            indexOfCourses++;
        }

        public void show() {
            for (int i = 0;i<indexOfCourses;i++){
                System.out.println(courses[i]);
            }
        }
    }
    class Menu {
        public Menu(User[] users) {
            Scanner scanner = new Scanner(System.in);
            int count = 0;

            while (true) {
                System.out.println("PRESS [1] ADD USER");
                System.out.println("PRESS [2] TO LIST USERS");
                System.out.println("PRESS [0] TO EXIT");
                int a = scanner.nextInt();
                if (a == 1) {
                    System.out.println("PRESS [1] TO ADD STUDENT");
                    System.out.println("PRESS [2] TO ADD STAFF");
                    int b = scanner.nextInt();
                    if (b == 1) {
                        count++;
                        System.out.println("Введите ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Введите логин: ");
                        String login = scanner.nextLine();
                        System.out.println("Введите пароль: ");
                        String password = scanner.nextLine();
                        System.out.println("Введите имя: ");
                        String name = scanner.nextLine();
                        System.out.println("Введите фамилию: ");
                        String surname = scanner.nextLine();
                        System.out.println("Введите GPA: ");
                        double gpa = scanner.nextDouble();
                        users[9 + count] = new Student(id, login, password, name, surname, gpa);

                    }
                    if (b == 2) {
                        count++;
                        System.out.println("Введите ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Введите логин: ");
                        String login = scanner.nextLine();
                        System.out.println("Введите пароль: ");
                        String password = scanner.nextLine();
                        System.out.println("Введите имя: ");
                        String name = scanner.nextLine();
                        System.out.println("Введите фамилию: ");
                        String surname = scanner.nextLine();
                        System.out.println("Введите зарплату: ");
                        double salary = scanner.nextDouble();
                        users[9 + count] = new Staff(id, login, password, name, surname, salary);
                    }
                }
                if (a == 2) {
                    System.out.println("PRESS [1] TO LIST STUDENTS");
                    System.out.println("PRESS [2] TO LIST STAFF");
                    int c = scanner.nextInt();
                    if (c == 1) {
                        for (User user : users) {
                            if (user instanceof Student) {
                                System.out.println(user);
                            }
                        }
                    }
                    if (c == 2) {
                        for (User user : users) {
                            if (user instanceof Staff) {
                                System.out.println(user);
                            }
                        }
                    }
                }
                if (a == 0) {
                    break;
                }
            }
        }
    }








