package Tree;

import java.util.LinkedList;
import java.util.Queue;

class Preorder{
    public static class Node {
        int data;
        Node left;
        Node right;

        Node(int d) {
            this.data = d;
            this.left = null;
            this.right = null;
        }

    }
        static class BinaryTree{

           static int idx=-1;
            static Node builtree(int node[]){
                idx++;
                if(idx >= node.length ||node[idx]==-1){
                    return null;
            }
                Node newNode=new Node(node[idx]);
                newNode.left=builtree(node);
                newNode.right=builtree(node);
            return  newNode;
            }

        }


    static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+ " ");
        preorder(root.left);
        preorder(root.right);
    }
    static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+ " ");

       inorder(root.right);
    }
    static void postorder(Node root){
        if(root==null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+ " ");

    }
    public static void levelorder(Node root){
        if(root==null){
            return;
        }else {
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);
            while(!q.isEmpty()){
                Node currentNode=q.remove();
                if(currentNode==null) {
                    System.out.println();
                    if (q.isEmpty()) {
                        break;
                    } else {
                        q.add(null);
                    }
                }else{
                    System.out.print(currentNode.data+" ");
                    if(currentNode.left!=null){
                        q.add(currentNode.left);
                    }
                    if(currentNode.right!=null){
                        q.add(currentNode.right);
                    }
                }

            }
        }
    }



    public static void main(String[] args) {
        BinaryTree tree=new BinaryTree();
        int[] node={1,3,4,-1,-1,-1,7,-1,9,-1, 2 , 4,-1};
       Node root= tree.builtree(node);
        System.out.println(root.data);
//        preorder(root);
//        System.out.println();
//        inorder(root);
//        System.out.println();
//        postorder(root);
//        System.out.println();
        levelorder(root);

    }

}