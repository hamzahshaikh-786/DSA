import java.util.ArrayList;

public class part10_mostWaterContainer {

    // 1st step : brute frc approach --> optimize... 
    
    // // 1st func : brute frc
    // // max water conatiner funx --> O(n^2)  [Brute Frc Approach]!!!!!
    // public static int maxWaterContainer(ArrayList<Integer> height){
    //     int maxWater = 0;
    //     for(int i=0; i<height.size()-1; i++){
    //         for(int j=i+1; j<height.size(); j++){
    //             int ht = Math.min(height.get(i), height.get(j));//not like this:height[j] since ArrayList
    //             int width = j-i;
    //             int water = ht * width;
    //             maxWater = Math.max(maxWater, water);
    //         }
    //     }

    //     return maxWater;
    // }

    // 2nd func : optimixed 
    // TC : O(n)
    public static int maxWaterContainer(ArrayList<Integer> height){
        int maxWater = Integer.MIN_VALUE;

        int lp = 0;
        int rp = height.size() -1;

        while (lp < rp) {
            // calculate area 
            int ht = Math.min(height.get(lp), height.get(rp));
            int width = rp - lp;
            int area = ht * width;

            // update maxWater
            maxWater = Math.max(maxWater, area); // !!! --> u forgot to update!

            // update ptr
            if (lp < rp) {
                lp++;
            } else {
                rp++;
            }
        }

        return maxWater;
    }

    public static void main(String[] args){
        // possible with arrays too !! (here ArrayList)
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.println(maxWaterContainer(height));

    }
}
