// 6. Generic Method for Finding Maximum //
class Maximum<T extends Comparable<T>>
{
  public T findMaximum( T first, T second, T third )
  {
    T best = first;

    if ( second.compareTo( best ) > 0 )
    {
      best = second;
    }

    if ( third.compareTo( best ) > 0 )
    {
      best = third;
    }

    return best;
  }
}

class MaxFinder
{
  public static void main( String[] args )
  {
    Maximum<Integer> intMax = new Maximum<>();
    System.out.println( "Max Integer: " + intMax.findMaximum( 40, 50, 60 ) );

    Maximum<Double> dblMax = new Maximum<>();
    System.out.println( "Max Double: " + dblMax.findMaximum( 4.8, 5.6, 9.3 ) );

    Maximum<String> strMax = new Maximum<>();
    System.out.println( "Max String: " + strMax.findMaximum( "Apple", "Mamgo", "Zebra" ) );
  }
}
