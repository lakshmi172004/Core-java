class Government{

	String governmentName;
	int governmentId;

	Policy policy;

	public void getGovernmentDetails(){
		this.policy.getPolicyDetails();
		System.out.println("Government Name : " + governmentName);
		System.out.println("Government Id : " + governmentId);
	}
}