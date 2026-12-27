import  java.util.ArrayList;
import java.util.List;
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxCandies = 0;
        for(int candiesCount : candies){
            maxCandies = Math.max(maxCandies, candiesCount);
        }
        List<Boolean> result = new ArrayList<>();
        for(int candiesCount : candies){
            result.add(candiesCount + extraCandies >= maxCandies);
        }
        return result;
    }
}