import java.util.*;
class Node {
    int val;
    Node next;
    
    Node(int val) { 
        this.val = val; 
        
     }
   
}
public class LinkedListExample {
    
   public static Node reverse(Node head){
    Node prev=null,curr=head;

    while(curr!=null){
        Node next=curr.next;
        curr.next=prev;
        prev=curr;
        curr=next;
    }
    return prev;

   }

   public static boolean Loop_finding(Node head){
    Node slow=head;
    Node fast=head;

    while(slow!=null && fast!=null){
        slow=slow.next;
        fast=fast.next.next;
        if(slow==fast){
            return true;
        }
    }
    return false;
   }

  public static Node Update(Node head,int n,int val){
        Node newNode=new Node(val);

        if(n==0){
        newNode.next=head;
        return newNode;
        }

        Node curr=head;
        int i=0;
        while(curr!=null&&i<n-1){
        curr=curr.next;
        i++;
        }
        if(curr==null){
         System.out.println("index is out of bound");
        return head;
        }
      
        newNode.next=curr.next;
        curr.next=newNode;
        return head;
    }

 public static Node Sorting(Node list1,Node list2){
    //merge sort
    Node dummy=new Node(0);
    Node tail=dummy;

    while(list1!=null && list2!=null){
        if(list1.val<=list2.val){
            tail.next=list1;
            list1=list1.next;
        }
        else{
           tail.next=list2;
           list2=list2.next;
        }
        tail=tail.next;
    }
    if(list1!=null) tail.next=list1;
    if(list2!=null) tail.next=list2;

    return dummy.next;

 }
    public static void main(String[] args) {
        //head1
        Node head1=new Node(10);
        Node second=new Node(20);
        Node third=new Node(30);
        Node fouth=new Node(40);

        head1.next=second;
        second.next=third;
        third.next=fouth;
        fouth.next=second;

        //head2
        Node head2=new Node(1);
        Node secNode=new Node(5);
        Node thiNode=new Node(60);

        head2.next=secNode;
        secNode.next=thiNode;


        
        if(Loop_finding(head1)){
            System.out.println("loop found");
        }
        else System.out.println("no loop found");
        // System.out.println("printing the values");
        // printList(head1);

        // System.out.println("Sorting merging two lists");
        // Node sorted=Sorting(head1, head2);
        // printList(sorted);

        // System.out.println("Updating the val");
        // Update(head1, 2, 50);
        // printList(head1);

        // System.out.println("Reversed List");
        // Node start=reverse(head1);
        // printList(start);
  
        
    }
    public static void printList(Node head){
       Node current=head;

       while(current!=null){
        System.out.print(current.val+"-->");
        current=current.next;
       }
       System.out.println("null");
    }
}