// 4. Overloading vs Overriding  //
class A
{
  void show( Object obj )
  {
    System.out.println( "A-Object" );
  }
}

class B extends A
{
  @Override
  void show( Object obj )
  {
    System.out.println( "B-Object" );
  }

  void show( String txt )
  {
    System.out.println( "B-String" );
  }
}

class Main
{
  public static void main( String[] args )
  {
    A holder = new B();

    String greeting = "Hello";
    holder.show( greeting );

    Object greetObj = "Hello Object";
    holder.show( greetObj );

    holder.show( null );
  }
}
