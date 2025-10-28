package Singleton;

public class BasicSingleton {
    private static BasicSingleton instance;

    public BasicSingleton() {
    }
    private static BasicSingleton getInstance(){
        if (instance == null){
            instance = new BasicSingleton();
        }
        return instance;
    }
}
