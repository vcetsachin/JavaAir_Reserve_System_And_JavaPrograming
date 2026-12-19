package MyJavaProject_And_PraticeQuestion.PracticeQuestion.Oops;

public class MainTest {
    public static void main(String[] args){

        DemoEncapsulation e1 = new DemoEncapsulation();
        e1.setPassword("Sachin@1234");
        e1.setUsername("SachinPRathod");
        System.out.println("Username: "+e1.getUsername());
        System.out.println("Password: "+e1.getPassword());
    }
}
