public class AssignmentOperatorDemo {

    public static void main(String[] args) {
        int num1, num2, num3, num4, num5;

        num1 = 15;
        num2 = 12;
        num3 = 14;
        num4 = num3;
        num5 = num4;

        double dNum1 = 3.14;
        double dNum2 = 4.48;
        dNum1 = dNum2;
        System.out.println(dNum1);
        dNum2 = 6.58;
        System.out.println(dNum1);

        Person person1 = new Person("Madan");
        Person person2 = new Person("Saanvi");

        person1 = person2;
        System.out.println(person1.name);
        person2.name = "SANNCVI";
        System.out.println(person1.name);
        person1.name = "john";
        System.out.println(person2.name);
    }
}
