import java.util.Scanner;
public class CalcPyramidVolume{
public static double pyramidVolume(double baseLength, double baseWidth, double pyramideHeight){
  return baseLength * baseWidth * pyramidHeight * (1.0/3.0);
}
  public static void main(String[] args){
    Scanner scnr = new Scanner(System.in);
    double userLength;
    double userWidth;
    double userHeight;

    userLength = scnr.nextDouble();
    userWidth = scnr.nextDouble();
    userHeight = scnr.nextDouble();

    System.out.printf("Volume: %.2f", pyramidVolume(userLength, userWidth, userHeight));
  }
}
