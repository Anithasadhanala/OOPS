package org.jarwar.Basics.StructuralPatterns;

public class Adapter {
    public static void main(String[] args) {
        // Create an instance of the Adaptee class



        
    }


    interface plugIn {
        void charge();
    }


    public static class PlugInAdapter implements plugIn {
        private final Adaptee adaptee;

        public PlugInAdapter(Adaptee adaptee) {
            this.adaptee = adaptee;
        }

        @Override
        public void charge() {
            adaptee.chargeWithAdapter();
        }
    }


    public static class IndianPlug implements plugIn {
        @Override
        public void charge() {
            System.out.println("Charging with Indian Plug");
        }
    }


    public static class UsPlug {
        @Override
        public void chargeToDevice() {
            System.out.println("Charging with US Plug");
        }
    }

    public static class UsPlugAdapter implements plugIn {
        private final UsPlug usPlug;

        public UsPlugAdapter(UsPlug usPlug) {
            this.usPlug = usPlug;
        }

        @Override
        public void charge() {
            usPlug.chargeToDevice();
        }
    }


}
