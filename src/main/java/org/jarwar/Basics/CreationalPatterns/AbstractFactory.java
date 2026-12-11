package org.jarwar.Basics.CreationalPatterns;

public class AbstractFactory {
    public static void main(String[] args) {

        Ecommerce ecommerce = new AmazonEcommerceFactory();
        Cart cart = ecommerce.createCart();
        cart.addItem();
        cart.removeItem();

        Payment payment = ecommerce.createPayment();
        payment.makePayment();
        
    }


    // here, it is a step 1 to create objects of these times. each obj here is an interface, so we can create multiple implementations of these interfaces. so we can create multiple factories to create these objects. this is called "Abstract Factory Design Pattern"
    // definition: Abstract Factory pattern is a creational design pattern that lets you produce families of related objects without specifying their concrete classes.
    public interface Ecommerce{
        Cart createCart();
        Payment createPayment();
    }

    public static class AmazonEcommerceFactory implements Ecommerce{

        @Override
        public Cart createCart() {
            return new AmazonCart();
        }

        @Override
        public Payment createPayment() {
            return new AmazonPayment();
        }
    }

    // this is step 2, these are the types of entities
    public static class FlipkartEcommerceFactory implements Ecommerce{

        @Override
        public Cart createCart() {
            return new FlipkartCart();
        }

        @Override
        public Payment createPayment() {
            return new FlipkartPayment();
        }
    }



    // each task in the step 1 is an interface, so we can create multiple implementations of these interfaces. so we can create multiple factories to create these objects. this is called "Abstract Factory Design Pattern"
    public interface Payment {
        void makePayment();
    }

    // this is the actual concete implementation of the interface Payment, so we can create multiple implementations of this interface. so we can create multiple factories to create these objects. this is called "Abstract Factory Design Pattern"
    public static class AmazonPayment implements Payment{

        @Override
        public void makePayment() {
            System.out.println("Payment made through Amazon");
        }
    }

    public static class FlipkartPayment implements Payment{

        @Override
        public void makePayment() {
            System.out.println("Payment made through Flipkart");
        }
    }

    public interface Cart{
        void addItem();
        void removeItem();
    }

    public static class FlipkartCart implements Cart{

        @Override
        public void addItem() {
            System.out.println("Item added to Flipkart cart");
        }

        @Override
        public void removeItem() {
            System.out.println("Item removed from Flipkart cart");
        }
    }

    public static class AmazonCart implements Cart{

        @Override
        public void addItem() {
            System.out.println("Item added to Amazon cart");
        }

        @Override
        public void removeItem() {
            System.out.println("Item removed from Amazon cart");
        }
    }


}
