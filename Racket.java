class Racket{

	String brand;
	String color;
	String material;
	double weight;
	int price;
	String sportType;
	int gripSize;
	boolean isProfessional;
	double length;
	String country;

	Racket(){

	}

	Racket(String brand,String color,String material,double weight,int price,String sportType,int gripSize,boolean isProfessional,double length,String country){
		this.brand = brand;
		this.color = color;
		this.material = material;
		this.weight = weight;
		this.price = price;
		this.sportType = sportType;
		this.gripSize = gripSize;
		this.isProfessional = isProfessional;
		this.length = length;
		this.country = country;
	}
}