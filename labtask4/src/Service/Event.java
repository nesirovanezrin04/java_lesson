package Service;

import java.util.List;

public class Event {
	private int id;
	private String title;
	private double ticketPrice;
	private String location;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public double getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Event(int id, String title, double ticketPrice, String location) {
		this.id = id;
		this.title = title;
		this.ticketPrice = ticketPrice;
		this.location = location;
	}

	public static double calculate_Average_TicketPrice(List<Event>events) {
		double total=0;
		for(Event e:events) {
			total +=e.getTicketPrice();
		}
		return total/events.size();
	}
	
	public static int calculate_count_InLondon_events(List<Event>events) {
		int count =0;
		for(Event e:events) {
			if (e.getLocation().equalsIgnoreCase("London"));{
				count++;
			}
		}
		return count;
	}
	
	public static Event find_Event_ByTitle(List<Event>events, String title) {
		for(Event e:events) {
			if (e.getTitle().equalsIgnoreCase(title)) {
				return e;
			}
		}
		return null;
	}
}
