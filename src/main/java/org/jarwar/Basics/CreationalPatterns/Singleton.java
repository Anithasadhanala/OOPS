



// Creational Design Pattern: Singleton
// definition: Singleton pattern is a design pattern that restricts the instantiation of a class to one object. This is useful when exactly one object is needed to coordinate actions across the system.


class Singleton {

    // step 1, make the constructor private so that this class cannot be instantiated
    private static Singleton instance;
    private String k;

    private Singleton() {
        k = "password";
    }

    // call this method to create instance of Singleton class
    public static Singleton getInstanceLazyIniSingleton() {

        // we are creating the thread only when we need to, this is called "lazy initialization*************" 
        if (instance == null) {

            // thread safe
            // synchronized block to remove overhead (multiple threads can access this block at the same time)
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    // eager initialization**********
    // this is also called only once but the instance is created at the time of class loading, this is called "eager initialization*************"
    // used when object is lightweight and we are sure that it will be used in the application
    private static final Singleton eagerInstance = new Singleton();

    public static Singleton getInstanceEagerIniSingleton() {
        return eagerInstance;
    }


}