import java.util.Scanner;

public class Calculator{
    private float add(float a, float b)
    {
        return a+b;
    }
    private float subtract(float a, float b)
    {
        return a-b;
    }
    private float multiply(float a, float b)
    {
        return a*b;
    }
    private float devision(float a, float b)
    {
        if (b != 0) return a/b;
        else
        {
            System.out.println("Fatal Error : bro you can't devise by 0!");
            return 0;
        }
    }

    public Calculator() 
    {
        //Nothing
    }

    public static void main(String[] args)
    {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your first number: ");
        float a = scanner.nextFloat();
        System.out.println("Enter your operator: ");
        String operator = scanner.next();
        System.out.println("Enter your second number: ");
        float b = scanner.nextFloat();

        switch (operator) 
        {
            case "+":
                System.out.println(calculator.add(a,b)); break;
            case "-":
                System.out.println(calculator.subtract(a,b)); break;
            case "*":
                System.out.println(calculator.multiply(a,b)); break;
            case "/":
                System.out.println(calculator.devision(a,b)); break;
            default :
                System.out.println("Please chose a valid operator");
            
        }


    }

}