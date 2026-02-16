/**
 * 
 */
package edu.ncsu.csc216.wolf_scheduler.course;

/**The Event Class
 * 
 */
public class Event extends Activity {

	/**The event details
	 * 
	 */
	private String eventDetails;
	
	/**Creates an event object
	 * @param title The title of the activity
	 * @param meetingDays The days the activity meets
	 * @param startTime the time the activity starts
	 * @param endTime The time the activity ends
	 * @param eventDetails The details of the event
	 */
	public Event(String title, String meetingDays, int startTime, int endTime, String eventDetails) {
		super(title, meetingDays, startTime, endTime);
		this.setEventDetails(eventDetails);
	}
	
	/**Sets the details of the event
	 * 
	 * @param s The string of details to set
	 * @throws IllegalArgumentException when the event details are invalid
	 */
	public void setEventDetails(String s) {
		if(s == null) {
			throw new IllegalArgumentException("Invalid event details.");
		}
		else {
			this.eventDetails = s;
		}
	}
	
	/**Getter for the details
	 * 
	 * @return The event details
	 */
	public String getEventDetails() {
		return this.eventDetails;
	}
	/** Overridden setMeetingDaysAndTime to handle weekends for events
	 * 
	 * @param meetingDays The days the event occurs on
	 * @param startTime the time the event starts
	 * @param endTime The time the event ends
	 * @throws IllegalArgumentException when the meetingdays or times are invalid
	 */
	@Override
	public void setMeetingDaysAndTime(String meetingDays, int startTime, int endTime) {
		if(meetingDays == null) {
			throw new IllegalArgumentException("Invalid meeting days and times.");
		}
	      int m = 0;
	      int t = 0;
	      int w = 0;
	      int h = 0;
	      int f = 0;
	      int s = 0;
	      int u = 0;
		  for(int i = 0; i < meetingDays.length(); i++) {
			 char currentDay = meetingDays.charAt(i);
			 if(currentDay == 'M') {
				  m++;
			 }
			 else if(currentDay == 'T') {
				 t++;
			 }
			 else if(currentDay == 'W') {
				 w++;
			 }
			 else if(currentDay == 'H') {
				 h++;
			 }
			 else if(currentDay == 'F') {
				 f++;
			 }
			 else if(currentDay == 'S') {
				 s++;
			 }
			 else if(currentDay == 'U') {
				 u++;
			 }
			 else {
				 throw new IllegalArgumentException("Invalid meeting days and times.");
			 }
		  }
	  if (m > 1 || t > 1 || w > 1 || h > 1 || f > 1 || s > 1 || u > 1) {
		  throw new IllegalArgumentException("Invalid meeting days and times.");
	  }
	  super.setMeetingDaysAndTime(meetingDays, startTime, endTime);
   }
	
	/**Generates a short array for displaying
	 * 
	 * @return the short array
	 */
	@Override
	public String[] getShortDisplayArray() {
		String[] temp = new String[4];
		temp[0] = "";
		temp[1] = "";
		temp[2] = this.getTitle();
		temp[3] = this.getMeetingString();
		return temp;
	}
	
	/**Generates a long array for displaying
	 * 
	 * @return the long array
	 */
	@Override
	public String[] getLongDisplayArray() {
		String[] temp = new String[7];
		temp[0] = "";
		temp[1] = "";
		temp[2] = this.getTitle();
		temp[3] = "";
		temp[4] = "";
		temp[5] = this.getMeetingString();
		temp[6] = this.eventDetails;
		return temp;
	}
	/** Overridden to string method
	 * 
	 * @return String Comma separated list of all values of the Event
	 */
	@Override
	public String toString() {
		String temp = this.getTitle() + "," + this.getMeetingDays() +  "," + this.getStartTime() +  "," + this.getEndTime() +  "," + this.eventDetails;
		return temp;
	}

	/** Checks if the event is a duplicate of the other event passed in
	 * 
	 * @param a The activity to check against
	 * @return boolean True or False depending on if its a duplicate
	 */
	@Override
	public boolean isDuplicate(Activity a) {
		if(!(a instanceof Event)) {
			return false;
		}
		Event b = (Event) a;
		return b.getTitle().equals(this.getTitle());
	}

}
