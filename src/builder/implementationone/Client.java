package builder.implementationone;

public class Client {
    public static void main(String[] args){
        UserExamParameters params=new UserExamParameters();
        params.engMarks=29;
        params.name="AAA";
        UserExam userExam =new UserExam(params);
    }
}
