import java.util.*;
class Node{
        int value;
        Node next;

        Node(int value){
            this.value=value;
        }
    }
public class LinkedList{

    public static void printList(Node head){

        Node curr=head;
        while(head!=null){
            System.out.println(curr.value);
            curr=curr.next;
        }
    }

    public static void ReverseList(Node head){

        Node curr=head;
        Node prev=null;

        while(curr!=null){
            Node temp=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }

    }

    public static boolean LoopDetect(Node head){
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null){
            if(slow==fast){
                return true;
            }
            slow=slow.next;
            fast=fast.next.next;
        } 
        return false;
    }

    public static int LengthOfLoop(Node head){
        Node slow=head;
        Node fast=head;
        int count=0;
        while(fast!=null && fast.next!=null){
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

    public static void MiddleElement(Node head){
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

    }
   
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

        printList(head);
    }
}