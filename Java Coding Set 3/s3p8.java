// 8. Shape Hierarchy with Overloaded Constructors and Methods //
abstract class Shape
{
  abstract double area();
  abstract double perimeter();

  boolean compareArea( Shape other )
  {
    return area() > other.area();
  }

  boolean compareArea( double limit )
  {
    return area() > limit;
  }
}

class Circle extends Shape
{
  double rad;

  Circle() { rad = 1; }
  Circle( double r ) { rad = r; }

  double area() { return 3.14 * rad * rad; }
  double perimeter() { return 2 * 3.14 * rad; }
}

class Rectangle extends Shape
{
  double len, wid;

  Rectangle() { len = 1; wid = 1; }
  Rectangle( double l, double w )
  {
    len = l;
    wid = w;
  }

  double area() { return len * wid; }
  double perimeter() { return 2 * ( len + wid ); }
}

class Triangle extends Shape
{
  double bs, ht, s1, s2, s3;

  Triangle() { bs = 3; ht = 4; s1 = 3; s2 = 4; s3 = 5; }

  Triangle( double b, double h, double x, double y, double z )
  {
    bs = b;
    ht = h;
    s1 = x;
    s2 = y;
    s3 = z;
  }

  double area() { return 0.5 * bs * ht; }
  double perimeter() { return s1 + s2 + s3; }
}

class ShapeMain
{
  public static void main( String[] args )
  {
    Shape[] figures = {
      new Circle( 5 ),
      new Rectangle( 4, 6 ),
      new Triangle( 3, 4, 3, 4, 5 )
    };

    for ( Shape fig : figures )
    {
      System.out.println( "Area: " + fig.area() );
      System.out.println( "Perimeter: " + fig.perimeter() );
    }

    for ( int p = 0; p < figures.length; p++ )
    {
      for ( int q = p + 1; q < figures.length; q++ )
      {
        if ( figures[p].area() < figures[q].area() )
        {
          Shape hold = figures[p];
          figures[p] = figures[q];
          figures[q] = hold;
        }
      }
    }

    System.out.println( "Descending Order:" );
    for ( Shape fig : figures )
      System.out.println( fig.getClass().getSimpleName() + ": " + fig.area() );

    System.out.println( "Compare Shapes: " + figures[0].compareArea( figures[1] ) );
    System.out.println( "Compare Numeric Area: " + figures[0].compareArea( 50 ) );
  }
}
