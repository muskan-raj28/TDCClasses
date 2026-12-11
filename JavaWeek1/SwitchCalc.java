import java.util.Scanner;
public class SwitchCalc {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        double a = sc.nextDouble();
        System.out.println("Enter operator(+,-,*,/):");
        char op = sc.next().charAt(0);
        System.out.println("Enter first second:");
        double b = sc.nextDouble();
        switch (op){
            case '+':
                System.out.println("Result="+(a+b));
                break;
                case '-':
      System.out.println("Result="+(a-b));
      break;
      case'*':
      System.out.println("Result="+(a*b));
      break;
      case'/':
              if(b==0){
                System.out.println("Error:Cannot divided by zero");
                    }
                    else{
                        System.out.println("Result="+(a/b));
                    }
                    break;
                    default:
                        System.out.println("Invalid operator!");
        }
sc.close();
    }
}
