package builder.implementationthree;

import builder.implementationone.UserExamParameters;

public class Client {
    public static void main(String[] args){
        UserExamParameters params=new UserExamParameters();
        params.engMarks=29;
        params.name="AAA";
        try{
        UserExam.UserExamBuilder userExamBuilder= UserExam.getBuilder().setMathsMarks(10).setSciMarks(20).setName("muthu");

        }
        catch(Exception exp){
            System.out.println("some params are wrong ");
        }
    }
}
