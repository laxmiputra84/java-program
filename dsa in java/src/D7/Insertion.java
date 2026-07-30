package D7;

public class Insertion {
    public static void main(String[] args) {
        int arr[] = {5, 2, 4, 6, 1, 3};
        int key=0;
        for(int i=1;i<arr.length;i++){
            key=arr[i];
            int j=i-1;
            while(j>=0&&arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+"  ");
        }
    }
}
