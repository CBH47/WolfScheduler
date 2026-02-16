
package edu.ncsu.csc216.wolf_scheduler.course;


/**Class that contains everything needed to make a class object and get information from said object type
 * 
 * @author cbhaygoo
 */
public class Student extends Activity {
	/**Minimum name length*/
	private static final int MIN_NAME_LENGTH = 5;
	/**Maximum name length*/
	private static final int MAX_NAME_LENGTH = 8;
	/**Minimum letter count*/
	private static final int MIN_LETTER_COUNT = 1;
	/**Maximum letter count*/
	private static final int MAX_LETTER_COUNT = 4;
	/**Digit count*/
	private static final int DIGIT_COUNT = 3;
	/**Section Length*/
	private static final int SECTION_LENGTH = 3;
	/**Maximum credits a class can be*/
	private static final int MAX_CREDITS = 5;
	/**Minimum credits a class can be*/
	private static final int MIN_CREDITS = 1;
	/** Course's name. */
	private String name;
	/** Course's section. */
	private String section;
	/** Course's credit hours */
	private int credits;
	/** Course's instructor */
	private String instructorId;
	/**
	 * Constructs a Course object with values for all fields.
	 * 
	 * @param name name of Course
	 * @param title title of Course
	 * @param section section of Course
	 * @param credits credit hours for Course
	 * @param instructorId instructor's unity id
	 * @param meetingDays meeting days for Course as series of chars
	 * @param startTime start time for Course
	 * @param endTime end time for Course
	 */
	public Student(String name, String title, String section, int credits, String instructorId, String meetingDays,
	        int startTime, int endTime) {
	    super(title, meetingDays, startTime, endTime);
		setName(name);
	    setSection(section);
	    setCredits(credits);
	    setInstructorId(instructorId);
	}

	/**
	 * Creates a Course with the given name, title, section, credits, instructorId, and meetingDays for 
	 * courses that are arranged.
	 * 
	 * @param name name of Course
	 * @param title title of Course
	 * @param section section of Course
	 * @param credits credit hours for Course
	 * @param instructorId instructor's unity id
	 * @param meetingDays meeting days for Course as series of chars
	 */
	public Student(String name, String title, String section, int credits, String instructorId, String meetingDays) {
	    this(name, title, section, credits, instructorId, meetingDays, 0, 0);
	}
	/** 
	 * returns the name
	 * 
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * sets the name while checking for invalid inputs
	 * 
	 * @param name the name to set
	 * @throws IllegalArgumentException when the course name is invalid
	 */
	private void setName(String name) {
		if(name == null || name.length() == 0) {
			throw new IllegalArgumentException("Invalid course name.");
		}
		if(name.length() < MIN_NAME_LENGTH || name.length() > MAX_NAME_LENGTH) {
			throw new IllegalArgumentException("Invalid course name.");
		}
		int letCount = 0;
		int numCount = 0;
		boolean space = false;
		for(int i = 0; i < name.length(); i++) {
			if(!space) {
				if(Character.isLetter(name.charAt(i))){
					letCount++;
				}
				else if(name.charAt(i) == ' ') {
					space = true;
				}
				else {
					throw new IllegalArgumentException("Invalid course name.");
				}
			}
			else if(space) {
				if(Character.isDigit(name.charAt(i))) {
					numCount++;
				}
				else {
					throw new IllegalArgumentException("Invalid course name.");
				}
			}
		}
		if(letCount < MIN_LETTER_COUNT || letCount > MAX_LETTER_COUNT) {
			throw new IllegalArgumentException("Invalid course name.");
		}
		if(numCount != DIGIT_COUNT) {
			throw new IllegalArgumentException("Invalid course name.");
		}
		this.name = name;
	}
	/**
	 * returns the section
	 * @return the section
	 */
	public String getSection() {
		return section;
	}
	/**
	 * sets the section while checking for bad inputs
	 * @param section the section to set
	 * @throws IllegalArgumentException when the section is invalid
	 */
	public void setSection(String section) {
		if(section == null || section.length() == 0) {
			throw new IllegalArgumentException("Invalid section.");
		}
		if(section.length() != SECTION_LENGTH) {
			throw new IllegalArgumentException("Invalid section.");
		}
		for(int i = 0; i < section.length(); i++) {
			char temp = section.charAt(i);
			if(!Character.isDigit(temp)) {
				throw new IllegalArgumentException("Invalid section.");
			}
		}
		this.section = section;
	}
	/**
	 * returns the credits
	 * @return the credits
	 */
	public int getCredits() {
		return credits;
	}
	/**
	 * sets the credits while checking for bad niputs
	 * @param credits the credits to set
	 * @throws IllegalArgumentException when the credits are invalid
	 */
	public void setCredits(int credits) {
		if(credits < MIN_CREDITS || credits > MAX_CREDITS) {
			throw new IllegalArgumentException("Invalid credits.");
		}
		this.credits = credits;
	}
	/**returns the instructor id
	 * @return the instructorId
	 */
	public String getInstructorId() {
		return instructorId;
	}
	/**sets the instructorID while checking for bad inputs
	 * @param instructorId the instructorId to set
	 * @throws IllegalArgumentException when the instructor id is invalid
	 */
	public void setInstructorId(String instructorId) {
		if(instructorId == null || instructorId.length() == 0) {
			throw new IllegalArgumentException("Invalid instructor id.");
		}
		this.instructorId = instructorId;
	}

	/**
	 * Returns a comma separated value String of all Course fields.
	 * @return String representation of Course
	 */
	@Override
	public String toString() {
		if("A".equals(super.getMeetingDays())) {
			return  name + "," + super.getTitle() + "," + section + "," + credits
					+ "," + instructorId + "," + super.getMeetingDays();
		}
		return  name + "," + super.getTitle() + "," + section + "," + credits
				+ "," + instructorId + "," + super.getMeetingDays() + "," + super.getStartTime()
				+ "," + super.getEndTime();
	}
	
	/**Generic hashing algorithm
	 * 
	 * @return int The hash code
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + credits;
		result = prime * result + ((instructorId == null) ? 0 : instructorId.hashCode());
		result = prime * result + ((name == null) ? 0 : name.hashCode());
		result = prime * result + ((section == null) ? 0 : section.hashCode());
		return result;
	}
	
	/**Overridden equals method based on objects properties not memory location
	 * 
	 * @param obj The object to check if it equals
	 * @return Boolean based on if theyre equal
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		if (credits != other.credits)
			return false;
		if (instructorId == null) {
			if (other.instructorId != null)
				return false;
		} else if (!instructorId.equals(other.instructorId))
			return false;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		if (section == null) {
			if (other.section != null)
				return false;
		} else if (!section.equals(other.section))
			return false;
		return true;
	}

	/**Sets the meeting days and times
	 * 
	 * @param meetingDays The days the course meets
	 * @param startTime When the course starts
	 * @param endTime When the course ends
	 * @throws IllegalArgumentException when the meeting days or times are invalid
	 */
	@Override
	public void setMeetingDaysAndTime(String meetingDays, int startTime, int endTime) {
		if ("A".equals(meetingDays)){
		      if(startTime != 0 || endTime != 0) {
			     throw new IllegalArgumentException("Invalid meeting days and times.");
		      }
		      super.setMeetingDaysAndTime("A", 0, 0);
		   }
			  
	      else {
		      int m = 0;
		      int t = 0;
		      int w = 0;
		      int h = 0;
		      int f = 0;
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
				 else {
					 throw new IllegalArgumentException("Invalid meeting days and times.");
				 }
			  }
		  if (m > 1 || t > 1 || w > 1 || h > 1 || f > 1) {
			  throw new IllegalArgumentException("Invalid meeting days and times.");
		  }
		  super.setMeetingDaysAndTime(meetingDays, startTime, endTime);
	   }
	}
	
	/**Displays the short array for a course
	 * 
	 * @return the array
	 */
	@Override
	public String[] getShortDisplayArray() {
		String[] temp = new String[4];
		temp[0] = this.name;
		temp[1] = this.section;
		temp[2] = this.getTitle();
		temp[3] = this.getMeetingString();
		return temp;
	}
	/**Displays the long array for a course
	 * 
	 * @return the array
	 */
	@Override
	public String[] getLongDisplayArray() {
		String[] temp = new String[7];
		temp[0] = this.name;
		temp[1] = this.section;
		temp[2] = this.getTitle();
		temp[3] = Integer.toString(this.credits);
		temp[4] = this.instructorId;
		temp[5] = this.getMeetingString();
		temp[6] = "";
		return temp;
	}
	/** Determines if a course is a duplicate of the passed in course
	 * 
	 * @param a The activity to check against
	 * @return boolean True or false depending on if it is a duplicate
	 */
	@Override
	public boolean isDuplicate(Activity a) {
		if(!(a instanceof Student)) {
			return false;
		}
		Student b = (Student) a;
		return b.getTitle().equals(this.getTitle());
	}
	
}
