public class Mobile{
	String model;
	
	void displayModel(){
		System.out.println("Model: "+ model);
	}
	
	public static void main(String[] args){
		Mobile m= new Mobile();
		m.model="Samsung";
		m.displayModel();
	}
	
	
}