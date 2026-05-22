public class hw1 {
    public static void main(String[] args){
        Person1 Timur = new Person1("Timur","Yeslamgaliev",33,72,"Male","Kazakhstan");
        System.out.println(Timur.toString());
    }
}

class Person1{
    private String name;
    private String surname;
    private int age;
    private int weight;
    private String gender;
    private String citizenship;

    public Person1(String name, String surname, int age, int weight, String gender , String citizenship) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.gender = gender;
        this.weight = weight;
        this.citizenship = citizenship;
    }

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCitizenship() {
        return citizenship;
    }

    public void setCitizenship(String citizenship) {
        this.citizenship = citizenship;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Person1{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", weight=" + weight +
                ", gender='" + gender + '\'' +
                ", citizenship='" + citizenship + '\'' +
                '}';
    }
}
/*public class hw1 {
    public static void main(String[] args) {
        Account Timur = new Account(7,120000,14);
        Timur.deposit(45);
        System.out.println(Timur.getBalance());
    }
}
class Account{
    private int id;
    private double balance;
    private double annualInterestRate;;

    public Account(){}

    public Account(int id,double balance,double annualInterestRate){
        this.id = id;
        this.balance = balance;
        this.annualInterestRate = annualInterestRate;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getMonthlytInterestRate(){
        return this.annualInterestRate / 12;
    }

    public double getMonthlyInterest(){
        return this.balance * (getMonthlytInterestRate() / 100);
    }

    public void withdraw(double amount){
        this.balance = this.balance - amount;
    }

    public void deposit(double amount){
        this.balance = this.balance + amount;
    }
}     */
/*public class hw1 {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(5,4);
        System.out.println(rectangle.getArea());

        System.out.println(rectangle.getPerimeter());
    }
}
class Rectangle{
    private double width;
    private double heigth;

    public Rectangle(double width,double heigth){
        this.width = width;
        this.heigth = heigth;
    }

    public Rectangle(){}

    public double getArea(){
        return this.width * this.heigth;
    }

    public double getPerimeter(){
        return 2 * (this.width + this.heigth);
    }
}    */





