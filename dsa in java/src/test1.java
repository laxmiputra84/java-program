public class test1 {
    public static void main(String[] args) {
        int nums[]={3,2,2,3,3};
        int val=3;
        System.out.println(remove_dublilcate(nums,val));

    }
    static int remove_dublilcate(int []nums,int val){
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[k]=nums[i];
                k++;
            }
        }
        return k;
    }
}























