// 3. Shape Calculation using Abstract Class and Interface //
interface Drawable
{
  void draw();
}

abstract class Shape
{
  abstract void calculateArea();

  void display()
  {
    System.out.println( "Displaying Shape Information:" );
  }
}

class Circle extends Shape implements Drawable
{
  double rad;

  Circle( double r )
  {
    rad = r;
  }

  void calculateArea()
  {
    double result = 3.14 * rad * rad;
    System.out.println( "Area of Circle: " + result );
  }

  public void draw()
  {
    System.out.println( "Drawing a Circle." );
  }
}

class Rectangle extends Shape implements Drawable
{
  double len, wid;

  Rectangle( double l, double w )
  {
    len = l;
    wid = w;
  }

  void calculateArea()
  {
    double result = len * wid;
    System.out.println( "Area of Rectangle: " + result );
  }

  public void draw()
  {
    System.out.println( "Drawing a Rectangle." );
  }
}

class DrawableMain
{
  public static void main( String[] args )
  {
    Circle circ = new Circle( 5.0 );
    circ.display();
    circ.draw();
    circ.calculateArea();

    System.out.println();

    Rectangle rect = new Rectangle( 6.0, 4.0 );
    rect.display();
    rect.draw();
    rect.calculateArea();
  }
}
