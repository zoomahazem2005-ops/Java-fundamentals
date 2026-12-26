public class PrintCharsRange{
	public static void main(String[] args){
		printChars('1','Z',10);
	}
	public static void printChars(char c1,char c2, int numberPerLine){
		int count=1;
		for(char i=c1;i<=c2;i++){
			System.out.print(i+" ");
			if (count% numberPerLine==0)
				System.out.println();
			count++;
		}
	}
}

