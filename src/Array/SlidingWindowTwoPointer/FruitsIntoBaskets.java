package Array.SlidingWindowTwoPointer;

import java.util.HashMap;
import java.util.HashSet;

public class FruitsIntoBaskets {
    public static void main(String[] args){
        int[] arr = {1,2,2,3,4};
        System.out.println(maxfruits(arr));
    }
    public static int maxfruits(int[] nums){
        int max = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        int i = 0;
        int j = 0;
        while(j < nums.length){
                if(!map.containsKey(nums[j])){
                    map.put(nums[j], 1);

                }
                else{
                    int freq = map.get(nums[j]);
                    map.put(nums[j], freq+1);

                }

                if(map.size() > 2) {
                    while (map.size() > 2) {
                        if (i < nums.length && map.get(nums[i]) > 0) {
                            map.put(nums[i], map.get(nums[i]) - 1);
                            if(map.get(nums[i])==0){
                                map.remove(nums[i]);
                            }
                            i++;
                        }
                    }
                }
            max = Math.max(max, j-i+1);
                j++;
            }

        return max;
    }
 }
