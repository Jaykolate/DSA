class Solution {
    public boolean checkPrimeFrequency(int[] nums) {
        int[] freq = new int[101];


        for(int i=0;i<nums.length;i++){
            freq[nums[i]]++;
        }

        for(int i=0;i<freq.length;i++){

            int count = freq[i];

            if(count < 2){
                continue;

            }

            boolean prime =true;

            for(int j=2;j<count;j++){
                if(count%j == 0){
                    prime = false;
                    break;
                }
            }

            if(prime){
                return true;
            }
        }
        return false;
    }
}