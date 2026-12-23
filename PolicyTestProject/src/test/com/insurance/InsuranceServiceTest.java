package test.com.insurance;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import main.com.insurance.InsurancePolicy;
import main.com.insurance.InsuranceService;
import main.com.insurance.InsuranceServiceImpl;

public class InsuranceServiceTest {

	private InsuranceService service;
	private static String defaultCustomerName;
	private static double defaultSumInsured;

	@BeforeAll
	static void initAll() {
		defaultCustomerName = "Test Customer";
		defaultSumInsured = 500000.0;
		System.out.println("=== Initializing InsuranceService Test Suite ===");
	}

	@BeforeEach
	void setup() {
		service = new InsuranceServiceImpl();
		service.addPolicy(new InsurancePolicy(101, "Aarav Sharma", 24, 500000.0, true));
		service.addPolicy(new InsurancePolicy(102, "Priya Nair", 35, 800000.0, true));
		service.addPolicy(new InsurancePolicy(103, "Rajesh Verma", 50, 1500000.0, true));
	}

	@AfterEach
	void tearDown(TestInfo testInfo) {
		System.out.println("Completed test: " + testInfo.getDisplayName());
	}

	@AfterAll
	static void tearDownAll() {
		System.out.println("=== InsuranceService Test Suite Completed ===");
	}

	// task 2

	@Test
	@DisplayName("Should successfully add a new policy")
	void testAddPolicy() {
		InsurancePolicy newPolicy = new InsurancePolicy(104, "Sneha Kulkarni", 29, 700000.0, true);
		service.addPolicy(newPolicy);

		assertEquals(4, service.getPolicyCount());
		assertNotNull(service.getPolicy(104));
		assertEquals("Sneha Kulkarni", service.getPolicy(104).getCustomerName());
	}

	@Test
	@DisplayName("Should retrieve an existing policy by ID")
	void testGetPolicyById() {
		InsurancePolicy policy = service.getPolicy(102);

		assertNotNull(policy);
		assertEquals(102, policy.getPolicyId());
		assertEquals("Priya Nair", policy.getCustomerName());
		assertEquals(35, policy.getAge());
	}

	@Test
	@DisplayName("Should retrieve all policies")
	void testGetAllPolicies() {
		List<InsurancePolicy> allPolicies = service.getAllPolicies();

		assertNotNull(allPolicies);
		assertEquals(3, allPolicies.size());
	}

	@Test
	@DisplayName("Should return the exact total number of policies")
	void testGetPolicyCount() {
		assertEquals(3, service.getPolicyCount());
	}

	@Test
	@DisplayName("Should cancel an existing active policy")
	void testCancelPolicy() {
		InsurancePolicy policy = service.getPolicy(101);
		assertTrue(policy.isActive());

		service.cancelPolicy(101);

		assertFalse(service.getPolicy(101).isActive());
	}

	// task 3

	@ParameterizedTest(name = "Age={0}, SumInsured={1} -> Expected Premium={2}")
	@CsvSource({ "22, 500000, 4500.0", "35, 500000, 5000.0", "50, 500000, 6000.0", "35, 1500000, 5750.0",
			"50, 1500000, 6750.0", "22, 1500000, 5250.0" })
	@DisplayName("Should calculate premium accurately across age and sum insured combinations")
	void testCalculatePremium(int age, double sumInsured, double expectedPremium) {
		int testPolicyId = 200;
		service.addPolicy(new InsurancePolicy(testPolicyId, defaultCustomerName, age, sumInsured, true));

		double actualPremium = service.calculatePremium(testPolicyId);

		assertEquals(expectedPremium, actualPremium, 0.01);
	}

	// task 4

	@Test
	@DisplayName("Should throw IllegalArgumentException when adding a null policy")
	void testAddNullPolicy() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.addPolicy(null));
		assertEquals("Policy cannot be null", ex.getMessage());
	}

	@Test
	@DisplayName("Should throw IllegalArgumentException when adding a duplicate policy ID")
	void testAddDuplicatePolicyId() {
		InsurancePolicy duplicate = new InsurancePolicy(101, "Duplicate User", 30, defaultSumInsured, true);

		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.addPolicy(duplicate));
		assertEquals("Duplicate policy ID", ex.getMessage());
	}

	@Test
	@DisplayName("Should throw IllegalArgumentException when age is below 18")
	void testAddPolicyWithAgeBelow18() {
		InsurancePolicy underagePolicy = new InsurancePolicy(105, "Minor User", 17, defaultSumInsured, true);

		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> service.addPolicy(underagePolicy));
		assertEquals("Invalid customer age", ex.getMessage());
	}

	@Test
	@DisplayName("Should throw IllegalArgumentException when age is above 100")
	void testAddPolicyWithAgeAbove100() {
		InsurancePolicy overagePolicy = new InsurancePolicy(106, "Senior User", 101, defaultSumInsured, true);

		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> service.addPolicy(overagePolicy));
		assertEquals("Invalid customer age", ex.getMessage());
	}

	@Test
	@DisplayName("Should throw IllegalArgumentException when cancelling a non-existing policy")
	void testCancelNonExistingPolicy() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.cancelPolicy(999));
		assertEquals("Policy not found", ex.getMessage());
	}

	@Test
	@DisplayName("Should throw IllegalArgumentException when calculating premium for a non-existing policy")
	void testCalculatePremiumForNonExistingPolicy() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.calculatePremium(999));
		assertEquals("Policy not found", ex.getMessage());
	}

	@Test
	@DisplayName("Should throw IllegalStateException when calculating premium for a cancelled policy")
	void testCalculatePremiumAfterCancellation() {
		service.cancelPolicy(102);

		IllegalStateException ex = assertThrows(IllegalStateException.class, () -> service.calculatePremium(102));
		assertEquals("Cancelled policy cannot be calculated", ex.getMessage());
	}
}
