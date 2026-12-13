package com.neet250.com;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class TreeNode{
	int val;
	TreeNode left;
	TreeNode right;
	
	public TreeNode() {}
	public TreeNode(int val) {
		this.val = val;
	}
	public TreeNode(int val, TreeNode left, TreeNode right) {
		this.val = val;
		this.left = left;
		this.right = right;
	}
}

public class G_BinaryTree {

	//pre-order traversal
	public static void preorder(TreeNode root) {
		if(root == null) {
			return;
		}
		
		System.out.println(root.val);
		
		preorder(root.left);
		preorder(root.right);
	}
	
	
	//in-order traversal
	public static void inorder(TreeNode root) {
		if(root == null) {
			return;
		}
		
		inorder(root.left);
		System.out.println(root.val);
		inorder(root.right);
	}
	
	// post-order traversal
	public static void postorder(TreeNode root) {
		if(root == null) return;
		
		postorder(root.left);
		postorder(root.right);
		System.out.println(root.val);
		
	}
	
	// invert binary tree
	public static TreeNode invertTree(TreeNode root) {
		
		if(root == null) {
			return root;
		}
		TreeNode temp = root.left;
		root.left = root.right;
		root.right = temp;
		
		invertTree(root.left);
		invertTree(root.right);
		
		return root;
	}
 	
	//maximum depth of binary tree
	public static int maxDepth(TreeNode root) {
		if(root == null) {
			return 0;
		}
		int maxDepthLeft = maxDepth(root.left);
		int maxDepthRight = maxDepth(root.right);
		return 1 + Math.max(maxDepthLeft, maxDepthRight);
	}
	
	
	// is same tree
	public static boolean isSameTree(TreeNode p, TreeNode q) {
		if(p == null && q == null) return true;
		if(p == null || q == null) return false;
		if(p.val != q.val) return false; 
		return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
	}
	
	
	//Subtree of another tree
	public static boolean isSubtreeUsingPreorder(TreeNode root, TreeNode subroot) {
		String fullTree = preorderHelper(root);
		String subTree = preorderHelper(subroot);
		return fullTree.contains(subTree);
	}
	
	public static String preorderHelper(TreeNode root) {
		if(root == null) {
			return "null";
		}
		
		StringBuilder sb = new StringBuilder("^");
		sb.append(root.val);
		sb.append(preorderHelper(root.left));
		sb.append(preorderHelper(root.right));
		return sb.toString();
	}
	
	
	
	//subtree of another tree - alternate approach
	public static boolean isSubTree(TreeNode root, TreeNode subRoot) {
		if(subRoot == null) return true;
		if(root == null) return false;
		if(isSameTree(root, subRoot)) return true; // sameTree() method is defined above
		return isSubTree(root.left, subRoot) || isSubTree(root.right, subRoot);
	}
	
	
	// Lowest common ancestor - LC 235
	public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
		TreeNode current = root;
		while(current != null) {
			if(p.val < current.val && q.val < current.val) current = current.left;
			else if(p.val > current.val && q.val > current.val) current = current.right;
			else return current;
		}
		return null;
	}

	
	// Level Order Traversal
	public static List<List<Integer>> levelOrder(TreeNode root){
		
		List<List<Integer>> result = new ArrayList<>();
		
		if(root == null) {
			return result;
		}
		
		Queue<TreeNode> queue = new LinkedList<>();
		queue.offer(root);
		
		while(!queue.isEmpty()) {
			
			int levelSize = queue.size();
			
			List<Integer> currentLevel = new ArrayList<>();
			
			for(int i = 0; i < levelSize; i++) {
				
				TreeNode current = queue.poll();
				currentLevel.add(current.val);
				
				if(current.left != null) {
					queue.offer(current.left);
				}
				if(current.right != null) {
					queue.offer(current.right);
				}
			}
			result.add(currentLevel);
		}
		return result;
	}
	
	// dfs
	public static List<List<Integer>> dfs(TreeNode root){
		ArrayList<List<Integer>> result = new ArrayList<>();
		if(root == null) {
			return result;
		}
		
		Queue<TreeNode> queue = new LinkedList<>();
		queue.offer(root);
		
		while(!queue.isEmpty()) {
			int levelSize = queue.size();
			List<Integer> currentLevel = new ArrayList<>();
			for(int i=0; i<levelSize; i++) {
				TreeNode current = queue.poll();
				currentLevel.add(current.val);
				if(current.left != null) {
					queue.offer(current.left);
				}
				if(current.right != null) {
					queue.offer(current.right);
				}
			}
			result.add(currentLevel);
		}
		return result;
	}
	
	
	// valid BST 
	public static boolean isValidBST(TreeNode root) {
		return valid(root, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
	}
	
	private static boolean valid(TreeNode node, double left, double right) {
		if(node == null) {
			return true;
		}
		System.out.println(left + "<" + node.val + "<" + right);
		if(!(node.val < right && node.val > left)) {
			return false;
		}
		return valid(node.left, left, node.val) &&
		valid(node.right, node.val, right);
	}
	
	//Construct Binary Tree from inorder and preorder array
	public static TreeNode buildTree(int[] preorder, int[] inorder) {
		
		if(preorder.length == 0 || inorder.length == 0) {
			return null;
		}
		
		List<Integer> preorderList = new ArrayList<>();
		List<Integer> inorderList = new ArrayList<>();
	
		List<Integer> leftPreorder = new ArrayList<>();
		List<Integer> leftInorder = new ArrayList<>();
				
		List<Integer> rightPreorder = new ArrayList<>();
		List<Integer> rightIneorder = new ArrayList<>();
		
		for(int x : preorder) {
			preorderList.add(x);
		}
		
		for(int x : inorder) {
			inorderList.add(x);
		}
		
		TreeNode root = new TreeNode(preorderList.get(0));
		
		int rootIndex = inorderList.indexOf(root.val);
	
		// LEFT PREORDER
		for(int i=0; i<rootIndex; i++) {
			leftPreorder.add(preorderList.get(i+1));
		}
		
		// LEFT INORDER
		for(int i=0; i<rootIndex; i++) {
			leftInorder.add(inorderList.get(i));
		}
		
		// RIGHT PREORDER
		for(int i=rootIndex+1; i<preorderList.size(); i++) {
			rightPreorder.add(preorderList.get(i));
		}
		
		// RIGHT INORDER
		for(int i=rootIndex+1; i<inorderList.size(); i++) {
			rightIneorder.add(inorderList.get(i));
		}
		
		int[] LP = new int[leftPreorder.size()];
		int[] LI = new int[leftInorder.size()];
		
		for(int i=0; i<leftPreorder.size(); i++) {
			LP[i] = leftPreorder.get(i);
		}
		
		for(int i=0; i<leftInorder.size(); i++) {
			LI[i] = leftInorder.get(i);
		}
		
		
		int[] RP = new int[rightPreorder.size()];
		int[] RI = new int[rightIneorder.size()];
		
		for(int i=0; i<rightPreorder.size(); i++) {
			RP[i] = rightPreorder.get(i);
		}
		
		for(int i=0; i<rightIneorder.size(); i++) {
			RI[i] = rightIneorder.get(i);
		}
		
	
		root.left = buildTree(LP, LI);
		root.right = buildTree(RP, RI);
		
		return root;
	}
	
	public static void main(String[] args) {
		TreeNode root = new TreeNode(1);
		
		root.left = new TreeNode(2);
		root.right = new TreeNode(3);
		
		root.left.left = new TreeNode(4);
		root.left.right = new TreeNode(5);
		
		// subtree
		TreeNode root2 = new TreeNode(2);
		
		root2.left = new TreeNode(4);
		root2.right = new TreeNode(5);
		
		TreeNode r1 = new TreeNode(12);
		TreeNode r2 = new TreeNode(2);
		
//		System.out.println(isSubtree(r1, r2));
		
//		System.out.println(dfs(root));
		
		//valid bst test
		
		TreeNode root3 = new TreeNode(5);
		
		root3.left = new TreeNode(3);
		root3.right = new TreeNode(7);
		
		root3.right.left = new TreeNode(4);
		root3.right.right = new TreeNode(8);
		
//		System.out.println(isValidBST(root3));
		
		// Reconstruct Binary Tree
		int[] preorder = {1,2,3,4};
		int[] inorder = {2,1,3,4};
		
		
		TreeNode root4 = buildTree(preorder, inorder);
		
		System.out.println(root4.val);
	}

}
