package com.neet250.com;

import java.util.ArrayList;
import java.util.List;

import javax.xml.stream.events.Characters;

public class I_Backtracking {

	// subset - iterative
	public static List<List<Integer>> findSubsets(int[] nums){
		
		List<List<Integer>> result = new ArrayList<>();
		result.add(new ArrayList<>());
		
		for(int num : nums) {
			int size = result.size();
			for(int i=0; i<size; i++) {
				List<Integer> subset = new ArrayList<>(result.get(i));
				subset.add(num);
				result.add(subset);
			}
		}
		return result;
	}
	
	// print binary
	public static void generate(String str, int n) {
		if(str.length() == n) {
			System.out.println(str);
			return;
		}
		
		generate(str + "0", n);
		generate(str + "1", n);
	}
	
	
	// group employees - with constraint(A and C cannot be togather)
	static char[] employees = {'A', 'B', 'C', 'D', 'E', 'F'};
	public static void solve(int index, List<Character> team) {
		if(team.size() == 3) {
			System.out.println(team);
			return;
		}
		
		if(index == employees.length) {
			return;
		}
		
		char employee = employees[index];
		
		if(!(employee == 'C' && team.contains('A'))) {
			team.add(employee);
			solve(index + 1, team);
			team.remove(team.size() - 1);
		}
		solve(index + 1, team);
	}
	
	
	// group employees - without constraint
	public static void solve2(int index, List<Character> team) {
		if(team.size() == 3){
			System.out.println(team);
			return;
		}
		
		if(index == employees.length) {
			return;
		}

		char employee = employees[index];
		team.add(employee);  // take
		int currentIndex = index + 1;
		solve2(currentIndex, team); 	 // recursive call
		team.remove(team.size() - 1);// undo 
		solve2(currentIndex, team);		// don't take
	}
	
	// matrix traverse
	public static void traverseMatrix(int[][] grid) {
		for(int row=0; row<grid.length; row++){
			for(int column=0; column<grid.length; column++) {
				System.out.print(grid[row][column] + ",");
			}
			System.out.println();
		}
	}
	
	public static char[][] matrix = {{'A', 'B', 'C'}, {'D', 'E', 'F'}, {'G', 'H', 'I'}};
	public static boolean[][] visited = new boolean[3][3];
	
	// matrix dfs
	public static void dfs(int row, int col) {
		 if (row < 0 || row >= matrix.length ||
			        col < 0 || col >= matrix[0].length) {
			        return;
			    }
		 if(visited[row][col]) {
			 return;
		 }
		 visited[row][col] = true;
		System.out.println(matrix[row][col]);
		
		dfs(row-1, col);
		dfs(row+1, col);
		dfs(row, col-1);
		dfs(row, col+1);
	}
	
	public static void main(String[] args) {
		int[] nums = {1,2,3};
//		System.out.println(findSubsets(nums));
		
//		generate("", 2);
		List<Character> list = new ArrayList<>();
//		solve2(0, list);
		
		int[][] matrix = {{2,1,3},{4,7,5},{6,8,9}};
//		traverseMatrix(matrix);
		
		dfs(0,0);
	}
}
