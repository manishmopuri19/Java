package Cp;


import java.util.*;

public class binarytree1 {
    static class  Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    static class binarytree{
        static int idx=-1;
        public static Node buildtree(int nodes[]){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }
            Node newnode=new Node(nodes[idx]);
            newnode.left=buildtree(nodes);
            newnode.right=buildtree(nodes);

            return newnode;
        }
        public static void preorder(Node root){
            if(root ==null){
                return ;
            }
            System.out.print(root.data);
            preorder(root.left);
            preorder(root.right);
        }
        public static void inorder(Node root){
            if(root==null){
                return;
            }
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
        }
        public static void postorder(Node root){
            if(root==null){
                return;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data+" ");
        }
        public static void levelorder(Node root){
            if(root==null){
                return;
            }
            Queue<Node> q=new LinkedList<>();
            q.add(root);
            q.add(null);
            while (!q.isEmpty()) {
                Node currNode =q.remove();
                if(currNode==null){
                    System.out.println();
                    if (q.isEmpty()) {
                        break;   
                    }else{
                        q.add(null);
                    }
                }else{
                    System.out.print(currNode.data+" ");
                    if(currNode.left !=null){
                        q.add(currNode.left);
                    }
                    if(currNode.right !=null){
                        q.add(currNode.right);
                    }
                }
                
            }
        }
        public static int height(Node root){
            if(root==null){
                return 0;
            }
            int leftnode=height(root.left);
            int rightnode=height(root.right);
            int height=Math.max(leftnode,rightnode)+1;
            return height;
        }
        public static int nodecount(Node root){
            if(root==null){
                return 0;
            }
            int leftcount=nodecount(root.left);
            int rightcount=nodecount(root.right);
            int count=(leftcount+rightcount)+1;
            return count;
        }
        public static int nodesum(Node root){
            if(root==null){
                return 0;
            }
            int leftsum=nodesum(root.left);
            int rightsum=nodesum(root.right);
            return leftsum+rightsum+root.data;
        }
    }
    public static void main(String[] args) {
        int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        binarytree tree=new binarytree();
        Node root=tree.buildtree(nodes);
        // System.out.println(root.data);
        tree.preorder(root);
        System.out.println(" ");
        tree.inorder(root);
        System.out.println(" ");
        tree.postorder(root);
        System.out.println(" ");
        tree.levelorder(root);
        System.out.println();
        System.out.println(tree.height(root));
        System.out.println();
        System.out.println(tree.nodecount(root));
        System.out.println();
        System.out.println(tree.nodesum(root));
    }
}