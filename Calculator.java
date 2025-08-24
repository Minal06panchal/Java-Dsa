import java.util.Scanner;
public class Calculator {
    public static void main(String[] args){
        
        String yn;
        do{
         Scanner s=new Scanner(System.in);
        System.out.println("Enter first number");
        int no1=s.nextInt();
        System.out.println("Enter Second Number");  
        int no2=s.nextInt();
        System.out.println("Select Symbol(+,-,/,*)");
        String sym=s.next();
        int res;
        switch(sym)
        {
            case "+":res=no1+no2;
                     System.out.println("Addition is: "+ res);
                     break;

                     case "-":res=no1-no2;
                     System.out.println("Subtraction is: "+ res);
                     break;

                     case "/":res=no1/no2;
                     System.out.println("Divison is: "+ res);
                     break;

                     case "*":res=no1*no2;
                     System.out.println("Multiplication is: "+ res);
                     break;

                     default:System.out.println("Invalid Symbol");
                     break;
        }}
        
    }
}
