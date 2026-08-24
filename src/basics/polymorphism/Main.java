package basics.polymorphism;
import java.util.List;

public class Main {
    public static void changePasswordOfAllUsers(List<User> users){
        for(User user:users){
            user.changeEmail();
            if (user instanceof Student){
                System.out.println("I am a student");
                Student student=(Student) user; //type casting --> both student and user point to the same object
                // as they point to the same object --> if u change in user it will change in student too
                student.changeBatch();
            }
            // RUN TIME DOES KNOW ABOUT EXACT DATA TYPE
            //Polymorphism - referring a object of child class with parent class

        }
    }
    public static void main(String[] args) {
        User user = new Student();
        User user1=new TA();
        User user2 =new Mentor();
        User user3=new User();
        List<User> users=List.of(user1,user2,user3,new Student(),new Mentor());
        //WE CAN PASS ANY SUBCLASS OF USER

    }
}
