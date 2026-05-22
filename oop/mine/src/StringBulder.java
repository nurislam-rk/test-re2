public class StringBulder {
    public static void main(String[] args) {
        StringBulder bulder = new StringBulder();
        StringBuffer buffer = new StringBuffer();


        buffer.append("jkh");
        buffer.deleteCharAt(1);
        System.out.println(buffer);

    }
}
