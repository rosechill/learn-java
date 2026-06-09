public class StringJoinDemo {
    public static void main(String[] args) {
        String result = String.join(" ", "hallo", "world", "java");
        String result1 = String.join(" ", "java is", "fun and", "powerful");

        System.out.println(result + " " + result1);


    }
}
