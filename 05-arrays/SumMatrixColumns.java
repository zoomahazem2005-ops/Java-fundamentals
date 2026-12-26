import java.util.Scanner;
public class SumMatrixColumns{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		int arr[][]=new int[10][10];
		for(int j=0;j<arr[0].length;j++){
			int total=0;
			for(int i=0;i<arr.length;i++)
			total+=arr[i][j];
			System.out.println("Sum for columns "+j+" is "+total);
		}
	}
}
