package main;

import java.util.ArrayList;
import java.util.List;

import Service.Event;



public class Main {
	public static void main(String[] args) {
		List<Event> events=new ArrayList<>();
		
        events.add(new Event(1, "Rock Concert", 50.0, "London"));
        events.add(new Event(2, "Tech Expo", 25.0, "Berlin"));
        events.add(new Event(3, "Theatre Night", 35.0, "London"));
        events.add(new Event(4, "Food Festival", 20.0, "Paris"));
        events.add(new Event(5, "Comedy Show", 40.0, "London"));
        events.add(new Event(6, "Jazz Night", 45.0, "New York"));
        events.add(new Event(7, "Book Fair", 15.0, "London"));
        events.add(new Event(8, "Startup Meetup", 30.0, "Berlin"));
        events.add(new Event(9, "Dance Show", 60.0, "London"));
        events.add(new Event(10, "Art Exhibition", 22.5, "Madrid"));
        
        System.out.println("Average Ticket Price: " + Event.calculate_Average_TicketPrice(events));
        System.out.println("Events in London: " + Event.calculate_count_InLondon_events(events));
        
        
        Event foundEvent = Event.find_Event_ByTitle(events, "Jazz Night");
        if (foundEvent != null) {
            System.out.println("Event found: " + foundEvent.getTitle());
        } else {
            System.out.println("Event not found.");
        }

	}

}
