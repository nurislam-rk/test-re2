package hw7;

import java.util.*;

//task1
/*public class Hw7 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(7);
        list.add(8);
        list.add(3);
        list.add(6);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        for (Integer x:list){
            System.out.print(x + "\t");
        }

        System.out.println();

        Collections.sort(list);
        for (Integer x:list){
            System.out.print(x + "\t");
        }
    }
}*/

//task2
/*public class Hw7 {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        Random random =new Random();
        for (int i=0;i<10;i++ ){
            stack.push(random.nextInt(0,90));
        }

        for (int i=0;i<7;i++ ){
            stack.pop();
        }
        System.out.println(stack.pop());

    }
}*/

//task3
/*public class Hw7 {
    public static void main(String[] args) {
        ArrayList<Player> players = new ArrayList<>();
        players.add(new Player( "Alikhan",45000,21));
        players.add(new Player( "Ali",75000,31));
        players.add(new Player( "Nurislam",550000,18));
        players.add(new Player( "Denis",78000,25));
        players.add(new Player( "Mac",30000,23));

        double prices = 0;
        int ages = 0;
        for (Player x: players){
            prices = prices + x.getPrice();
            ages = ages + x.getAge();
        }
        double avg = prices / 5;
        System.out.println("среднее значение цены всех 10 объектов ="+avg);
        System.out.println("сумму возраста всех игроков в массиве ="+ages);

    }
}

class Player{
    String name;
    double price;
    int age;

    public Player(String name,double price,int age){
        this.name = name;
        this.price = price;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}*/

//task4
public class Hw7 {
    public static void main(String[] args) {
        BankApplication kaspi = new BankApplication("kaspi.kz");
        BankApplication freedom = new BankApplication("freedom.kz");
        BankApplication halyk = new BankApplication("HalykBank");

        for (int i = 1; i <= 10; i++) {
            kaspi.addAccount(new Account(i, "Name" + i, "Surname" + i, Math.random() * 10000));
            freedom.addAccount(new Account(i + 10, "Name" + (i + 10), "Surname" + (i + 10), Math.random() * 10000));
            halyk.addAccount(new Account(i + 20, "Name" + (i + 20), "Surname" + (i + 20), Math.random() * 10000));
        }

        ArrayList<BankApplication> allBanks = new ArrayList<>();

        allBanks.add(kaspi);
        allBanks.add(freedom);
        allBanks.add(halyk);


        System.out.println("avarage balance of kaspi bank = " + kaspi.getAverageBalance());
        System.out.println("avarage balance of freedom bank = " + freedom.getAverageBalance());
        System.out.println("avarage balance of halykBank bank = " + halyk.getAverageBalance());


        Collections.sort(allBanks);

        for (BankApplication x:allBanks){
            System.out.println(x);
        }

    }
}

class Account {
    int id;
    String name;
    String surname;
    double balance;

    public Account(int id ,String name,String surname,double balance){
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.balance = balance;
    }

    public Account(){}

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "balance=" + balance +
                ", id=" + id +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                '}';
    }
}
class BankApplication implements Comparable<BankApplication> {
    String name;
    ArrayList<Account> accounts = new ArrayList<>();

    public BankApplication(String name){
        this.name = name;
    }


    public void addAccount(Account a){
        accounts.add(a);
    }

    public void removeAccount(int i){
        if (i >= 0 && i < accounts.size()) {
            accounts.remove(i);
        }
    }

    public Account getMaxAccount(){
        Account a = new Account();
        double b =0;
        for(Account x:accounts){
            if(b < x.getBalance()){
                a = x;
                b=x.getBalance();
            }
        }
        return a;
    }

    public double getAverageBalance() {
        double balances = 0;
        int a = 0;
        for(Account x:accounts){
            balances = balances + x.getBalance();
            a++;
        }
        return balances / a;
    }

    public double getTotalBalance(){
        double balances = 0;
        for(Account x:accounts) {
            balances = balances + x.getBalance();
        }
        return balances;
    }

    public int totalAccounts(){
        return accounts.size();
    }

    public String getBankData(){
        return "имя банка -"+name+" { Accounts: "+totalAccounts()+"} {Total Balance: "+getTotalBalance()+"} {AverageBalance: "+getAverageBalance()+"}";
    }

    @Override
    public String toString() {
        return "BankApplication{" +
                "accounts=" + accounts +
                ", name='" + name + '\'' +
                '}';
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(ArrayList<Account> accounts) {
        this.accounts = accounts;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public int compareTo(BankApplication o) {
        if (this.getAverageBalance() > o.getAverageBalance()) {
            return -1;
        } else if (this.getAverageBalance() == o.getAverageBalance()) {
            return 0;
        } else {
            return 1;
        }
    }
}

