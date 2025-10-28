package Singleton;

public class BillPughSingleton {
    private BillPughSingleton() {}

    private static class Singleton{
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    public static BillPughSingleton getInstance(){
        return Singleton.INSTANCE;
    }
}
