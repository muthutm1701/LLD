package singleton.implementationthree;

public class Database {
    private static Database instance =null;
    private Database(){}
    public static  Database getInstance(){      // not thread safe ....sun
        if(instance==null){
            synchronized (Database.class){

            }
        }
        return instance;
    }
}
