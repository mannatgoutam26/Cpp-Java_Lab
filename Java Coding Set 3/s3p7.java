// 7. Covariant Return Types in Overriding //
class Animal
{
  public Animal reproduce()
  {
    System.out.println( "Animal is reproducing." );
    return new Animal();
  }

  public void makeSound()
  {
    System.out.println( "Generic animal sound" );
  }

  public void makeSound( int count )
  {
    for ( int k = 0; k < count; k++ )
    {
      System.out.println( "Generic animal sound" );
    }
  }
}

class Dog extends Animal
{
  @Override
  public Dog reproduce()
  {
    System.out.println( "Dog is reproducing (puppies!)." );
    return new Dog();
  }
}

class AniamlMain
{
  public static void main( String[] args )
  {
    Dog buddy = new Dog();
    Dog pup = buddy.reproduce();

    Animal creature = new Dog();
    Animal young = creature.reproduce();

    buddy.makeSound();
    buddy.makeSound( 2 );
  }
}
