// 4. Multiple Inheritance using Interfaces //
interface Printable
{
  void print();
}

interface Scannable
{
  void scan();
}

class MultiFunctionPrinter implements Printable, Scannable
{
  public void print()
  {
    System.out.println( "Printing through a MultiFunction Printer." );
  }

  public void scan()
  {
    System.out.println( "Scanning through a MultiFunction Printer." );
  }
}

class BasicPrinter implements Printable
{
  public void print()
  {
    System.out.println( "Printing through a BasicFunction Printer." );
  }
}

class Printer
{
  public static void main( String[] args )
  {
    MultiFunctionPrinter multi = new MultiFunctionPrinter();
    multi.print();
    multi.scan();

    System.out.println();

    BasicPrinter basic = new BasicPrinter();
    basic.print();
  }
}
