package builder.implementationone;

import java.security.InvalidParameterException;

public class UserExam {
    private int engMarks;
    private int mathsMarks;
    private int sciMarks;
    private String name ;
    public UserExam(UserExamParameters userExamParameters){
        if(userExamParameters.engMarks>100 || userExamParameters.mathsMarks>100 || userExamParameters.sciMarks>100){
            throw new InvalidParameterException("Marks cant be greater than 100");
        }
        if(userExamParameters.name.startsWith("0")){
            throw new InvalidParameterException("Name cant start with 0");
        }
        this.name=userExamParameters.name;
        this.mathsMarks= userExamParameters.mathsMarks;
        this.sciMarks=userExamParameters.sciMarks;
    }

}
