class twoSum{
    public static void calculatetwoSum(int[] nums, int target) {
        for(int i=0; i<nums.length; i++){
            for(int j=i+1; j<nums.length ; j++){
                int match = nums[i] + nums[j];
                if (target == match){
                    System.out.println(i+" "+j);
                }
            }
            
        }
        
    }

    public static void main(String args[]){
        int nums[]={1,3,2,7,11,15};
        int target = 9;
        
        calculatetwoSum(nums,target);
    }
}