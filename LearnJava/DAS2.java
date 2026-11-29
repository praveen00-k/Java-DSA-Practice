import java.util.Arrays;

public class DAS2 {
  public static void main(String[] args)
  {
    int[] arrival = {1030,1050,1035,1050,1037};
    int [] departure = {1045,1055,1040,1110,1058};

    int minPlatformCount = getMinPlatforms(arrival, departure);
    System.out.println("Minimum number of platforms required is: " + minPlatformCount);
  }

  public static int getMinPlatforms(int[] arrivalTimes, int[] departureTimes)
  {
    int maxPlatformOccupiedFar = 0;
    int currentPlatformOccupiedCount = 0;


    Arrays.sort(arrivalTimes);
    Arrays.sort(departureTimes);
    
    int ArrivalIndex = 0;
    int DepartureIndex = 0;
    while(ArrivalIndex < arrivalTimes.length)
    {
      if(arrivalTimes[ArrivalIndex] <= departureTimes[DepartureIndex])
      {
        currentPlatformOccupiedCount++;
        maxPlatformOccupiedFar = Math.max(currentPlatformOccupiedCount, maxPlatformOccupiedFar);
        ArrivalIndex++;
      }
      else
      {
        if(currentPlatformOccupiedCount == 0)
        {
          System.out.println("Invalid input: ");
        }
        currentPlatformOccupiedCount--;
        DepartureIndex++;
      }
    }
    return maxPlatformOccupiedFar;
  }
}
