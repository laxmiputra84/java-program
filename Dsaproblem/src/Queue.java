public class Queue {
    int arr[]={10,20,30,40};
    int first=0;
    int last = 0;
    void enqueue() {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < first) {
                first += arr[i];
            }
        }
    }

    void dequeue() {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > last) {
                first += arr[i];
            }
        }
    }
    public static void main(String[] args) {
        Queue a=new Queue();
        a.enqueue();
        a.dequeue();
    }
}
