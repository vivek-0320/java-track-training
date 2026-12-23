package flightdemo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {
		List<Flight> flights = new ArrayList<>();
		flights.add(new DomesticFlight(101, "IndiGo", "Delhi", "Mumbai", 150, 5000.0, FlightStatus.SCHEDULED));
		flights.add(new InternationalFlight(201, "Emirates", "Dubai", "New York", 200, 15000.0, FlightStatus.DELAYED));
		flights.add(new DomesticFlight(102, "IndiGo", "Mumbai", "Chennai", 100, 4000.0, FlightStatus.CANCELLED));
		flights.add(
				new InternationalFlight(202, "Qatar Airways", "Doha", "London", 180, 12000.0, FlightStatus.BOARDING));
		flights.add(new DomesticFlight(103, "Air India", "Kolkata", "Hyderabad", 120, 4500.0, FlightStatus.DEPARTED));
		flights.add(new InternationalFlight(203, "Qatar Airways", "Singapore", "Mumbai", 220, 18000.0,
				FlightStatus.SCHEDULED));

		flights.forEach(f -> {
			String flightInfo = """
					=== Flight Details====
					Flight Number\t: %d
					Airline\t\t: %s
					Source\t\t: %s
					Destination\t: %s
					Ticket Price	: %.2f
					Status\t\t: %s

					""".formatted(f.getFlightNumber(), f.getAirline(), f.getSource(), f.getDestination(),
					f.getTicketPrice(), f.getFlightStatus());
			System.out.println(flightInfo);
		});
//		flights.forEach(flight -> flight.displayFlightDetails());
//		System.out.println(
//				"====================================================================================================");

//		flights.sort((f1, f2) -> Double.compare(f1.getTicketPrice(), f2.getTicketPrice()));
//		
//		flights.forEach(flight -> flight.displayFlightDetails());

//		Set<String> uniqueDestinations = new HashSet<>();
//		flights.forEach(flight -> uniqueDestinations.add(flight.getDestination()));
//		System.out.println("Unique Destinations: " + uniqueDestinations);

//		List<Flight> flightLessThan10K = flights.stream().filter(flight -> flight.getTicketPrice() < 10000).toList();
//		System.out.println("\nFlights with ticket price less than 10,000:");
//		flightLessThan10K.forEach(f -> System.out.printf("%-20s | %-15s\n", f.getAirline(), f.getTicketPrice()));
//
//		int countScheduledFlights = (int) flights.stream()
//				.filter(flight -> flight.getFlightStatus() == FlightStatus.SCHEDULED).count();
//		System.out.println("\nNumber of scheduled flights: " + countScheduledFlights);
//
//		Flight highestPricedFlight = flights.stream()
//				.max((f1, f2) -> Double.compare(f1.getTicketPrice(), f2.getTicketPrice())).orElse(null);
//		System.out.println("\nFlight with the highest ticket price:");
//		if (highestPricedFlight != null) {
//			System.out.printf("%-20s | %-15s\n", highestPricedFlight.getAirline(),
//					highestPricedFlight.getTicketPrice());
//		}
//
//		Map<FlightStatus, List<Flight>> flightsByStatus = flights.stream()
//				.collect(Collectors.groupingBy(Flight::getFlightStatus));
//		flightsByStatus.forEach((status, flightList) -> {
//			System.out.println("\nFlights with status " + status + ":");
//			flightList.forEach(
//					flight -> System.out.printf("%-20s | %-15s\n", flight.getAirline(), flight.getDestination()));
//		});
//
//		boolean checkCancelledFlights = flights.stream()
//				.anyMatch(flight -> flight.getFlightStatus() == FlightStatus.CANCELLED);
//		System.out.println("\nFlights Cancelled: " + checkCancelledFlights);

//		List<Flight> flightsDeparingMumbai = flights.stream().filter(f -> f.getSource().equalsIgnoreCase("mumbai"))
//				.toList();
//		System.out.println("\nFlights Departing Mumbai: ");
//		flightsDeparingMumbai.forEach(f -> f.displayFlightDetails());

//		List<Flight> result = flights.stream()
//				.filter(f -> f.getTicketPrice() >= 5000 && f.getTicketPrice() <= 20000)
//				.toList();
//		System.out.println("\nFlights with Ticket Price 5k - 20k: ");
//		result.forEach(f -> f.displayFlightDetails());

//		List<Flight> result = flights.stream()
//				.sorted(Comparator.comparing(Flight::getDestination))
//				.toList();
//		System.out.println("\nFlights in sorted order (wrt to destination): ");
//		result.forEach(f -> f.displayFlightDetails());

//		Flight cheapestInternationalFlight = flights.stream().filter(f -> f instanceof InternationalFlight)
//				.min((f1, f2) -> Double.compare(f1.getTicketPrice(), f2.getTicketPrice())).orElse(null);
//		if (cheapestInternationalFlight != null) {
//			System.out.println("\nCheapest International Flight: ");
//			cheapestInternationalFlight.displayFlightDetails();
//		}

//		Map<String, Integer> groupedByAirlineCountFlights = flights.stream()
//				.collect(Collectors.groupingBy(Flight::getAirline, Collectors.summingInt(f -> 1)));
//		System.out.println("\nNumber of Flights by Airline: ");
//		groupedByAirlineCountFlights.forEach((airline, count) -> {
//			System.out.printf("%-20s | %d\n", airline, count);
//		});
//
//		System.out.println("\nBOARDING Flights: ");
//		flights.stream().filter(f -> f.getFlightStatus() == FlightStatus.BOARDING)
//				.forEach(f -> f.displayFlightDetails());
//
//		double averageDomesticTicketPrice = flights.stream().filter(f -> f instanceof DomesticFlight)
//				.map(f -> f.getTicketPrice()).reduce(0.0, (sum, price) -> sum + price)
//				/ flights.stream().filter(f -> f instanceof DomesticFlight).count();
//		System.out.println("\nAverage Domestic Flight Ticket Price: " + averageDomesticTicketPrice);
//
//		boolean checkAllTicketGT3K = flights.stream().allMatch(f -> f.getTicketPrice() > 3000);
//		System.out.println("\nAll Flight Tickets > 3000 : " + checkAllTicketGT3K);
//
//		// Find the airline operating the maximum number of flights.
//		Map<String, Long> airlineFlightCount = flights.stream()
//				.collect(Collectors.groupingBy(Flight::getAirline, Collectors.counting()));
//		String airlineWithMaxFlights = airlineFlightCount.entrySet().stream().max(Map.Entry.comparingByValue())
//				.map(Map.Entry::getKey).orElse(null);
//		System.out.println("\nAirline with Maximum Flights: " + airlineWithMaxFlights);

		Map<Integer, Flight> flightMap = new HashMap<Integer, Flight>();
		flights.forEach(f -> flightMap.put(f.getFlightNumber(), f));
//		Flight selectedFlight = flightMap.get(201);
//		if(selectedFlight != null)
//			selectedFlight.displayFlightDetails();
//		else
//			System.out.println("Flight not found");
//
//		System.out.println("With Optional");
//		Optional<Flight> myFlight = Optional.ofNullable(flightMap.get(202));
//		myFlight.ifPresentOrElse(f -> f.displayFlightDetails(), () -> System.out.println("Flight not found"));

//		Optional<Flight> cheapestInternationalFlight = flights.stream().filter(f -> f instanceof InternationalFlight)
//				.min((f1, f2) -> Double.compare(f1.getTicketPrice(), f2.getTicketPrice()));
//		String res = cheapestInternationalFlight.map(f -> f.getAirline() + "\nTicket Price: " + f.getTicketPrice())
//				.orElse("Flight Not Found");
//		System.out.println(res);
	}

}
