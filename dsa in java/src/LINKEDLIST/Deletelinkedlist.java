package LINKEDLIST;

import java.util.List;

//[1,2,6,3,4,5,6],
class node {
    int data;
    node next=null;
    node(int data){
        this.data=data;
        this.next=null;
    }
}
public class Deletelinkedlist {
    public static void main(String[] args) {
        node head=new node(1);
        head.next=new node(2);
        head.next.next=new node(6);
        head.next.next.next=new node(3);
        head.next.next.next.next=new node(4);
        head.next.next.next.next.next=new node(5);
        head.next.next.next.next.next.next=new node(6);
        node temp=head;
        head=head.next;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=null;
        temp=head;
        while(temp!=null){
            System.out.print(temp.data+"  ");
            temp=temp.next;
        }
    }
}
