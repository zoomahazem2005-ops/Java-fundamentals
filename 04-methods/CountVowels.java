import java.util.Scanner;
public class CountVowels{
	static Scanner input= new Scanner(System.in);
	public static void main(String[] args){
		System.out.println("Enter the name ");
		String name = input.nextLine();
		System.out.println("the no. of vowels is "+count(name));
	}
	public static int count(String st ){
		String stLower= st.toLowerCase();
		int count=0;
		for(int i=0;i<stLower.length();i++){
			char ch=stLower.charAt(i);
			if(ch=='a'||ch=='o'||ch=='u'||ch=='i'||ch=='e'){
				count++;
			}
		}
		return count;
	}


}
