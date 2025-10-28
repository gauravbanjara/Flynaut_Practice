package Singleton;

public enum EnumSinglton {
    INSTANCE;

    public void doSomething() {
        System.out.println("Singleton using Enum");
    }
}
