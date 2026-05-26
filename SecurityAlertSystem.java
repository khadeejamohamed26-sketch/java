class SecurityAlertSystem{
	int alertID;
	String threatType;
	String severityLevel;
	
	SecurityAlertSystem(int id, String type, String secLevel){
		alertID= id;
		threatType = type;
		severityLevel= secLevel;
	}
	void displayAlert(){
		System.out.println("The alert Id is: " + alertID + "The threat type is: " + threatType + "Aeverity level " + severityLevel);
		
	}
	public static void main(String [] args)
	{
		SecurityAlertSystem alert1= new SecurityAlertSystem(101, "Intruder" , "High");
		SecurityAlertSystem alert2= new SecurityAlertSystem(102, "Worm", "low");
		
		alert1.displayAlert();
		alert2.displayAlert();
	}
}