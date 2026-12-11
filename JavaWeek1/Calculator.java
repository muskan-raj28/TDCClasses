import java.util.Scanner;
public class Calculator{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        double a = sc.nextDouble();
        System.out.println("Enter second number:");
        double b = sc.nextDouble();
        System.out.println("Enter operator (+,-,*,/:");
        char op = sc.next().charAt(0);
        if (op == '+'){
            System.out.println("Result = "+(a+b));
        }
        else if(op == '*'){
            System.out.println("Result="+(a-b));
            System.out.println("Result="+(a-b));
        }
        else if (op=='*'){
            System.out.println("Result="+(a*b));
        }
else if(op=='/'){
    if(b==0){
        System.out.println("Result="+(a/b));
    }
}
else{
    System.out.println("Invalid operator!");
}
sc.close();
    }
}