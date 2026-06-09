class PolymorphismApp {
    public static void main(String[] args) {
        Employee employee = new Employee("bagas");
        employee.sayHello("adit");

        employee = new Manager("bagas Manager");
        employee.sayHello("hi bagas manager");

        employee = new VicePrecident("bagas Manager");
        employee.sayHello("hi bagas vice precident");

        Manager managerPerson = new Manager("Bagas");
        managerPerson.sayHello("asdasd");

        sayHello(new Employee("budii employe"));
        sayHello(new Manager("budii mangager"));
        sayHello(new VicePrecident("budii vp"));
    }

    static void sayHello(Employee employee) {
        if (employee instanceof VicePrecident) {
            VicePrecident vicePrecident = (VicePrecident) employee;
            System.out.println("haloo bawah VP " + vicePrecident.name);
        } else if (employee instanceof Manager) {
            Manager manager = (Manager) employee;
            System.out.println("Haloo bawah manager " + manager.name);
        } else {
            System.out.println("Haloo bawah employe " + employee.name);
        }
    }
}
