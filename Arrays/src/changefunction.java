import java.util.Arrays;

public class changefunction {
    public static void main(String[] args) {
        int[] nums = {22, 34, 46, 67};
        System.out.println(Arrays.toString(nums));
        change(nums);
        System.out.println(Arrays.toString(nums));
    }
    static void change(int[] nums){
        nums[1] = 23;
    }
}
