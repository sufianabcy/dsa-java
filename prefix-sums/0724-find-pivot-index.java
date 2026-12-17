import java.util.*;

class Solution {
    public int pivotIndex(int[] nums) {
        int[] prefix =new int[nums.length+1];
        for(int i=1;i<=nums.length;i++){
            prefix[i]=prefix[i-1]+nums[i-1];
        }
        for(int i=1;i<=nums.length;i++){
            if(prefix[i-1]==(prefix[nums.length]-prefix[i]))return i-1;
        }
        return -1;
    }
}
