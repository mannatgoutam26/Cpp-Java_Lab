// 2. Payment Processing System //
interface Payment
{
  void makePayment( double amt );
  void generateReceipt();
}

class CreditCardPayment implements Payment
{
  double settled;

  @Override
  public void makePayment( double amt )
  {
    settled = amt;
    System.out.println( "  Credit Card Payment " );
    System.out.println( "Processing Credit Card payment of Rs " + amt );
    System.out.println( "Credit Card Payment Successful." );
  }

  @Override
  public void generateReceipt()
  {
    System.out.println( "Amount paid: Rs " + settled );
    System.out.println( "Status : Paid via Credit Card. " );
  }
}

class UPIPayment implements Payment
{
  double settled;

  @Override
  public void makePayment( double amt )
  {
    settled = amt;
    System.out.println( "  UPI Payment " );
    System.out.println( "Processing UPI payment of Rs " + amt );
    System.out.println( "UPI Payment Successful." );
  }

  @Override
  public void generateReceipt()
  {
    System.out.println( "Amount paid: Rs " + settled );
    System.out.println( "Status : Paid via UPI. " );
  }
}

class CashPayment implements Payment
{
  double settled;

  @Override
  public void makePayment( double amt )
  {
    settled = amt;
    System.out.println( "  Cash Payment " );
    System.out.println( "Paid Rs. " + amt + " in cash." );
    System.out.println( "Cash Payment Successful." );
  }

  @Override
  public void generateReceipt()
  {
    System.out.println( "Amount paid: Rs " + settled );
    System.out.println( "Status : Paid via Cash. " );
  }
}

class PaymentSystem
{
  public static void main( String[] args )
  {
    Payment channel;

    channel = new CreditCardPayment();
    channel.makePayment( 150.0 );
    channel.generateReceipt();

    channel = new UPIPayment();
    channel.makePayment( 200.0 );
    channel.generateReceipt();

    channel = new CashPayment();
    channel.makePayment( 500.0 );
    channel.generateReceipt();
  }
}
