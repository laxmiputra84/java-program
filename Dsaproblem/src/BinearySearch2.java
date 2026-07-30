public class BinearySearch2 {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50,60};
        int low=0;
        int target=30;
        int high=arr.length-1;
        while(low<=high){
            int mid=(low+high)/2;
           if(arr[mid]==target){
               System.out.println("Target found at index " + mid);
               System.out.println("Value = " + arr[mid]);
               break;

          } else if (arr[mid]<target) {
               low=mid+1;


           }
           else {
               high=mid-1;
           }


        }



    }
}
