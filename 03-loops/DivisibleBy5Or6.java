public class DivisibleBy5Or6{
	public static void main(String[] args){
		for(int i=100;i<=200;i++){
			 if (i%5==0 && i%6==0)
				continue;
			else if(i%5==0){
				System.out.print(" "+i);
			}
			else if(i%6==0){
				System.out.print(" "+i);
			}
		}
	}
}
