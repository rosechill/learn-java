package pzn.classes;

public class StringApp {
    public static void main(String[] args) {
        String name = "Eko Kurniawan Khannedy";
        String nameLowercase = name.toLowerCase();
        String nameUppercase = name.toUpperCase();

        System.out.println(name);
        System.out.println(nameLowercase);
        System.out.println(nameUppercase);
        System.out.println(name.length());
        System.out.println(name.startsWith("Eko"));
        System.out.println(name.endsWith("Khannedy"));

        String[] names = name.split(" ");
        System.out.println(names);
        for(var value: names){
            System.out.println(value);
        }

        System.out.println(name.charAt(5));

        char[] chars = name.toCharArray();
        for(var value: chars) {
//            System.out.println(value);
            if(value == 'a') {
                System.out.println("Found an A in herw");
            }
        }
    }
}
