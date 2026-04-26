public class AddEven {
	public static void main(String[] args){
		
		int i= 1;
		int sum=0;
		
		while ( i<=100){
			if(i%2==0){
				sum=sum+1;
			}
			i++;
		}
		System.out.println("Sum of all even numbers from 1 to 100 is: " + sum);
	}
}