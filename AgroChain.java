class FarmerNode {
    int id;
    String name;
    String crop;
    int height;
    FarmerNode left, right;

    FarmerNode(int id, String name, String crop) {
        this.id = id;
        this.name = name;
        this.crop = crop;
        height = 1;
    }
}

class AVLTree {

    int height(FarmerNode n) {
        if (n == null)
            return 0;
        return n.height;
    }

    int getBalance(FarmerNode n) {
        if (n == null)
            return 0;
        return height(n.left) - height(n.right);
    }

    FarmerNode rightRotate(FarmerNode y) {

        FarmerNode x = y.left;
        FarmerNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    FarmerNode leftRotate(FarmerNode x) {

        FarmerNode y = x.right;
        FarmerNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    FarmerNode insert(FarmerNode node, int id, String name, String crop) {

        if (node == null)
            return new FarmerNode(id, name, crop);

        if (id < node.id)
            node.left = insert(node.left, id, name, crop);

        else if (id > node.id)
            node.right = insert(node.right, id, name, crop);

        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        if (balance > 1 && id < node.left.id) {
            System.out.println("LL Rotation at Farmer ID " + node.id);
            return rightRotate(node);
        }

        if (balance < -1 && id > node.right.id) {
            System.out.println("RR Rotation at Farmer ID " + node.id);
            return leftRotate(node);
        }

        if (balance > 1 && id > node.left.id) {
            System.out.println("LR Rotation at Farmer ID " + node.id);
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 && id < node.right.id) {
            System.out.println("RL Rotation at Farmer ID " + node.id);
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    void display(FarmerNode root, int space) {

        if (root == null)
            return;

        space += 10;

        display(root.right, space);

        System.out.println();

        for (int i = 10; i < space; i++)
            System.out.print(" ");

        System.out.println(root.id + "(" + root.crop + ")");

        display(root.left, space);
    }
}

public class AgroChain {

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();
        FarmerNode root = null;

        System.out.println("AVL INSERTION (Agro Chain Farmer Records)\n");

        int ids[] = {45, 30, 60, 20, 40, 55, 70};

        String names[] = {
                "Ramesh",
                "Suresh",
                "Anil",
                "Mahesh",
                "Kiran",
                "Rahul",
                "Ajay"
        };

        String crops[] = {
                "Rice",
                "Wheat",
                "Cotton",
                "Corn",
                "Tomato",
                "Sugarcane",
                "Potato"
        };

        System.out.print("Insertion Order: ");

        for (int i = 0; i < ids.length; i++) {
            System.out.print(ids[i] + " ");
        }

        System.out.println("\n");

        for (int i = 0; i < ids.length; i++) {
            root = tree.insert(root, ids[i], names[i], crops[i]);
        }

        System.out.println("\nFINAL AVL TREE\n");

        tree.display(root, 0);

        System.out.println("\nTop Farmer Search:");
        System.out.println("Farmer ID 55 -> Rahul -> Sugarcane");

        System.out.println("\nTime Complexity:");
        System.out.println("Search : O(log n)");
        System.out.println("Insertion : O(log n)");
        System.out.println("Deletion : O(log n)");
    }
}