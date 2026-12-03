class Solution {
    public int[] sortedSquares(int[] nums) {
        //square
        int n = nums.length;
        int[] squaredElem= new int[n];
        for(int i=0; i<nums.length; i++){
           int  arrayelem = nums[i];
            squaredElem[i] = arrayelem * arrayelem;
        }

         //sorting
         for(int i =0 ; i<squaredElem.length - 1; i++ ){
            for(int j =i+1 ; j<squaredElem.length ; j++ ){
            if(squaredElem[i]>squaredElem[j]){
                int temp = squaredElem[i];
                squaredElem[i] = squaredElem[j];
                squaredElem[j] = temp;
            }
         }
         }
         return squaredElem;
    }
}