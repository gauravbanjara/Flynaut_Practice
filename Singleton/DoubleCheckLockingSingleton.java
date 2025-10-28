package Singleton;

public class DoubleCheckLockingSingleton {
    private static volatile DoubleCheckLockingSingleton instance;

    public DoubleCheckLockingSingleton() {
    }

    private static DoubleCheckLockingSingleton getInstance(){
        if (instance == null){
            synchronized (DoubleCheckLockingSingleton.class){
                if (instance == null){
                    instance = new DoubleCheckLockingSingleton();
                }
            }
        }
        return instance;
    }
}
