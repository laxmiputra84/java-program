public class FindLargestNumber {
    public static void main(String[] args) {
        int arr[] = {10, 40, 20, 90, 70, 80};
        int Largest1 = arr[0];
        int Largest2 = arr[0];
        for (int i = 0; i <arr.length;i++) {
            if (arr[i] > Largest1) {
                Largest1 = arr[i];

            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]>Largest2&&arr[i]!=Largest1){
                Largest2=arr[i];
            }
        }
        System.out.println(Largest1);
        System.out.println(Largest2);
    }
}
