package hw5;

import java.util.Arrays;
import java.util.Comparator;

public class Hw5 {
    public static void main(String[] args) {
        Users[] users = {new Users("David","Ligay"),new Users("Messi","Western"),
        new Users("User","Userov"),new Users("Adil","Ben"),
        new Users("Ben","Afflek"),new Users("Tommy","Vasily")};
        UserBeanImp imp = new UserBeanImp(users);
        imp.getAllUsers();
        imp.getUsersByName("David");

        System.out.println("\n"+"\n");


        Staff staff1 = new Staff(1,"David","Ligay",25000);
        Staff staff2 = new Staff(2,"Messi","Western",35000);
        Staff staff3 = new Staff(3,"Adil","Ben",74000);

        HRManagers hrManagers1 = new HRManagers(4,"User Userov",560000);
        HRManagers hrManagers2 = new HRManagers(5,"Ben Afflek",5780000);
        HRManagers hrManagers3 = new HRManagers(6,"Tommy Vasily",950000);

        Programmers programmer1 = new Programmers(7,"qwerty1",65654,36,1);
        Programmers programmer2 = new Programmers(8,"qwerty2",65562,26,2);
        Programmers programmer3 = new Programmers(9,"qwerty3",78554,11,1.5);

        Workers[] workers = {hrManagers1, hrManagers2,hrManagers3,staff1,staff2,staff3,programmer1,programmer2,programmer3};

        Arrays.sort(workers, new Comparator<Workers>() {
            @Override
            public int compare(Workers o1, Workers o2) {
                return o2.getSalary() - o1.getSalary();
            }
        });
        for (Workers x:workers){
            System.out.println(x);
        }
        System.out.println("\n");
        System.out.println(workers[0]+" данные работнику с самщй высокой зарплатлой");
    }
}
class Users{
    String name;
    String surname;

    public Users(String name,String surname){
        this.name = name;
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    @Override
    public String toString() {
        return "Users{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                '}';
    }
}
class UserBeanImp implements UserBean {
    Users[] users;

    public UserBeanImp(Users[] users){
        this.users =users;
    }

    @Override
    public void getAllUsers() {
        for (Users x:users){
            System.out.println(x);
        }
    }

    @Override
    public void getUsersByName(String name) {
        for (Users x:users){
            if (name.matches(x.getName())){
                System.out.println(x);
            }
        }
    }

    @Override
    public void getUsersBySurname(String surname) {
        for (Users x:users){
            if (surname.matches(x.getSurname())){
                System.out.println(x);
            }
        }
    }
}

class Staff implements Workers{
    int id;
    String name;
    String surname;
    int salary;

    public Staff(int id,String name,String surname,int salary){
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.salary =salary;
    }

    @Override
    public String getWorkerData() {
        return toString();
    }

    @Override
    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Staff{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", salary=" + salary +
                '}';
    }
}
class HRManagers implements Workers{
    int id;
    String fullName;
    int salary;

    public HRManagers(int id,String fullName,int salary){
        this.id = id;
        this.fullName = fullName;
        this.salary = salary;
    }

    @Override
    public java.lang.String getWorkerData() {
        return toString();
    }

    @Override
    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "HRManagers{" +
                "fullName='" + fullName + '\'' +
                ", id=" + id +
                ", salary=" + salary +
                '}';
    }

}
class Programmers implements Workers{
    int id;
    String nickname;
    int salary;
    int bonusSalary;
    double KPIValue;

    public Programmers(int id,String nickname,int salary,int bonusSalary,double KPIValue){
        this.id = id;
        this.nickname = nickname;
        this.salary = salary;
        this.bonusSalary = bonusSalary;
        this.KPIValue = KPIValue;
    }

    @Override
    public String getWorkerData() {
        return toString();
    }

    @Override
    public int getSalary() {
        return (int) (salary+KPIValue*bonusSalary);
    }

    @Override
    public String toString() {
        return "Programmers{" +
                "bonusSalary=" + bonusSalary +
                ", id=" + id +
                ", nickname='" + nickname + '\'' +
                ", salary=" + salary +
                ", KPIValue=" + KPIValue +
                '}';
    }

}


