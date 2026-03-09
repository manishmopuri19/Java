
import java.util.Scanner;

public class Node {
    int val;
    Node next;

    public Node(int val){
        this.val=val;

    }
    public Node(int val,Node next) {
        this.val=val;
        this.next=next;
    }

    public static void printLst(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+"->");
            temp=temp.next;
        }
        System.out.print("null");

    }
    public static boolean loopExcist(Node head){
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;

    }

    public static Node detectLoopStarter(Node head){

       Node slow=head;
       Node fast=head;

       while(fast!=null && fast.next!=null){
        slow=slow.next;
        fast=fast.next.next;

        if(slow==fast){
            slow=head;
            while(slow!=fast){
                slow=slow.next;
                fast=fast.next;
            }
            System.out.println(slow+" -->here the loop started");
            Node ptr=slow;
            while(slow!=ptr.next){
                ptr=ptr.next;
            }
            ptr.next=null;
        }
       }

       return head;
    }

    public static int countLength(Node head){
        int count=0;
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;

            if(slow==fast){
                slow=head;
                while(slow!=fast){
                    slow=slow.next;
                    fast=fast.next;
                }
                Node ptr=slow.next;
                while(slow!=ptr){
                    count++;
                    ptr=ptr.next;
                }
            }
        }
        return count;
    }
    public static Node reverNode(Node head){

        Node prev=null;
        Node curr=head;

        while(curr!=null){
           Node temp=curr.next;
           curr.next=prev;
           prev=curr;
           curr=temp;

        }

        return prev;
    }

    public static void middleElement(Node head){

        //we use two pointer apparoach
        Node i=head;
        Node j=head.next;

        while (j!=null && j.next!=null) {
            i= i.next;
            j= j.next.next;
        }

        System.out.println(i.val);

    }

    
}
class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Node head=null;
        Node tail=null;

        for(int i=0;i<n;i++){

            int val=sc.nextInt();
            Node newNode=new Node(val);
            if(head==null){
                head=newNode;
                tail=newNode;
            }
            else{
                tail.next=newNode;
                tail=newNode;
            }
        }
       //To print the values
       Node.printLst(head);

       System.out.println();
       //reverse the linked list
      head = Node.reverNode(head);
      Node.printLst(head);

      System.out.println();

       //finding middle node
        Node.middleElement(head);

    }
}
