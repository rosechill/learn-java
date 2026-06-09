public class StringPoolDemo {

    public static void main(String[] args) {
        String hello = "hello";
        String hi = "hello";
        String hey = "hey";

        System.out.println(hello == hi);
        System.out.println(hello.hashCode());
        System.out.println(hi.hashCode());
        System.out.println(hey.hashCode());

        System.out.println("--------------------------------");

        String obj = new String("Hello");
        String obj1 = new String("Hello");
        String obj2 = new String("hello");
        System.out.println(obj.hashCode());
        System.out.println(obj1.hashCode());
        System.out.println(obj2.hashCode());
        System.out.println(obj == obj1);
    }
}
