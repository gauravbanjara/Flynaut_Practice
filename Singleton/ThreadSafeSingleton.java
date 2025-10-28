package Singleton;

public class ThreadSafeSingleton {
    private static BasicSingleton instance;

    public ThreadSafeSingleton() {
    }
    private static synchronized BasicSingleton getInstance(){
        if (instance == null){
            instance = new BasicSingleton();
        }
        return instance;
    }
}
