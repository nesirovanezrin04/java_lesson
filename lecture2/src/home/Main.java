package home;

import office.MeetingRoom;

public class Main {
	public static void main (String args[]) {
		MeetingRoom mr=new MeetingRoom();
		mr.number=9;
		mr.initialize(8);
		mr.print();
		System.out.println(mr.number);
		
		
	}

}
                                                       