package edu.ncsu.csc216.wolf_scheduler.scheduler;

import java.util.ArrayList;

import edu.ncsu.csc216.wolf_scheduler.course.Student;
import edu.ncsu.csc216.wolf_scheduler.course.Activity;
import edu.ncsu.csc216.wolf_scheduler.course.ConflictException;
import edu.ncsu.csc216.wolf_scheduler.course.Event;




import edu.ncsu.csc216.wolf_scheduler.io.ActivityRecordIO;
import edu.ncsu.csc216.wolf_scheduler.io.CourseRecordIO;


/**Main util class for the Wolf Scheduler program
 * 
 * @author cbhaygoo
 */
public class WolfScheduler {
	/**the course catalog
	 * 
	 */
	ArrayList<Student> catalog = new ArrayList<Student>();
	/**the users schedule
	 * 
	 */
	ArrayList<Activity> schedule = new ArrayList<Activity>();
	/**the title of the users schedule
	 * 
	 */
	String title = "";
	
	
	
	
	/**Creates a WolfScheduler object based on a filename to import from
	 * 
	 * @param fileName is the name to read in from
	 * @throws IllegalArgumentException if the file cannot be found
	 */
	public WolfScheduler(String fileName) {
		this.title = "My Schedule";
		this.schedule = new ArrayList<Activity>();
		try {
			this.catalog = CourseRecordIO.readCourseRecords(fileName);
		}
		catch (Exception e) {
			throw new IllegalArgumentException("Cannot find file.");
		}
	}

	/** Sets the schedule title
	 * 
	 * @param string to set the title to
	 * @throws IllegalArgumentException when the title is null
	 */
	public void setScheduleTitle(String string) {
		if(string == null) {
			throw new IllegalArgumentException("Title cannot be null.");
		}
		this.title = string;
	}
	
	
	/**Gets the schedule title
	 * 
	 * @return the title
	 */
	public String getScheduleTitle() {
		return this.title;
	}

	/**exports the schedule
	 * 
	 * @param fileName to export to
	 * @throws IllegalArgumentException when the file cannot be saved
	 */
	public void exportSchedule(String fileName) {
		try {
			ActivityRecordIO.writeActivityRecords(fileName, this.schedule);
		} catch (Exception e) {
			throw new IllegalArgumentException("The file cannot be saved");
		}
	}

	/**Adds a course from the catalog to the schedule
	 * 
	 * @param name of the course
	 * @param section of the course
	 * @return boolean
	 * @throws IllegalArgumentException when the user is already enrolled
	 */
	public boolean addCourseToSchedule(String name, String section) {
		Student c = getCourseFromCatalog(name, section);
		
		if(c == null) {
			return false;
		}
		for(int i = 0; i < schedule.size(); i++) {
			if(c.isDuplicate(schedule.get(i))) {
				throw new IllegalArgumentException("You are already enrolled in " + name);
			}
		}
		for(int i = 0; i < schedule.size(); i++) {
			try {
				c.checkConflict(schedule.get(i));
			}
			catch(ConflictException e) {
				throw new IllegalArgumentException("The course cannot be added due to a conflict.");
			}
		}
		schedule.add(c);
		return true;
	}

	/**gets the scheduled courses in a readable format
	 * 
	 * @return String[][]
	 */
	public String[][] getScheduledActivities() {
		String[][] temp = new String[this.schedule.size()][3];
		for(int i = 0; i < this.schedule.size(); i++) {
			Activity c = schedule.get(i);
			temp[i] = c.getShortDisplayArray();
		}
		return temp;
	}

	/**gets the course catalog in a readable format
	 * 
	 * @return String[][]
	 */
	public String[][] getCourseCatalog() {
		String[][] temp = new String[this.catalog.size()][4];
		for(int i = 0; i < this.catalog.size(); i++) {
			Student c = catalog.get(i);
			temp[i] = c.getShortDisplayArray();
		}
		return temp;
	}

	/**gets the schedule with all class information in a readable format
	 * 
	 * @return String[][]
	 */
	public String[][] getFullScheduledActivities() {
		String[][] temp = new String[this.schedule.size()][7];
		for(int i = 0; i < this.schedule.size(); i++) {
			Activity c = schedule.get(i);
			temp[i] = c.getLongDisplayArray();
		}
		return temp;
	}
	
	/**gets a course from the catalog based on its name and section
	 * 
	 * @param name of the course
	 * @param section of the course
	 * @return Course
	 */
	public Student getCourseFromCatalog(String name, String section) {
		for(int i = 0; i < catalog.size(); i++) {
			Student c = catalog.get(i);
			if(c.getName().equals(name) && c.getSection().equals(section)) {
				return c;
			}
		}
		return null;
	}

	/**removes a course from the schedule if it exists
	 * @param idx TODO
	 * 
	 * @return Boolean
	 */
	public boolean removeActivityFromSchedule(int idx) {
		if(schedule.size() == 0 || idx >= schedule.size()) {
			return false;
		}
		return this.schedule.remove(idx) != null;
	}
	
	/**resets the schedule
	 * 
	 */
	public void resetSchedule() {
		this.schedule.clear();
	}
	
	/**Adds an event to the schedule if it isnt a duplicate
	 * 
	 * @param eventTitle The title of the event
	 * @param eventMeetingDays The days the event meets
	 * @param eventStartTime The time the event starts
	 * @param eventEndTime The time the event ends
	 * @param eventDetails The details of the event (may be empty)
	 * @throws IllegalArgumentException when the event already exists
	 */
	public void addEventToSchedule(String eventTitle, String eventMeetingDays, int eventStartTime, int eventEndTime, String eventDetails) {
		Event e = new Event(eventTitle,  eventMeetingDays, eventStartTime, eventEndTime, eventDetails);
		
		for(int i = 0; i < schedule.size(); i++) {
			if(e.isDuplicate(schedule.get(i))) {
				throw new IllegalArgumentException("You have already created an event called " + e.getTitle());
			}
		}
		for(int i = 0; i < schedule.size(); i++) {
			try {
				e.checkConflict(schedule.get(i));
			}
			catch(ConflictException c) {
				throw new IllegalArgumentException("The event cannot be added due to a conflict.");
			}
		}
		schedule.add(e);
	}

}
