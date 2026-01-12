public class part17_trappedWater {

    // func to calculate trappped water
    public static int trappedWater(int height[]){
        // calculate left max boundary - auxiliary array
        int leftMaxBound[] = new int[height.length];
        leftMaxBound[0] = height[0];
        for (int i=1; i<height.length; i++){
            leftMaxBound[i] = Math.max(leftMaxBound[i-1], height[i]);
        }
        
        // calculate right max boundary - auxiliary array
        int rightMaxBound[] = new int[height.length]; 
        rightMaxBound[height.length-1] = height[height.length-1];
        for(int i=height.length-2; i>=0; i--){
            rightMaxBound[i] = Math.max(rightMaxBound[i+1], height[i]);
        }

        int waterTrapped = 0;
        // run the loop to calculate water level and trapped water
        for(int i=0; i<height.length; i++){
            // water level = min(right max bound, left max bound)
            int waterLevel = Math.min(rightMaxBound[i], leftMaxBound[i]);
            
            // waterTrapped = (waterlevel - height) * width
            waterTrapped += (waterLevel - height[i]) * 1;  //width = 1
        }
        return waterTrapped;
    }

    public static void main(String[] args){
        int height[] = {4, 2, 0, 6, 3, 2, 5};
        System.out.println("Rain water trapped is : "+trappedWater(height));

        
    }
}
