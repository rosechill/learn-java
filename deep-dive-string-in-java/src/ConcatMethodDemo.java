public class ConcatMethodDemo {

    public static void main(String[] args) {
        String hello = "Hello";
        hello = hello + " " + "World";
        System.out.println(hello);

        String hello1 = "Hello";
        hello1 = hello1.concat(" ").concat("World").concat("aduh");
        System.out.println(hello1);

        String emptyString = "";
        String nullString = null;

        String greeting = "Hello";
        String name = "Alex";
        String message = "Welcome to elite java club!";
        String personalizedMessage = greeting.concat(",").concat(name).concat(".").concat(message);
        System.out.println(personalizedMessage);
    }
}
