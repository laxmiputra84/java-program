public class BinarySearchExample {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        int low=0;
        int target=40;
        int high=arr.length-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==target){
                System.out.println("print mid value"+arr[mid]);
                break;
            } else if (arr[mid]<target) {
                low=mid+1;

                
            }
            else {
                high=mid-1;
            }
            System.out.println("found  "+arr[mid]+"\nmid   "+mid);
        }

    }
}
