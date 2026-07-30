public class binarysearch {
    public static void main(String[] args) {
        int arr[]={5,7,7,8,8,10};
        int target=8;
        int low=0;
        int high=arr.length-1;
        boolean found=false;
        while (low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                System.out.println(mid); break;
            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
            if(!found){
                System.out.println(-1);
            }
        }
    }
}
