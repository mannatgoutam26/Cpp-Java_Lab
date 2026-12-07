// 5. Banking System with Method Overriding  //
class Account
{
  String accId;
  double bal;

  public Account( String id, double opening )
  {
    accId = id;
    bal = opening;
  }

  public void deposit( int amt )
  {
    bal += amt;
    System.out.println( accId + ": Deposited Rs. " + amt + " || New Balance: Rs. " + bal );
  }

  public void deposit( int amt, String note )
  {
    bal += amt;
    System.out.println( accId + ": Deposited Rs. " + amt + " (" + note + ") || New Balance: Rs. " + bal );
  }

  public void withdraw( int amt )
  {
    if ( bal >= amt )
    {
      bal -= amt;
      System.out.println( accId + ": Withdrew Rs. " + amt + " || New Balance: Rs. " + bal );
    }
    else
    {
      System.out.println( accId + ": Withdrawal rejected. Insufficient funds." );
    }
  }

  public void calculateInterest()
  {

  }
}

class SavingsAccount extends Account
{
  double rateOfInterest = 0.05;
  double floorBalance = 100.0;

  public SavingsAccount( String id, double opening )
  {
    super( id, opening );
  }

  @Override
  public void withdraw( int amt )
  {
    if ( bal - amt < floorBalance )
    {
      System.out.println( accId + ": Rejected. Must maintain a minimum balance of Rs. " + floorBalance );
    }
    else
    {
      super.withdraw( amt );
    }
  }

  @Override
  public void calculateInterest()
  {
    double earned = bal * rateOfInterest;
    bal += earned;
    System.out.println( accId + ": Added interest Rs. " + earned + " || New Balance: Rs. " + bal );
  }
}

class CurrentAccount extends Account
{
  double odLimit = 500.0;

  public CurrentAccount( String id, double opening )
  {
    super( id, opening );
  }

  @Override
  public void withdraw( int amt )
  {
    if ( bal - amt < -odLimit )
    {
      System.out.println( accId + ": Rejected. Exceeds overdraft limit of Rs. " + odLimit );
    }
    else
    {
      bal -= amt;
      System.out.println( accId + ": Withdrew Rs. " + amt + " || New Balance: Rs. " + bal );
    }
  }
}

class AccountMain
{
  public static void main( String[] args )
  {
    Account[] ledger = new Account[2];
    ledger[0] = new SavingsAccount( "SAV123", 500.0 );
    ledger[1] = new CurrentAccount( "CUR456", 1200.0 );

    System.out.println( "--- Processing Transactions ---" );

    ledger[0].deposit( 100 );
    ledger[1].deposit( 150, "Business Check" );

    ledger[0].withdraw( 450 );
    ledger[1].withdraw( 600 );

    for ( Account entry : ledger )
    {
      entry.calculateInterest();
    }
  }
}
