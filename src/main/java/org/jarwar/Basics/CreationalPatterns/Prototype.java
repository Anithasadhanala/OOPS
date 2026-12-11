package org.jarwar.Basics.CreationalPatterns;

public class Prototype {
    public static void main(String[] args) {
        PrototypeInterface employee1 = new Employee("John Doe", 30);
        PrototypeInterface employee2 = employee1.clone();
        System.out.println(employee2.toString());
    }       


    // interface for the prototype pattern, so that every class that implements it can be cloned or object duplication would be possible
    interface PrototypeInterface {
        PrototypeInterface clone();
    }

    static class Employee implements PrototypeInterface {
        private String name;
        private int age;

        public Employee(String name, int age) {
            this.name = name;
            this.age = age;
        }

        // ******** if the clone of static variables then, you need to handle them separately as they are shared across all instances
        // those variables would also come but if hte anywhere modified then it would reflect in all the instances of the class, so if you want to clone them then you need to handle them separately
        @Override
        public PrototypeInterface clone() {
            return new Employee(this.name, this.age);
        }

        @Override
        public String toString() {
            return "Employee{name='" + name + "', age=" + age + "}";
        }
    }
}
