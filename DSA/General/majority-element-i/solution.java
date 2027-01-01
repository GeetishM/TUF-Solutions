class Solution {
    public int majorityElement(int[] nums) {

        int count = 0;
        int element = 0;

        for(int value : nums){
            if(count ==0){
                element = value;
            }
            if(value == element){
                count ++;
            }
            else{
                count --;
            }
        }
        return element;
    }
}