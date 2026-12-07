// 3. Overriding with super and Runtime Polymorphism //
class Vehicle
{
  int dailyRent = 500;
  String kind = "Vehicle";

  public int calculateRent( int numDays )
  {
    return dailyRent * numDays;
  }
}

class Car extends Vehicle
{
  public Car()
  {
    kind = "Car";
  }

  @Override
  public int calculateRent( int numDays )
  {
    int levy = 200;
    return super.calculateRent( numDays ) + levy;
  }
}

class LuxuryCar extends Vehicle
{
  public LuxuryCar()
  {
    kind = "Luxury Car";
  }

  @Override
  public int calculateRent( int numDays )
  {
    int premiumTax = 400;
    return super.calculateRent( numDays ) + ( premiumTax * numDays );
  }
}

class VehicleMain
{
  public static void main( String[] args )
  {
    int stayDays = 5;

    Vehicle[] garage = new Vehicle[3];
    garage[0] = new Vehicle();
    garage[1] = new Car();
    garage[2] = new LuxuryCar();

    System.out.println( "Rental cost calculation for " + stayDays + " days:" );

    for ( Vehicle veh : garage )
    {
      int cost = veh.calculateRent( stayDays );
      System.out.println( veh.kind + " Rent: Rs. " + cost );
    }
  }
}
