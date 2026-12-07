// 1. Employee Salary Management System //
abstract class Employee
{
  String empName;
  int empCode;

  public Employee( String nm, int code )
  {
    empName = nm;
    empCode = code;
  }

  abstract public double calculateSalary();

  public void displayDetails()
  {
    System.out.println( "Employee Name : " + empName );
    System.out.println( "Employee ID : " + empCode );
    System.out.println( "Salary : Rs " + calculateSalary() );
  }
}

class PermanentEmployee extends Employee
{
  double basic;
  double houseAllow;
  double dearAllow;

  PermanentEmployee( String nm, int code, double bs, double hr, double dr )
  {
    super( nm, code );
    basic = bs;
    houseAllow = hr;
    dearAllow = dr;
  }

  @Override
  public double calculateSalary()
  {
    return basic + houseAllow + dearAllow;
  }
}

class ContractEmployee extends Employee
{
  int hours;
  int hourlyRate;

  ContractEmployee( String nm, int code, int hrs, int rt )
  {
    super( nm, code );
    hours = hrs;
    hourlyRate = rt;
  }

  @Override
  public double calculateSalary()
  {
    return hours * hourlyRate;
  }
}

class EmployeeMain
{
  public static void main( String[] args )
  {
    Employee perm = new PermanentEmployee( "Rohit", 101, 40000, 12000, 8000 );
    Employee contract = new ContractEmployee( "Mohit", 102, 70, 300 );

    System.out.println( "Permanent Employee Deatils: " );
    perm.displayDetails();

    System.out.println( "Contract Employee Deatils: " );
    contract.displayDetails();
  }
}
