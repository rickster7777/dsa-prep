package Trees.Notes.Traversals;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Stack;

/*
 public List<Integer> preorderTraversal(TreeNode root) {
        
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                result.add(node.val);

                if (node.left != null)
                    queue.add(node.left);
                if (node.right != null)
                    queue.add(node.right);
            }
        }

        return result;
    }
*/

/*
Traversal	Order
Preorder	Root → Left → Right
Inorder	    Left → Root → Right
Postorder	Left → Right → Root

*/


/*
Why moving right first not left
Why push Right before Left?
A stack follows LIFO (Last In, First Out).

We want to process:
1. Root
2. Left
3. Right
Therefore:
- Push Right first.
- Push Left second.
- Left gets popped and processed first.

preorderTraversal and levelordertraversal is similar but levelordertraversal uses queue and preorder uses stack
and in preorder right is pushed first and left is pushed second but in levelorder left is added first and right is added second
*/
public class IterativeTraversal {
    public List<Integer> preorderTraversal(TreeNode root) {

        // Step 1: Initialize result and stack
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();

        // Step 2: Handle an empty tree
        if (root == null)
            return result;

        // Step 3: Push root into the stack
        stack.push(root);

        // Step 4: Process nodes until stack becomes empty
        while (!stack.isEmpty()) {

            // Remove the top node
            TreeNode curr = stack.pop();

            // Visit the node
            result.add(curr.val);

            // Step 5: Push right child first
            if (curr.right != null)
                stack.push(curr.right);

            // Step 6: Push left child second
            if (curr.left != null)
                stack.push(curr.left);
        }

        return result;
    }

    public List<Integer> inorderTraversal(TreeNode root) {

        // Step 1: Initialize result and stack
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();

        // Step 2: Handle an empty tree
        if (root == null) {
            return result;
        }

        // Step 3: Initialize current node
        TreeNode curr = root;

        // Step 4: Traverse the tree
        while (curr != null || !stack.isEmpty()) {

            // Step 5: Go left as far as possible
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            // Step 6: Process the node
            curr = stack.pop();
            result.add(curr.val);

            // Step 7: Move to the right subtree
            curr = curr.right;
        }

        return result;
    }

    /*
     * Iterative Postorder Traversal in Java
     * Postorder = Left → Right → Root (LRN)

     * Unlike inorder, postorder is slightly more challenging because we must
     * process the root after both its left and right subtrees.

     * We can solve this using two stacks. This is the easiest iterative approach to
     * understand.

     * Important interview point: Postorder can also be implemented using a single stack, but it requires tracking
     * whether the right subtree has already been visited. The two-stack approach is simpler to understand and implement.
     */

    public List<Integer> postorderTraversal(TreeNode root) {

        // Step 1: Initialize result and stacks
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack1 = new Stack<>();
        Stack<TreeNode> stack2 = new Stack<>();

        // Step 2: Handle an empty tree
        if (root == null) {
            return result;
        }

        // Step 3: Push root into stack1
        stack1.push(root);

        // Step 4: Process nodes using stack1
        while (!stack1.isEmpty()) {

            TreeNode curr = stack1.pop();

            // Step 5: Push current node into stack2
            stack2.push(curr);

            // Step 6: Push left and right children
            if (curr.left != null) {
                stack1.push(curr.left);
            }

            if (curr.right != null) {
                stack1.push(curr.right);
            }
        }

        // Step 7: Pop stack2 to get postorder
        while (!stack2.isEmpty()) {
            result.add(stack2.pop().val);
        }

        return result;
    }

    //PostOrder Traversal using one stack
    public List<Integer> postorderTraversalOneStack(TreeNode root) {

        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode curr = root;
        TreeNode lastVisited = null;

        while (curr != null || !stack.isEmpty()) {

            // Go left as far as possible
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            // Peek the node on top of the stack
            curr = stack.peek();

            // If the right child is null or already visited, process the current node
            if (curr.right == null || curr.right == lastVisited) {
                result.add(curr.val);
                stack.pop();
                lastVisited = curr; // Mark this node as visited
                curr = null; // Avoid going left again
            } else {
                // Move to the right child
                curr = curr.right;
            }
        }

        return result;
    }

    //postorder traversal using collections.reverse
    public List<Integer> postorderTraversalUsingReverse(TreeNode root) {

        // This is preorder traversal but we will reverse the result at the end to get postorder.
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();

        if (root == null) {
            return result;
        }

        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode curr = stack.pop();
            result.add(curr.val);

            // Push left child first
            if (curr.left != null) {
                stack.push(curr.left);
            }

            // Push right child second
            if (curr.right != null) {
                stack.push(curr.right);
            }
        }

        // Reverse the result to get postorder
        Collections.reverse(result);
        return result;
    }

}
