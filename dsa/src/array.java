class Node{
    int data;
    Node next;
 Node(int data){
     this.data=data;
     this.next=null;

 }
}
class LinkedListExample {
    Node head;

    void insert(int data) {
        Node newnode = new Node(data);

        if (head == null) {
            head = newnode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                 temp=temp.next;
            }
            temp.next=newnode;


        }
    }

    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedListExample l=new LinkedListExample();
        l.insert(10);
        l.insert(20);
        l.insert(30);
        l.display();
    }
}

