public class DuplicateElementsInArray {

    public static void main(String[] args) {

        int[]nums = {1,3,4,2,2};

        int ans =duplicateNumber(nums);
        System.out.println(ans);
    }

    static int duplicateNumber(int[]nums){

        int i =0;
        while(i<nums.length){

            int correctIndex = nums[i];

            if(nums[i] != nums[correctIndex]){

                int temp = nums[i];
                nums[i]= nums[correctIndex];
                nums[correctIndex]= temp;
            }

            else{

                i++;
            }
        }

        for (int index = 0; index <nums.length ; index++) {

            if(nums[index] != index+1){

                return nums[index];
            }

        }
        return -1;


    }
}
