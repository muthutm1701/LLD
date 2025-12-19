package builder.implementationtwo;
//
//import java.security.InvalidParameterException;
//
//public class UserExamBuilder {
//    private int engMarks;
//    private int mathsMarks;
//    private int sciMarks;
//    private String name ;
//
//    public void setEngMarks(int engMarks) {
//        this.engMarks = engMarks;
//    }
//
//    public void setMathsMarks(int mathsMarks) {
//        this.mathsMarks = mathsMarks;
//    }
//
//    public void setSciMarks(int sciMarks) {
//        this.sciMarks = sciMarks;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//    public UserExam build(){
//        if(engMarks>100 || mathsMarks>100 ||sciMarks>100){
//            throw new InvalidParameterException("Marks cant be greater than 100");
//        }
//        if(name.startsWith("0")){
//            throw new InvalidParameterException("Name cant start with 0");
//        }
//    UserExam userExam=new UserExam();}
//}
