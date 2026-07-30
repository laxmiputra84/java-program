public class FindLargest {
    int arr[] = {10, 20, 30};
    int target = 30;
    int target2=30;

    public boolean FindLargest(int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                target = arr[i];
                return true;
            } else {
                if (arr[i] != target2) {
                    target = arr[i];
                    return false;
                }
            }
        }
        return false;
    }

    void display(){
        System.out.println(target+"true");
        System.out.println(target2+"false");
    }

    public static void main(String[] args) {
        FindLargest f=new FindLargest();

        f.display();
    }
}