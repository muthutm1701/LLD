package basics.polymorphism.overloading;

public class A {
    public void print(){ // signature of the method is print()
        System.out.println("Hello world");

    }
    public void print(String name){ // signature of the method is print(String)
        System.out.println("Hello"+ name);
    }
//    public String print(String name){
//        System.out.println("Hello"+ name);
//    }    It ain't possible as signature is same for this and above
}
// OVERLOADING HAPPENS WHEN SAME NAME BUT DIFF SIGNATURE
//RETURN TYPE ISN'T A PART OF OVERLOADING