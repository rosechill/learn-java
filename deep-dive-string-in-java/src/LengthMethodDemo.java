public class LengthMethodDemo {

    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "World";
        String combined = str1+ " " +str2;

        int length1= str1.length();
        int length2 = str2.length();
        int length3 = combined.length();

        System.out.println(length1);
        System.out.println(length2);
        System.out.println(length3);
    }
}
