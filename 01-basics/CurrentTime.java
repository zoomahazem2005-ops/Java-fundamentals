public class CurrentTime{
	public static void main (String[] args){
		long timeMills= System.currentTimeMillis();
		long seconds = timeMills /1000;
		long cSeconds= seconds%60;
		long min =seconds/60;
		long cMin = min% 60;
		long hours= min /60;
		long cHours = hours % 12;
		System.out.println("Current time is: "+cHours+":"+cMin+":"+cSeconds+" GMT");
	}
}
