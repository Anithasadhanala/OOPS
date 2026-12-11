package org.jarwar.Basics.CreationalPatterns;

public class Builder {
    public static void main(String[] args) {
        DatabaseConfiguration config = new DatabaseConfiguration.DataBaseBuilder("admin", "password")
                .setHost("localhost")
                .setPort(5432)
                .build(); // **************if we call this build method only the actual object will be created. like this states that object is created.
    }

    static class DatabaseConfiguration {
        private String host;
        private int port;
        private String username;
        private String password;

        // Private constructor to enforce the use of the builder
        // ****** see here, that param is taken from the builder class, as in that builder class build() method is the place where the object is created an return type is that class.
        private DatabaseConfiguration(DataBaseBuilder builder) {
            this.host = builder.host;
            this.port = builder.port;
            this.username = builder.username;
            this.password = builder.password;
        }


        // Getters for the fields (optional) but we would only focus on the setters methods, because our main goal is to create objects not get objects.
        public String getHost() {
            return host;
        }

        // ****** this class shoucl be static because we are not using any instance members of the outer class, so we can use static inner class. if we use non-static inner class, then we need to create instance of outer class to create instance of inner class.
        // this should be inner classfor building the object of outer class, so we can use static inner class. if we use non-static inner class, then we need to create instance of outer class to create instance of inner class.
        static class DataBaseBuilder{
            

            // all instance variables comes here but not the static var
            private String host;
            private int port;
            private String username;
            private String password;

            // **** HERE only the required params are taken in the constructor, because these are the required params to create the object of outer class. so we can take these params in the constructor of inner class.
            // **** here we are not taking the optional params in the constructor, because these are optional params to create the object of outer class. so we can take these params in the setter methods of inner class.
            public DataBaseBuilder(String username, String password) {
                this.username = username;
                this.password = password;
            }

            // these kind of setter methods are used if th
            public DataBaseBuilder setHost(String host) {
                this.host = host;
                return this;
            }

            public DataBaseBuilder setPort(int port) {
                this.port = port;
                return this;
            }

            // this is the actual build method which will create the object of DatabaseConfiguration class.
            public DatabaseConfiguration build() {

                // **** here is where the actual object of outer class is created and returned, so we can use this method to create the object of outer class.
                return new DatabaseConfiguration(this);
            }
        }

    }
}
