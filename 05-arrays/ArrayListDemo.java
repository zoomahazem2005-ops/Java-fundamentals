import java.util.Scanner;
import java.util.ArrayList;
public class ArrayListDemo{
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		ArrayList<String> l1 = new ArrayList<String>();
		l1.add("Ahmed");
		l1.add("Mohamed");
		l1.add("Hussien");
		System.out.print(l1 +"\n");
		System.out.print(l1.size() +"\n");
		System.out.print(l1.get(2) +"\n");
		l1.set(1,"Hazem");
		l1.add(0,"Kamal");
		System.out.print(l1 +"\n");



	}
}
