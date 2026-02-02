public class Utils {
    public static int arrayAreaFinder(int[] arg) {
        int height;
        int width;
        int biggestArea = 0;
        for(int positionOne = 0; positionOne < arg.length; positionOne++) {
            for(int positionTwo = 0; positionTwo < arg.length; positionTwo++) {
                if(positionOne != positionTwo) {
                    height = Math.min(arg[positionOne],arg[positionTwo]);
                    width = Math.abs(positionOne - positionTwo);
                    if(height * width > biggestArea) biggestArea = height * width;
                }
            }
        }
        return biggestArea;
    }

    public static int threeNumberSummation(int[] arg, int sum) {
        int closestSum = 0;
        int currentSum;
        int currentDifference = Integer.MAX_VALUE;
        for(int pOne = 0; pOne < arg.length; pOne++) {
            for (int pTwo = 0; pTwo < arg.length; pTwo++) {
                for (int pThree = 0; pThree < arg.length; pThree++) {
                    if(pOne != pTwo && pOne!=pThree && pTwo != pThree) {
                        currentSum = arg[pOne] + arg[pTwo] + arg[pThree];
                        if(Math.abs(sum-currentSum) < currentDifference) {
                            currentDifference = Math.abs(sum-currentSum);
                            closestSum = currentSum;
                        }
                    }
                }
            }
        }
        return closestSum;
    }
}