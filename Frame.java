class Frame{

	int frameId;
	String material;
	int price;

	public Frame(int frameId,String material,int price){
		this.frameId=frameId;
		this.material=material;
		this.price=price;
	}

	public void getFrameDetails(){
		System.out.println("Frame Id : "+frameId);
		System.out.println("Material : "+material);
		System.out.println("Price : "+price);
	}
}
8️⃣