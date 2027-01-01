public class MemoryTraceDemo {
    static class Address {
        String city;

        Address(String city) {
            this.city = city;
        }
    }

    static class Student {
        String name;
        Address address;

        Student(String name, Address address) {
            this.name = name;
            this.address = address;
        }
    }

    public static void main(String[] args) {
        Address sharedAddress = new Address("Pune");
        Student first = new Student("Asha", sharedAddress);
        Student second = new Student("Ravi", sharedAddress);
        int studentCount = 2;

        System.out.println(first.name + " lives in " + first.address.city);
        System.out.println(second.name + " lives in " + second.address.city);
        System.out.println("Student count: " + studentCount);
        System.out.println("Both students share the same Address object: "
                + (first.address == second.address));
    }
}
