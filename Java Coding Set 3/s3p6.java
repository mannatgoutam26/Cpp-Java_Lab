// 6. Employee Payroll with Different Compensation Models //
abstract class Employee
{
  String empName;

  public Employee( String nm )
  {
    empName = nm;
  }

  public abstract double calculateSalary();
}

class PermanentEmployee extends Employee
{
  double monthlyPay;

  public PermanentEmployee( String nm, double pay )
  {
    super( nm );
    monthlyPay = pay;
  }

  @Override
  public double calculateSalary()
  {
    return monthlyPay;
  }

  public double calculateSalary( double extra )
  {
    return monthlyPay + extra;
  }
}

class ContractEmployee extends Employee
{
  double ratePerHour;
  int hrs;

  public ContractEmployee( String nm, double rate, int hours )
  {
    super( nm );
    ratePerHour = rate;
    hrs = hours;
  }

  @Override
  public double calculateSalary()
  {
    return ratePerHour * hrs;
  }
}

class CommissionEmployee extends Employee
{
  double fixedPay;
  double salesTotal;
  double commPct;

  public CommissionEmployee( String nm, double fixed, double sales, double pct )
  {
    super( nm );
    fixedPay = fixed;
    salesTotal = sales;
    commPct = pct;
  }

  @Override
  public double calculateSalary()
  {
    return fixedPay + ( salesTotal * commPct );
  }
}

class EmpMain
{
  public static void main( String[] args )
  {
    Employee staffA = new PermanentEmployee( "Aman", 50000 );
    Employee staffB = new ContractEmployee( "Bhuvan", 400, 120 );
    Employee staffC = new CommissionEmployee( "Ram", 20000, 15000, 0.10 );

    System.out.println( "--- Employee Payroll ---" );

    System.out.println( "Employee: " + staffA.empName + " | Salary: Rs. " + staffA.calculateSalary() );
    System.out.println( "Employee: " + staffB.empName + " | Salary: Rs. " + staffB.calculateSalary() );
    System.out.println( "Employee: " + staffC.empName + " | Salary: Rs. " + staffC.calculateSalary() );

    System.out.println( "--- Testing Overloaded Method ---" );
    PermanentEmployee perm = new PermanentEmployee( "Aman", 50000 );
    System.out.println( "Alice's Base Salary: Rs. " + perm.calculateSalary() );
    System.out.println( "Alice's Salary with Rs. 7500 Bonus : Rs. " + perm.calculateSalary( 7500 ) );
  }
}
