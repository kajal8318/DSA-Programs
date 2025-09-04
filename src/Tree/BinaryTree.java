package Tree;

import java.util.Scanner;

public class BinaryTree {
    public BinaryTree() {
    }

    private class Node {
        int value;
        Node left;
        Node right;

        public Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    // Insert elements in the tree
    public void populated(Scanner scanner) {
        System.out.print("Enter the root element: ");
        int value = scanner.nextInt();
        root = new Node(value);
        populated(scanner, root);
    }

    private void populated(Scanner scanner, Node node) {
        System.out.print("Do you want to enter the left of " + node.value + "? (true/false): ");
        boolean left = scanner.nextBoolean();
        if (left) {
            System.out.print("Enter the left of " + node.value + ": ");
            int value = scanner.nextInt();
            node.left = new Node(value);
            populated(scanner, node.left);
        }

        System.out.print("Do you want to enter the right of " + node.value + "? (true/false): ");
        boolean right = scanner.nextBoolean();
        if (right) {
            System.out.print("Enter the right of " + node.value + ": ");
            int value = scanner.nextInt();
            node.right = new Node(value);
            populated(scanner, node.right);
        }
    }

    public void display() {
        display(root, "", true);
    }

    private void display(Node node, String indent, boolean isRight) {
        if (node == null) return;

        System.out.println(indent + (isRight ? "└── " : "├── ") + node.value);
        String newIndent = indent + (isRight ? "    " : "│   ");
        display(node.left, newIndent, false);
        display(node.right, newIndent, true);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BinaryTree tree = new BinaryTree();
        tree.populated(scanner);
        tree.display();
    }
}
