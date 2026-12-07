// 10.  E-Commerce Order Processing — Integrated OOP Challenge //
class Payment
{
  String buyer;

  public Payment( String who )
  {
    buyer = who;
  }

  boolean isValid( double amt )
  {
    if ( amt <= 0 )
    {
      System.out.println( "Invalid amount: Rs. " + amt );
      return false;
    }
    return true;
  }

  public void processPayment( double amt )
  {
    processPayment( amt, "N/A" );
  }

  public void processPayment( double amt, String refNo )
  {
    if ( isValid( amt ) )
    {
      System.out.println( "Payment of Rs. " + amt + " for " + buyer + " [Ref: " + refNo + "]" );
    }
  }
}

class CreditCardPayment extends Payment
{
  private String cardNum;

  public CreditCardPayment( String who, String card )
  {
    super( who );
    cardNum = card;
  }

  @Override
  public void processPayment( double amt, String refNo )
  {
    if ( isValid( amt ) )
    {
      System.out.println( "Summary: " + buyer + " paid Rs. " + amt + " via Card (" + cardNum + ") | Ref: " + refNo );
    }
  }
}

class UPIPayment extends Payment
{
  private String upiHandle;

  public UPIPayment( String who, String handle )
  {
    super( who );
    upiHandle = handle;
  }

  @Override
  public void processPayment( double amt, String refNo )
  {
    if ( isValid( amt ) )
    {
      System.out.println( "Summary: " + buyer + " paid Rs. " + amt + " via UPI (" + upiHandle + ") | Ref: " + refNo );
    }
  }
}

class NetBankingPayment extends Payment
{
  private String bankName;

  public NetBankingPayment( String who, String bk )
  {
    super( who );
    bankName = bk;
  }

  @Override
  public void processPayment( double amt, String refNo )
  {
    if ( isValid( amt ) )
    {
      System.out.println( "Summary: " + buyer + " paid Rs. " + amt + " via " + bankName + " | Ref: " + refNo );
    }
  }
}

class ECommerceOrderSystem
{
  public static void main( String[] args )
  {
    Payment[] orders = {
      new CreditCardPayment( "Aarav", "XX-1234" ),
      new UPIPayment( "Priya", "priya@upi" ),
      new NetBankingPayment( "Rohan", "HDFC" )
    };

    for ( Payment pay : orders )
    {
      pay.processPayment( 1000, "TXN101" );
    }

    orders[0].processPayment( 500 );
    orders[1].processPayment( -50 );
  }
}
