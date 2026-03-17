class Policy{

	int policyId;
	String policyName;
	String type;

	public Policy(int policyId,String policyName,String type){
		this.policyId=policyId;
		this.policyName=policyName;
		this.type=type;
	}

	public void getPolicyDetails(){
		System.out.println("Policy Id : "+policyId);
		System.out.println("Policy Name : "+policyName);
		System.out.println("Type : "+type);
	}
}