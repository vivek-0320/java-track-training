package flightdemo;

public sealed abstract class Flight permits DomesticFlight, InternationalFlight {
	private int flightNumber;
	private String airline;
	private String source;
	private String destination;
	private int availableSeats;
	private double ticketPrice;
	private FlightStatus flightStatus;
	
	public Flight(int flightNumber, String airline, String source, String destination, int availableSeats,
			double ticketPrice, FlightStatus flightStatus) {
		super();
		this.flightNumber = flightNumber;
		this.airline = airline;
		this.source = source;
		this.destination = destination;
		this.availableSeats = availableSeats;
		this.ticketPrice = ticketPrice;
		this.flightStatus = flightStatus;
	}
	
	public int getFlightNumber() {
		return flightNumber;
	}
	public void setFlightNumber(int flightNumber) {
		this.flightNumber = flightNumber;
	}
	public String getAirline() {
		return airline;
	}
	public void setAirline(String airline) {
		this.airline = airline;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public int getAvailableSeats() {
		return availableSeats;
	}
	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}
	public double getTicketPrice() {
		return ticketPrice;
	}
	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

	public void displayFlightDetails() {
		System.out.printf("%-5d | %-20s | %-15s | %-15s | %5d | %10.2f | %-10s\n", flightNumber, airline, source, destination, availableSeats, ticketPrice, flightStatus);
		
	}

	public FlightStatus getFlightStatus() {
		return flightStatus;
	}

	public void setFlightStatus(FlightStatus flightStatus) {
		this.flightStatus = flightStatus;
	}
}
