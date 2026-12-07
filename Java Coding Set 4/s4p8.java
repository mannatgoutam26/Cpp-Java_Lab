// 8. Bank Account Withdrawal System //
class BankAccount
{
  private String accNum;
  private double funds;

  BankAccount( String num, double opening )
  {
    accNum = num;
    funds = opening;
  }

  public void withdraw( double amt ) throws Exception
  {
    if ( amt <= 0 )
    {
      throw new Exception( "Withdrawal amount must be gretaer than zero." );
    }
    else if ( amt > funds )
    {
      throw new Exception( "Insufficient balance." );
    }
    else
    {
      funds -= amt;
      System.out.println( "Withdrawal Successful! Remaining balance: Rs " + funds );
    }
  }

  public static void main( String[] args )
  {
    BankAccount acct = new BankAccount( "ACC123", 5000.0 );
    try
    {
      acct.withdraw( 1500.0 );
      acct.withdraw( 4000.0 );
    }
    catch ( Exception ex )
    {
      System.out.println( "Error: " + ex.getMessage() );
    }
    finally
    {
      System.out.println( "Transaction process completed." );
    }
  }
}
