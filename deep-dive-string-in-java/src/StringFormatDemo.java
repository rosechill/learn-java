public class StringFormatDemo {

    public static void main(String[] args) {
        String message = "Hello, %s ! You have %d messages";
        String msgForMadan = String.format(message, "Madan", 3);
        String msgForSannvi = String.format(message, "Saanvi", 6);
        System.out.println(msgForMadan);

        String message1 = "The price is $%.2f";
        String price1 = String.format(message1, 5.55);
        System.out.println(price1);

        String message2 = "The number is %d";
        String number1 = String.format(message2, 5);
        String number2 = String.format(message2, 15);
        System.out.println(number1);
        System.out.println(number2);

        String message3 = "My name is %3%s, I am %2%d years old, and I live in %1%s";
        String result = String.format(message3, "Newyork", 25, "Nitin");
        System.out.println(result);
    }
}
