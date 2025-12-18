package singleton.implementationtwo;

public class Database {
    private static Database instance =new Database();   //eager initialization
    private Database(){}
    public static  Database getInstance(){
        return instance;
    }
}
