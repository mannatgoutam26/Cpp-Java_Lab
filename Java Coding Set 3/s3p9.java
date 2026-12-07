// 9. Exception Handling in an Overridden Method //
import java.io.FileNotFoundException;
import java.io.IOException;

class FileProcessor
{
  public void process() throws IOException
  {
    System.out.println( "Processing a generic file..." );
  }

  public void process( String fname ) throws IOException
  {
    System.out.println( "Processing file: " + fname );
  }

  public void process( String fname, String how ) throws IOException
  {
    System.out.println( "Processing file: " + fname + " in " + how + " mode" );
  }
}

class TextProcessor extends FileProcessor
{
  @Override
  public void process() throws FileNotFoundException
  {
    System.out.println( "Processing a text file..." );
  }
}

class ImageProcessor extends FileProcessor
{
  @Override
  public void process()
  {
    System.out.println( "Processing an image file..." );
  }

  /*
   * INVALID EXAMPLE (Uncommenting this will cause a compile-time error):
   *
   * @Override
   * public void process(String fname) throws Exception {
   *     System.out.println("This fails because Exception is broader than IOException.");
   * }
   */
}

class FileMain
{
  public static void main( String[] args )
  {
    FileProcessor txt = new TextProcessor();
    FileProcessor img = new ImageProcessor();

    try
    {
      txt.process();
      txt.process( "notes.txt" );

      img.process();
      img.process( "photo.jpg", "COMPRESS" );
    }
    catch ( IOException ex )
    {
      System.out.println( "Caught an error while processing: " + ex.getMessage() );
    }
  }
}
