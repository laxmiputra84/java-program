package D7;

public class LinearSearch2 {
    public static void main(String[] args) {

        int num[]={-10,1,2,3,4,5,6,7,8,9,11,12};
        int target2=13;
        int ans=binary_search2(num,target2);
        System.out.println(ans);

    }
    static  boolean linear_search2(int arr[],int target){
        if(arr.length==0){
            return  false;
        }
        for(int i=0;i<arr.length;i++) {
            if (arr[i] == target) {
                return true;
            }
        }
        return  false;
    }
    static  int banary_search (int  nums[],int target1){
        int left=0;
        int right=nums.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target1){
                return  mid;
            }
            else  if(nums[mid]>target1){
                right=mid-1;
            }
            else {
                left=mid+1;
            }
        }
        return  -1;
    }
    static int binary_search2(int[]num,int target2){
        int left=0;
        int  right=num.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(num[mid]==target2){
                return  mid;
            }
            else if(target2<num[mid]){
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return -1;
    }

}
