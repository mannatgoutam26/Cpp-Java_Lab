// 2. Method Overloading with Type Promotion and Ambiguity //
class Calculator
{
  public void calculate( int x, int y )
  {
    int total = x + y;
    System.out.println( "Sum of two integers: " + x + " and " + y + " is " + total );
  }

  public void calculate( double x, double y )
  {
    double total = x + y;
    System.out.println( "Sum of two double numbers: " + x + " and " + y + " is " + total );
  }

  public void calculate( long x, long y )
  {
    long total = x + y;
    System.out.println( "Sum of two long numbers: " + x + " and " + y + " is " + total );
  }

  public void calculate( int x, double y )
  {
    double total = x + y;
    System.out.println( "Sum of a integer: " + x + " and a double number: " + y + " is " + total );
  }
}

class CalculatorMain
{
  public static void main( String[] args )
  {
    Calculator calc = new Calculator();

    calc.calculate( 10, 20 );
    calc.calculate( 20L, 33L );
    calc.calculate( 12.222, 13.444 );
    calc.calculate( 10, 12.333 );
  }
}
