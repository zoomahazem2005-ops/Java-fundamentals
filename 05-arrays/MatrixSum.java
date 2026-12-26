import java.util.Scanner;
public class MatrixSum{
	static Scanner input= new Scanner(System.in);
	public static void main(String[] args){
		int[][]matrix=new int [3][3];
		fillArray(matrix);
		System.out.println("Array filled");
		System.out.println("Array will be printed");
		printArray(matrix);
		System.out.println();
		System.out.println("The array will be summed");
		int total=sumArray(matrix);
		System.out.println("The sum of the values of the matrix is "+total);
	}
		public static void fillArray (int[][] list){
			for(int row=0;row<list.length;row++)
				for(int col=0;col<list[0].length;col++){
				System.out.println("Enter value of row no. "+(row+1)+" and col no."+(col+1));
				 list[row][col]=input.nextInt();
				}
		}
		public static void printArray(int[][] list){
			for(int row=0;row<list.length;row++){
				for(int col=0;col<list[0].length;col++){
					System.out.print(list[row][col]+"\t");
				}
				System.out.println();
			}
		}
		public static int sumArray(int[][] list){
			int sum=0;
			for(int row=0;row<list.length;row++){
				for(int col=0;col<list[0].length;col++){
				sum+=list[row][col];
				}
			}
			return sum;
		}
}
