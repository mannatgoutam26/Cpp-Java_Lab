// 1. Multilevel Inheritance with Constructor Chaining  //
class Person
{
  String fullName;
  int years;

  Person( String nm, int yrs )
  {
    fullName = nm;
    years = yrs;

    System.out.println( "Person constructor called." );
  }

  void PersonDetails()
  {
    System.out.println( "Name: " + fullName + " || " + "Age: " + years );
  }
}

class Employee extends Person
{
  String division;
  int wage;

  Employee( String nm, int yrs, String dv, int wg )
  {
    super( nm, yrs );
    division = dv;
    wage = wg;

    System.out.println( "Employee constructor called." );
  }

  void EmployeeDetails()
  {
    PersonDetails();
    System.out.println( "Department: " + division + " || " + "Salary: " + wage );
  }
}

class Developer extends Employee
{
  String language;
  String projTitle;

  Developer( String nm, int yrs, String dv, int wg, String lang, String proj )
  {
    super( nm, yrs, dv, wg );
    language = lang;
    projTitle = proj;

    System.out.println( "Developer constructor called." );
  }

  void DeveloperDetails()
  {
    EmployeeDetails();
    System.out.println( "Programming Language: " + language + " || " + "Project Name: " + projTitle );
  }
}

class PersonMain
{
  public static void main( String[] args )
  {
    Developer dev = new Developer( "ROHIT", 26, "IT", 50000, "JAVA", "GAME DEVELOPMENT" );
    dev.DeveloperDetails();
  }
}
