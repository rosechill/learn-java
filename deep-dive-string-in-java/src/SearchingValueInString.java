public class SearchingValueInString {
    public static void main(String[] args) {

        String originalString = "Hello, world";
        int index = originalString.indexOf(" world");

        System.out.println(index);

        boolean isContains = originalString.contains("world!");
        System.out.println(isContains);

        boolean isMatched = originalString.matches(".*world.*");
        System.out.println(isMatched);
    }
}
