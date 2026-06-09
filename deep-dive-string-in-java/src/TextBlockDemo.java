public class TextBlockDemo {
    public static void main(String[] args) {
        String htmlCode = "<html>\n" +
                "<body>\n" +
                "<p>Hello World</p>\n" +
                "</body>\n";

        System.out.println(htmlCode);

        String textBlock = """
                asdasd
                asdasd
                asdasd
                asdasd
                aaaasdasd
                asdasadfg
                """;

        System.out.println(textBlock);
    }
}
