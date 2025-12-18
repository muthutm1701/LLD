package builder.implementationone;

public class UserExam {
    private int engMarks;
    private int mathsMarks;
    private int sciMarks;
    private String name ;
    public UserExam(UserExamParameters userExamParameters){
        this.engMarks=userExamParameters.engMarks;
        this.name=userExamParameters.name;
        this.mathsMarks= userExamParameters.mathsMarks;
        this.sciMarks=userExamParameters.sciMarks;
    }

}
