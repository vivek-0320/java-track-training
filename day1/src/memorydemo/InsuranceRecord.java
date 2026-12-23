package memorydemo;

class InsuranceRecord {

	int policyNumber;
	String customerName;

	InsuranceRecord(int policyNumber, String customerName) {

		this.policyNumber = policyNumber;
		this.customerName = customerName;

		System.out.println("Policy object created: " + policyNumber);
	}

	// Called when object becomes eligible for GC
	@Override
	protected void finalize() throws Throwable {

		System.out.println("Finalization requested for policy: " + policyNumber);
	}
}