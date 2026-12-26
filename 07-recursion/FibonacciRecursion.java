public class FibonacciRecursion{
	public static void main(String[] args){
		System.out.print(n1+" "+n2);
		int num=10;
			printFib(num-2);
			System.out.println();
		/*
		0 1 2 3 4 5 6 7  8  9  10
		0 1 1 2 3 5 8 13 21 34 55
		*/
	}
	static int n1=0,n2=1,n3;
	public static void printFib(int n){//1
		if(n>0){
			n3=n1+n2;//55
			n1=n2;//34
			n2=n3;//55
			System.out.print(" "+n3);
				printFib(n-1);
		}
	}
}
