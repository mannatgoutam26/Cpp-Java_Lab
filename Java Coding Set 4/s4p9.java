// 9. Multiple Exception Handling //
import java.util.Scanner;
import java.util.InputMismatchException;

class Arithmetic
{
  public static void main( String[] args )
  {
    Scanner input = new Scanner( System.in );

    try
    {
      System.out.print( "Enter the numerator: " );
      int top = input.nextInt();

      System.out.print( "Enter the denominator: " );
      int bottom = input.nextInt();

      int quotient = top / bottom;
      System.out.println( "Result: " + quotient );
    }
    catch ( ArithmeticException ex )
    {
      System.out.println( "Error: Cannot divide by zero." );
    }
    catch ( InputMismatchException ex )
    {
      System.out.println( "Error: Please enter valid whole numbers only." );
    }
    finally
    {
      System.out.println( "Program Execution Completed" );
      input.close();
    }
  }
}
