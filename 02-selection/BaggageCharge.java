import java.util.Scanner;
public class BaggageCharge{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		char passClass;
		double bagWeight;
		double excessWeight=0;
		double charge=-1;
		double noOfPassenger,noOfGroups;

		System.out.println("Enter the no. of groups");
		noOfGroups=input.nextDouble();
		for(int c2=1;c2<=noOfGroups;c2++){
			System.out.println("Enter the no. of passengers");
			noOfPassenger=input.nextDouble();
			int c1=1;
			while(c1<=noOfPassenger)
			{
				System.out.println("Enter passenger's class for passenger No. "+c1);
				passClass=input.next().charAt(0);
				System.out.println("Enter the bag weight ");
				bagWeight=input.nextInt();
				switch(passClass){
					case 'f':
					case 'F':
						if(bagWeight>30){
							excessWeight=bagWeight-30;
							charge=excessWeight*10;
						}
					break;
					case 'b':
					case 'B':
						if(bagWeight>25){
							excessWeight=bagWeight-25;
							charge=excessWeight*10;
						}
						break;
					case 'e':
					case 'E':
						if(bagWeight>20){
							excessWeight=bagWeight-20;
							charge=excessWeight*10;
						}
						break;
						default:
							System.out.println("not valid");
							break;
				}
				c1++;
				System.out.println("You may pay "+charge);
			}
		}
	}
}
