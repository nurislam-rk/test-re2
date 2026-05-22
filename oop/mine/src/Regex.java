public class Regex {
    public static void main(String[] args) {
        String a = "J??a";

        if(a.equals("Java")){
            System.out.println("equal");
        }else {
            System.out.println("not equal");
        }

        if(a.matches("J..a")){ //любая цифра или буква
            System.out.println("yes");
        } else {
            System.out.println("not");
        }

        if(a.matches("J[a-z][a-zA-Z]a")){ // диапзон
            System.out.println("yes");
        } else {
            System.out.println("not");
        }

        if(a.matches("J[a-z&&[^b]][a-zA-Z]a")){ // диапзон но ( [^b] = кроме b)
            System.out.println("yes");
        } else {
            System.out.println("not");
        }

        String b = "rehJavathrs";

        if(b.matches(".{0,}Java.{0,}")){ // . это любая чифра или буква , {0,} это количество от 0 до бесконечности
            System.out.println("yes");
        } else {
            System.out.println("not");
        }

        String c = "Java";

        if(c.matches("J(a|b)v(a|er|jh)")){ // или
            System.out.println("yes");
        } else {
            System.out.println("not");
        }

        String d = "javajodfsjglkdjPython";

        if(d.matches("^java.{0,}Python$")){ // ^ с этого должно начинаться ,$ с этого должно заканчиваться
            System.out.println("yes");
        } else {
            System.out.println("not");
        }

    }
}
