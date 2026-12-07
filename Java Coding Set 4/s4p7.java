// 7. Wrapper Classes and Autoboxing //
import java.util.ArrayList;

class Wrapper
{
  public static void main( String[] args )
  {
    int base = 10;

    Integer boxed = base;
    System.out.println( "Autoboxed Integer: " + boxed );

    int plain = boxed;
    System.out.println( "Unboxed Integer: " + plain );

    ArrayList<Integer> values = new ArrayList<>();
    values.add( 10 );
    values.add( 20 );
    values.add( 30 );
    values.add( 40 );
    values.add( 50 );

    int total = 0;
    for ( int val : values )
    {
      total += val;
    }
    double mean = (double) total / values.size();

    System.out.println( "ArrayList Elements: " + values );
    System.out.println( "Sum: " + total );
    System.out.println( "Average: " + mean );

    System.out.println( "   Utility Methods " );

    int intParsed = Integer.parseInt( "100" );
    System.out.println( "Integer.parseInt(\"100\"): " + intParsed );

    double dblParsed = Double.parseDouble( "55.55" );
    System.out.println( "Double.parseDouble(\"55.55\"): " + dblParsed );

    String text = Integer.toString( base );
    System.out.println( "Integer.Tostring(25): \"" + text + "\"" );
  }
}
