package builder.implementationthree;

import java.security.InvalidParameterException;

public class UserExam {
    private int engMarks;
    private int mathsMarks;
    private int sciMarks;
    private String name ;
    private UserExam(){
      
    }
    public static UserExamBuilder getBuilder(){
        return new UserExamBuilder();
    }
    public static class UserExamBuilder {
        private int engMarks;
        private int mathsMarks;
        private int sciMarks;
        private String name ;

        public UserExamBuilder setEngMarks(int engMarks) {
            this.engMarks = engMarks;
            return this;
        }

        public UserExamBuilder setMathsMarks(int mathsMarks) {
            this.mathsMarks = mathsMarks;
            return this;
        }

        public UserExamBuilder setSciMarks(int sciMarks) {
            this.sciMarks = sciMarks;
            return this;
        }

        public UserExamBuilder setName(String name) {
            this.name = name;
            return this;
        }
        public UserExam build(){
            // validate the attribute
            if(engMarks>100 || mathsMarks>100 ||sciMarks>100){
                throw new InvalidParameterException("Marks cant be greater than 100");
            }
            if(name.startsWith("0")){
                throw new InvalidParameterException("Name cant start with 0");
            }
            //creating new object
            UserExam userExam=new UserExam();
            userExam.engMarks=this.engMarks;
            userExam.mathsMarks=this.mathsMarks;
            userExam.sciMarks=this.sciMarks;
            userExam.name=this.name;
            return userExam;
        }
    }

}
