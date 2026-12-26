import java.util.Scanner;
public class SearchInArray{
	static Scanner input =new Scanner (System.in);
	public static void main(String[] args){
		System.out.println("Enter size of array");
		int size,searchedId;
		size =input.nextInt();
		int [] ids=new int[size];
		fillArray(ids);
		printArray(ids);
		System.out.println("Enter the id to search for");
		searchedId=input.nextInt();
		int returnedindex = searchArray(ids,searchedId);
		if (returnedindex>=0)
			System.out.println("The item is found");
		else
			System.out.println("item is not found");

	}
	public static void fillArray(int[] list){
		for(int i=0;i<list.length;i++){
		System.out.println("Enter the value No. "+(i+1));
		list[i]=input.nextInt();
		}
	}
	public static void printArray(int[] list){
		for(int i=0;i<list.length;i++){
		System.out.println(list[i]);
		}
	}
	public static int searchArray(int[] list, int target){
		for(int i=0;i<list.length;i++){
			if (list[i]==target)
				return i;
		}
		return -1;
	}

}

