package  LINKEDLIST;
class node1{
    int data;
    node next;
    node1(int data){
        this.data=data;
        this.next=null;
    }
}
public  class test1{
    public static void main(String[] args) {
        node head = new node(10);
        head.next = new node(20);
        head.next.next = new node(40);
        //insertion
        node newnode = new node(30);
        node temp=head;
        int position=3;
      for(int i=1;i<position-1;i++) {
          temp=temp.next;
      }
        newnode.next=temp.next;
        temp.next=newnode;
        temp=head;
        while(temp!=null){
            System.out.print(temp.data+"  ");
            temp=temp.next;
        }
    }
}