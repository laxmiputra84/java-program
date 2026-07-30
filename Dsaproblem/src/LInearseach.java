public class LInearseach {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40};
        int target = 30;
        boolean found=false;
        for (int i=0;i<arr.length;i++){
            if(arr[i]==target){
                target=arr[i];
                found=true;
            }
        }
        if(found){
            System.out.println("true");
        }
        else {
            System.out.println("false");
        }
        System.out.println(target);
    }
}
