package memorydemo;

public class GarbageCollectionDemo {

	public static void main(String[] args) {

		InsuranceRecord p1 = new InsuranceRecord(5001, "Rahul");

		InsuranceRecord p2 = new InsuranceRecord(5002, "Amit");

		InsuranceRecord p3 = new InsuranceRecord(5003, "Priya");

		// Remove reference to first object
		p1 = null;

		// Remove reference to second object
		p2 = null;

		// Request garbage collection
		System.gc();

		System.out.println("Main method completed.");
	}
}
