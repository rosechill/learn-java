public class StringComparisonDemo {

    public static void main(String[] args) {
        String str1 = new String("hey");
        String str2 = new String("Hello");
        String str3 = new String("hey");

        // try to compare the string 1 2 3 object is it the same or not
        boolean compare = str1.equals(str2);
        System.out.println(compare);
    }
}
