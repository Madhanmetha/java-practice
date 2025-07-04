package encapsulation;

public class Vehicle {
	String vehicleMode;
	String colour="green";
	int nPlate;
	
	Vehicle(String vehicleMode,String colour,int nPlate){
		this.vehicleMode=vehicleMode;
		this.colour=colour;
		this.nPlate=nPlate;
	}
	void Display() {
		System.out.println("Type = "+vehicleMode);
		System.out.println("Colour = "+colour);
		System.out.println("Number Plate = "+nPlate);
		System.out.println("");
	}

	public static void main(String[] args) {
		Vehicle v=new Vehicle("Porche 911","Red",28);
		v.Display();
		Vehicle v1=new Vehicle("Lambo","Yellow",88);
		v1.Display();
	}

}
