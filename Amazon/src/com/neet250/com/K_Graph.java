package com.neet250.com;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Node{
	public int val;
	public List<Node> neighbors;
	
	public Node(){
		this.val = 0;
		this.neighbors = new ArrayList<Node>();
	}
	
	public Node(int _val) {
		this.val = _val;
		this.neighbors = new ArrayList<Node>();
	}
	
	public Node(int _val, ArrayList<Node> _neighbors) {
        this.val = _val;
        this.neighbors = _neighbors;
    }
}

public class K_Graph {

	
	// matrix dfs	
	public static int[][] matrix = {{1, 0, 1}, {1, 0, 0}, {0, 0, 1}};
	public static boolean[][] visited = new boolean[matrix.length][matrix[0].length];

	/**
	 * 1 0 1
	 * 1 0 0 
	 * 0 0 1
	 * */
	public static void dfsBasic(int row, int col) {
		if(row < 0 || row >= matrix.length  || col < 0 || col >= matrix[0].length
				|| visited[row][col]) {
			System.out.println("return -> " + row + ", " + col + ", ");
			return;
		}
		
		System.out.println(row + ", " + col);
		visited[row][col] = true;
		
		dfsBasic(row - 1, col); // up
		dfsBasic(row + 1, col); // down
		dfsBasic(row, col - 1); // left
		dfsBasic(row, col + 1); // right
		
	}
	
	// number of islands
	public static int numIslands(char[][] grid) {
		
		int count = 0;
		
		for(int row = 0; row < grid.length; row++) {
			for(int col = 0; col < grid[0].length; col++) {
				
				if(grid[row][col] == '1') {
					count++;
					dfs(grid, row, col);
				}
			}
		}
		
		return count;
	}
	
	private static void dfs(char[][] grid, int row, int col) {
		
		
		if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length) {
			return;
		}
		
		if(grid[row][col] == '0') {
			return;
		}
		
		grid[row][col] = '0';
		
		dfs(grid, row - 1, col);
		dfs(grid, row + 1, col);
		dfs(grid, row, col - 1);
		dfs(grid, row, col + 1);
	}
	
	
	// clone graph
	public static Map<Node, Node> map = new HashMap<>();
	public static Node cloneGraph(Node node) {
		
		if(node == null) {
			return null;
		}
		
		if(map.containsKey(node)) {
			return map.get(node);
		}
		
		Node clone = new Node(node.val);
		
		map.put(node, clone);
		
		for(Node neighbour : node.neighbors) {
			Node clonedNeighbor = cloneGraph(neighbour);
			clone.neighbors.add(clonedNeighbor);
		}
		return clone;
	}
	
	
	public boolean canFinish(int numCourses, int[][] prerequisites) {
		
		List<List<Integer>> graph = new ArrayList<>();
		
		for(int i=0; i<numCourses; i++) {
			graph.add(new ArrayList<>());
		}
	}
	
	public static void main(String[] args) {
		// basic dfs
//		for(int row = 0; row < matrix.length; row++) {
//			for(int col = 0; col < matrix[0].length; col++) {
//				dfsBasic(row, col);
//			}
//		}
		
		// number of islands
		char[][] grid = {
				{'1','1','0','0','0'},
				{'1','1','0','0','0'},
				{'0','0','1','0','0'},
				{'0','0','0','1','1'}
		};
		
		System.out.println(numIslands(grid));
		
	}
}
