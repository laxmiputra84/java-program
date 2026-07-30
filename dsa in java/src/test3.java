public class test3 {
    public static void main(String[] args) {
    int nums[]={12,10,15,0,0};
        System.out.println(move(nums,0));
    }
    static int move(int [] nums,int k) {
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[k] = nums[i];
                k++;
            }
        }
        while (k < nums.length) {
            nums[k] = 0;
            k++;
        }
        return k;
    }
}
