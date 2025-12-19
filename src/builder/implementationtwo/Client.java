package builder.implementationtwo;

import builder.implementationone.UserExamParameters;

public class Client {
    public static void main(String[] args){
        UserExamParameters params=new UserExamParameters();
        params.engMarks=29;
        params.name="AAA";
        try{
        UserExam.UserExamBuilder userExamBuilder=UserExam.getBuilder();
        userExamBuilder.setName("Muthu");
        userExamBuilder.setEngMarks(90);
        userExamBuilder.setSciMarks(100);
        userExamBuilder.build();
        }
        catch(Exception exp){
            System.out.println("some params are wrong ");
        }
    }
}
