class Car{
	String make;
	String model;
	int year;
	
	Car(String mk, String md, int yr){
		make= mk;
		model= md;
		year= yr;
	}
    void displayDetails(){
	     System.out.println( "The make is" + make + "The model is" + model + "year is" + year);
	}
	public static void main(String [] args)
	{
		Car c1 = new Car("a", "b", 2025);
		
		c1.displayDetails();
	}
}