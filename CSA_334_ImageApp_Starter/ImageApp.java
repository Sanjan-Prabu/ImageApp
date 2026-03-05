/*
  ImageApp: Image manipulation project using 2D arrays of Pixels.
  Demonstrates recoloring, negatives, grayscale, rotations, and image compositing.
 */
import java.awt.Color;

public class ImageApp
{
  public static void main(String[] args)
  {

    // use any file from the lib folder
    String pictureFile = "lib/beach.jpg";

    // Get an image, get 2d array of pixels, show a color of a pixel, and display the image
    Picture origImg = new Picture(pictureFile);
    Pixel[][] origPixels = origImg.getPixels2D();
    System.out.println("Original pixel [0][0] color: " + origPixels[0][0].getColor());
    origImg.explore();

    // Image #1 Using the original image and pixels, recolor an image by changing the RGB color of each Pixel
    // This swaps red and blue channels for a cool blue/orange tint effect
    Picture recoloredImg = new Picture(pictureFile);
    Pixel[][] recoloredPixels = recoloredImg.getPixels2D();

    for (int row = 0; row < recoloredPixels.length; row++)
    {
      for (int col = 0; col < recoloredPixels[0].length; col++)
      {
        Color c = recoloredPixels[row][col].getColor();
        int red = c.getRed();
        int green = c.getGreen();
        int blue = c.getBlue();
        // Swap red and blue channels
        recoloredPixels[row][col].setColor(new Color(blue, green, red));
      }
    }
    System.out.println("Image 1: Recolored (swapped red and blue channels)");
    recoloredImg.explore();

    // Image #2 Using the original image and pixels, create a photographic negative of the image
    Picture negImg = new Picture(pictureFile);
    Pixel[][] negPixels = negImg.getPixels2D();

    for (int row = 0; row < negPixels.length; row++)
    {
      for (int col = 0; col < negPixels[0].length; col++)
      {
        Color c = negPixels[row][col].getColor();
        negPixels[row][col].setColor(new Color(255 - c.getRed(), 255 - c.getGreen(), 255 - c.getBlue()));
      }
    }
    System.out.println("Image 2: Photographic negative");
    negImg.explore();

    // Image #3 Using the original image and pixels, create a grayscale version of the image
    Picture grayscaleImg = new Picture(pictureFile);
    Pixel[][] grayscalePixels = grayscaleImg.getPixels2D();

    for (int row = 0; row < grayscalePixels.length; row++)
    {
      for (int col = 0; col < grayscalePixels[0].length; col++)
      {
        Color c = grayscalePixels[row][col].getColor();
        int avg = (c.getRed() + c.getGreen() + c.getBlue()) / 3;
        grayscalePixels[row][col].setColor(new Color(avg, avg, avg));
      }
    }
    System.out.println("Image 3: Grayscale");
    grayscaleImg.explore();

    // Image #4 Using the original image and pixels, rotate it 180 degrees
    // A 180 rotation maps pixel [r][c] to [height-1-r][width-1-c]
    Picture upsidedownImage = new Picture(pictureFile);
    Pixel[][] upsideDownPixels = upsidedownImage.getPixels2D();
    int height = upsideDownPixels.length;
    int width = upsideDownPixels[0].length;
    Picture rotated180 = new Picture(height, width);
    Pixel[][] rotated180Pixels = rotated180.getPixels2D();

    for (int row = 0; row < height; row++)
    {
      for (int col = 0; col < width; col++)
      {
        rotated180Pixels[height - 1 - row][width - 1 - col].setColor(upsideDownPixels[row][col].getColor());
      }
    }
    System.out.println("Image 4: Rotated 180 degrees");
    rotated180.explore();

    // Image #5 Using the original image and pixels, rotate image 90 degrees clockwise
    // A 90 CW rotation maps pixel [r][c] to [c][height-1-r] in a new image of dimensions width x height
    Picture rotateImg = new Picture(pictureFile);
    Pixel[][] rotatePixels = rotateImg.getPixels2D();
    int h5 = rotatePixels.length;
    int w5 = rotatePixels[0].length;
    Picture rotated90 = new Picture(w5, h5);
    Pixel[][] rotated90Pixels = rotated90.getPixels2D();

    for (int row = 0; row < h5; row++)
    {
      for (int col = 0; col < w5; col++)
      {
        rotated90Pixels[col][h5 - 1 - row].setColor(rotatePixels[row][col].getColor());
      }
    }
    System.out.println("Image 5: Rotated 90 degrees clockwise");
    rotated90.explore();

    // Image #6 Using the original image and pixels, rotate image -90 (270) degrees
    // A 270 CW (or 90 CCW) rotation maps pixel [r][c] to [width-1-c][r]
    Picture rotateImg2 = new Picture(pictureFile);
    Pixel[][] rotatePixels2 = rotateImg2.getPixels2D();
    int h6 = rotatePixels2.length;
    int w6 = rotatePixels2[0].length;
    Picture rotated270 = new Picture(w6, h6);
    Pixel[][] rotated270Pixels = rotated270.getPixels2D();

    for (int row = 0; row < h6; row++)
    {
      for (int col = 0; col < w6; col++)
      {
        rotated270Pixels[w6 - 1 - col][row].setColor(rotatePixels2[row][col].getColor());
      }
    }
    System.out.println("Image 6: Rotated 270 degrees (or -90 degrees)");
    rotated270.explore();


    // Final Image: Add a small lib2 image to a larger lib1 image
    // Overlay the small image onto the background, eliminating white pixels
    String backgroundFile = "lib/forest.jpg";
    String overlayFile = "lib2/butterfly-g61ce9fba8_1280.png";

    Picture bgImg = new Picture(backgroundFile);
    Pixel[][] bgPixels = bgImg.getPixels2D();

    Picture smallImg = new Picture(overlayFile);
    Pixel[][] smallPixels = smallImg.getPixels2D();

    // Place the small image at position (50, 50) on the background
    // Skip white/near-white pixels to eliminate the white background
    int startRow = 50;
    int startCol = 50;
    int whiteThreshold = 240;

    for (int row = 0; row < smallPixels.length && (row + startRow) < bgPixels.length; row++)
    {
      for (int col = 0; col < smallPixels[0].length && (col + startCol) < bgPixels[0].length; col++)
      {
        Color smallColor = smallPixels[row][col].getColor();
        // Skip pixels that are white or near-white (background)
        if (smallColor.getRed() > whiteThreshold && smallColor.getGreen() > whiteThreshold && smallColor.getBlue() > whiteThreshold)
        {
          continue;
        }
        bgPixels[row + startRow][col + startCol].setColor(smallColor);
      }
    }
    System.out.println("Final Image: Forest with butterfly overlay (white background removed)");
    bgImg.explore();


    // for testing 2D algorithms
    int[][] test1 = { { 1, 2, 3, 4 },
        { 5, 6, 7, 8 },
        { 9, 10, 11, 12 },
        { 13, 14, 15, 16 } };
    int[][] test2 = new int[4][4];


  }
}
