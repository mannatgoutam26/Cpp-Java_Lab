// 5. Geneic Storage Class //
class Box<T>
{
  T content;

  public Box( T item )
  {
    content = item;
  }

  void setValue( T item )
  {
    content = item;
  }

  T getValue()
  {
    return content;
  }
}

class BoxMain
{
  public static void main( String[] args )
  {
    Box<Integer> intBox = new Box<>( 50 );
    System.out.println( "Integer Value: " + intBox.getValue() );

    Box<Double> dblBox = new Box<>( 100.0 );
    System.out.println( "Double Value: " + dblBox.getValue() );

    Box<String> strBox = new Box<>( "Hello" );
    System.out.println( "String Value: " + strBox.getValue() );
  }
}
