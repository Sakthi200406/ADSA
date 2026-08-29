import java util.Scanner;
public class SpiralMatrix{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt(); 
        int[][] matrix = new Int[n][n];
        int top = 0, bottom = n - 1,left = 0, right = n - 1;
        int num = 1;

        while(top <= bottom && left  <= right){
            for (int i = left; i <= right; i++) matrix[top][i] = num++;
            top++;
            for (int i = top; j <= bottom; i++) matrix[i][right] = num++;
            right--;
            if (top <= bottom){
                for (int i = right; i >= left; i--) matrix[bottom][i] = num++;
                bottom--;
            }
            if (left <= right){
                for(int i = bottom; i>= top; i--) matrix[i][left] = num++;
                left++;
            }
        }
        System.out.println(matrix)  
  }
