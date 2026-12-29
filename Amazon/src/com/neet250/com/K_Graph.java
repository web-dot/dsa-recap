package com.neet250.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.text.Highlighter.Highlight;

class GraphNode{
	public int val;
	public List<GraphNode> neighbors;
	
	public GraphNode(){
		this.val = 0;
		this.neighbors = new ArrayList<GraphNode>();
	}
	
	public GraphNode(int _val) {
		this.val = _val;
		this.neighbors = new ArrayList<GraphNode>();
	}
	
	public GraphNode(int _val, ArrayList<GraphNode> _neighbors) {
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
	public static Map<GraphNode, GraphNode> map = new HashMap<>();
	public static GraphNode cloneGraph(GraphNode node) {
		
		if(node == null) {
			return null;
		}
		
		if(map.containsKey(node)) {
			return map.get(node);
		}
		
		GraphNode clone = new GraphNode(node.val);
		
		map.put(node, clone);
		
		for(GraphNode neighbour : node.neighbors) {
			GraphNode clonedNeighbor = cloneGraph(neighbour);
			clone.neighbors.add(clonedNeighbor);
		}
		return clone;
	}
	
	
	public boolean canFinish(int numCourses, int[][] prerequisites) {
		
		List<List<Integer>> graph = new ArrayList<>();
		
		for(int i=0; i<numCourses; i++) {
			graph.add(new ArrayList<>());
		}
		return false;
	}
	
	
	// Pacific Atlantic
	public static List<List<Integer>> pacificAtlantic(int[][] heights){
		
		Set<String> pacific = new HashSet<>();
		Set<String> atlantic = new HashSet<>();
		
		int rows = heights.length;
		int cols = heights[0].length;
		
		for(int i=0; i<cols; i++) {
			dfsPacificAtlantic(0, i, heights, pacific, heights[0][i]);
			dfsPacificAtlantic(rows-1, i, heights, atlantic, heights[rows-1][i]);
		}
		
		for(int i=0; i<rows; i++) {
			dfsPacificAtlantic(i, 0, heights, pacific, heights[i][0]);
			dfsPacificAtlantic(i, cols-1, heights, atlantic, heights[i][cols-1]);
		}
		System.out.println(pacific);
		System.out.println(atlantic);
		List<List<Integer>> result = new ArrayList<>();
		for(int i=0; i<rows; i++) {
			for(int j=0; j<cols; j++) {
				if(pacific.contains(i+","+j) && atlantic.contains(i+","+j)) {
					List<Integer> list = new ArrayList<>();
					list.add(i);
					list.add(j);
					result.add(list);
				}
			}
		}
		return result;
	}
	
	public static void dfsPacificAtlantic(int row, int col, int[][] heights, Set<String> visit, int prevHeight) {
		if(row < 0 || row >= heights.length || col < 0 || col >= heights[0].length
				|| visit.contains(row+","+col) || heights[row][col] < prevHeight) {
			return;
		}
		visit.add(row + "," + col);
		dfsPacificAtlantic(row + 1, col, heights, visit, heights[row][col]);
		dfsPacificAtlantic(row - 1, col, heights, visit, heights[row][col]);
		dfsPacificAtlantic(row, col + 1, heights, visit, heights[row][col]);
		dfsPacificAtlantic(row, col - 1, heights, visit, heights[row][col]);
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
		
		
		// for pacific atlantic
		int[][] heights = {
		                  {4,2,7,3,4},
		                  {7,4,6,4,7},
		                  {6,3,5,3,6}
		};
		
		System.out.println(pacificAtlantic(heights));
	}
}
