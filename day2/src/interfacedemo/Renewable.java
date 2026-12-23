package interfacedemo;

public interface Renewable {
	public double calculateRenewPremium();

	public default void renewMessage() {
		System.out.println("Policy is eligible for renewal ");
	}

}