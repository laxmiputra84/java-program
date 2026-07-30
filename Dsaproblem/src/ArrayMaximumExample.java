//how to find max element
public class ArrayMaximumExample {
    public static void main(String[] args) {
        int arr[] = {0,0,0,1};
        int k = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] !=0) {
                arr[k]=arr[i];
                k++;
            }
        }
        while(k<arr.length){
            arr[k]=0;
            k++;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"  ");
        }
    }
}