public class SplittingString {
    public static void main(String[] args) {
        String fruits = "apple, orange, banana, grape";

        String[] fruitArray = fruits.split(".");

        for(String fruit : fruitArray) {
            System.out.println(fruit);
        }
    }
}
