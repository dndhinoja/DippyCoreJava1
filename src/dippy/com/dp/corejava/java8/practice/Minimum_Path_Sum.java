package dippy.com.dp.corejava.java8.practice;
//Input: grid = [[1,3,1],[1,5,1],[4,2,1]]
//Output: 7
//Explanation: Because the path 1 → 3 → 1 → 1 → 1 minimizes the sum.
public class Minimum_Path_Sum {
    public static void main(String[] args) {
        Minimum_Path_Sum minimum_path_sum = new Minimum_Path_Sum();

        int[][] grid = {{1,3,1}, {1,5,1}};
        minimum_path_sum.minPathSum(grid);
    }

    public int minPathSum(int[][] grid){
        int k = 0, i=0, j=0;
        int i_Length = grid.length;
        int j_length = grid[0].length;
        int sum = 0;

        while(k<j_length){
            if(k>0){

            }
            while(i<i_Length) {
                sum = sum + grid[i][j];
                i++;
            }
            i--;
            j++;
            while (j<j_length){
                sum = sum + grid[i][j];
                j++;
            }
            k++;
            i=0;j=0;
        }
        return sum;
    }
}
