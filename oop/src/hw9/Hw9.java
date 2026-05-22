package hw9;

import java.text.DecimalFormat;
import java.util.*;

//task1
/*public class Hw9 {
    public static void main(String[] args) {
        Printer<String> printer = new Printer<>("ABC");
        printer.setValue("dkjacjk");
        printer.printValue();
        printer.refresh();
        printer.printValue();
    }
}

class Printer<T>{
    T value;

    public Printer(T value){
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public void printValue(){
        System.out.println("Value is" + value);
    }

    public void refresh(){
        value = null;
    }
} */

//task2
/*public class Hw9{
    public static void main(String[] args) {
        Pair<String,Boolean> pair = new Pair<>("Sen",true);
        pair.setSecond(false);
        if(pair.getSecond().equals(true)){
            System.out.println(pair.toString());
        } else {
            System.out.println("Change the value of second");
        }
    }
}

class Pair<A, B>{
    private A first;
    private B second;

    public Pair(){}
    public Pair(A first,B second){
        this.first = first;
        this.second = second;
    }

    public A getFirst(){
        return first;
    }

    public B getSecond(){
        return second;
    }

    public void setFirst(A first){
        this.first = first;
    }

    public void setSecond(B second){
        this.second = second;
    }

    @Override
    public String toString() {
        return "Pair{" +
                "first=" + first +
                ", second=" + second +
                '}';
    }
} */


//task3
/*public class Hw9 {
    public static void main(String[] args) {
        Box box = new Box<>();
        box.add(4);
        box.add("vsjdn");
        box.add(2.47);
        box.add(true);

        System.out.println(box.getContents());
    }
}

class Box<T>{
    private List<T> contents = new ArrayList<>();

    public Box(){}
    public Box(List<T> contents){
        this.contents =contents;
    }

    public void add(T item){
        contents.add(item);
    }

    public List<T> getContents(){
        return contents;
    }
} */

//task4
public class Hw9 {
    public static void main(String[] args) {
        Random random = new Random();
        StudentList<Student> list = new StudentList<>();

        for (int i=1;i<11;i++){
            list.addStudent(new Student("Student"+i,"LastName"+i,i,Math.round(random.nextDouble(0,5) * 100.0) / 100.0));
        }
        System.out.println(list.getStudents());
        System.out.println(list.getHighestGpaStudent());
        list.swap(0,2);
        System.out.println(list.getStudents());
    }
}

class Student implements Comparable<Student> {
    private String firstName;
    private String lastName;
    private int studentId;
    private double gpa;

    public Student() {}
    public Student(String firstName, String lastName, int studentId, double gpa){
        this.firstName = firstName;
        this.lastName = lastName;
        this.studentId = studentId;
        this.gpa = gpa;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    @Override
    public String toString() {
        return "Student{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", studentId=" + studentId +
                ", gpa=" + gpa +
                '}';
    }

    @Override
    public int compareTo(Student o) {
        if(this.getGpa() < o.getGpa()){
            return -1;
        } else if (this.getGpa() == o.getGpa()) {
            return 0;
        } else {
            return 1;
        }
    }
}

class StudentList<T extends Student>{
    private List<T> students = new ArrayList<>();

    public StudentList(){}
    public StudentList(List<T> students){
        this.students = students;
    }

    public void addStudent(T student){
        students.add(student);
    }

    public void removeStudent(T student){
        students.remove(student);
    }

    public T getHighestGpaStudent(){
        if(students.isEmpty()){
            return null;
        }else {
            return Collections.max(students);
        }
    }
    public List<T> getStudents(){
        return students;
    }

    public void swap(int index1, int index2){
        if (index1 >= 0 && index2 >= 0 && index1 < students.size() && index2 < students.size()) {
            T varable = students.get(index1);
            students.set(index1, students.get(index2));
            students.set(index2, varable);
        } else {
            System.out.println("Один из индексов вне диапазона");
        }
    }
}


