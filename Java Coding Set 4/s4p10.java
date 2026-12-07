// 10. Custom Exception - student Eligibility //
class InvalidAgeException extends Exception
{
  public InvalidAgeException( String msg )
  {
    super( msg );
  }
}

class Student
{
  String stuName;
  int years;

  Student( String nm, int yrs )
  {
    stuName = nm;
    years = yrs;
  }

  public void checkEligibility() throws InvalidAgeException
  {
    if ( years < 18 )
    {
      throw new InvalidAgeException( "Student with age less than 18 is not eligible to vote." );
    }
    else
    {
      System.out.println( "Student is Eligible" );
    }
  }
}

class Main
{
  public static void main( String[] args )
  {
    Student learner = new Student( "Rahul", 19 );

    try
    {
      learner.checkEligibility();
    }
    catch ( InvalidAgeException ex )
    {
      System.out.println( "Exception: " + ex.getMessage() );
    }
  }
}
