package D7;

public class LinearSearch {
    public static void main(String[] args) {
        int nums[]={10,20,30,40,50};
        int target=60;
        int res=linear_search(nums,target);
        System.out.println(res);
    }
    static  int linear_search(int nums[],int target){
        if(nums.length==0){
           return  -1;
        }
        for(int index=0;index<nums.length;index++){
            if(nums[index]==target){
                return  index;
            }
        }
        return -1;
    }
}