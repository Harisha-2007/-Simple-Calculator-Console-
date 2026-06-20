import java.util.*;
public class calulator{
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        int add;
        int sub;
        int mul;
        int div;
        System.out.println("Enter the two numbers : ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Enter the Operation addition,subtraction,multiplication,division : ");
        String operation=sc.next();
        switch(operation){
            case "addition":
                add=a+b;
                System.out.println("Addition :"+ add);
                break;
            case "subtraction":
                sub=a-b;    
                System.out.println("Subtraction :"+ sub);
                break;
            case "multiplication":                
            mul=a*b;
                System.out.println("Multiplication :"+ mul);
                break;
            case "division":
                div=a/b;
                System.out.println("Division :"+ div);
                break;
                default:
                System.out.println("Invalid Operation");

        }
    }
}      