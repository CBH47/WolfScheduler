package edu.ncsu.csc216.wolf_scheduler.course;

/**Superclass for all activity types
 * 
 */
public abstract class Activity implements Conflict {

	/**Upper bound for hour counting, non-inclusive*/
	private static final int UPPER_HOUR = 24;
	/**Upper bound for minute counting, non-inclusive*/
	private static final int UPPER_MINUTE = 60;
	/** Course's title. */
	private String title;
	/** Course's meeting days */
	private String meetingDays;
	/** Course's starting time */
	private int startTime;
	/** Course's ending time */
	private int endTime;
	
	/**Constructor for the activity superclass
	 * 
	 * @param title The title of the activity
	 * @param meetingDays The days the 
	 * @param startTime The time the activity starts
	 * @param endTime The time the activity ends
	 */
	public Activity(String title, String meetingDays, int startTime, int endTime) {
        super();
        setTitle(title);
        setMeetingDaysAndTime(meetingDays, startTime, endTime);
    }

	/**
	 * returns the title
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	/**sets the title while checking for bad inputs
	 * @param title the title to set
	 */
	public void setTitle(String title) {
		if(title == null || title.length() == 0) {
			throw new IllegalArgumentException("Invalid title.");
		}
		this.title = title;
	}

	/**returns the meeting day
	 * 
	 * @return the meetingDays
	 */
	public String getMeetingDays() {
		return meetingDays;
	}

	/**Sets the meeting date and time while checking for bad inputs
	 * 
	 * @param meetingDays The days it meets
	 * @param startTime The time it starts
	 * @param endTime The time it ends
	 */
	public void setMeetingDaysAndTime(String meetingDays, int startTime, int endTime) {
		   if(meetingDays == null || meetingDays.length() == 0) {
		      throw new IllegalArgumentException("Invalid meeting days and times.");
		   }
		   
			 
		  int startHour = startTime / 100;
		  int startMin = startTime % 100;
		  int endHour = endTime / 100;
		  int endMin = endTime % 100;
		  
		  if(startHour < 0 || startHour >= UPPER_HOUR) {
			  throw new IllegalArgumentException("Invalid meeting days and times.");
		  }
		
		  if (startMin < 0 || startMin >= UPPER_MINUTE) {
			  throw new IllegalArgumentException("Invalid meeting days and times.");
		  }
		  if (endHour < 0 || endHour >= UPPER_HOUR) {
			  throw new IllegalArgumentException("Invalid meeting days and times.");
		  }
		
		  if (endMin < 0 || endMin >= UPPER_MINUTE) {
			  throw new IllegalArgumentException("Invalid meeting days and times.");
		  }
		  if (endTime < startTime) {
			  throw new IllegalArgumentException("Invalid meeting days and times.");
		  }
		  this.meetingDays = meetingDays;
		  this.startTime = startTime;
		  this.endTime = endTime;
	}

	/**rectifies the time to make it human readable
	 * @return the time and date rectified
	 */
	public String getMeetingString() {
		int startTimeFixed = timeFix(this.startTime / 100);
		int endTimeFixed = timeFix(this.endTime / 100);
		String timeOfDayStart = timeOfDayCheck(this.startTime / 100);
		String timeOfDayEnd = timeOfDayCheck(this.endTime / 100);
		int startMins = this.startTime % 100;
		int endMins = this.endTime % 100;
		String startMinString = rectifier(Integer.toString(startMins));
		String endMinString = rectifier(Integer.toString(endMins));
		String startCombined = startTimeFixed + ":" + startMinString + "" + timeOfDayStart;
		String endCombined = endTimeFixed + ":" + endMinString + "" + timeOfDayEnd;
		
		if("A".equals(this.meetingDays)) {
			return "Arranged";
		}
		return this.meetingDays + " " + startCombined + "-" + endCombined;
	}

	/**makes sure that single digit minutes are converted to double digits
	 * 
	 * @param mins The minutes
	 * @return rectified minutes
	 */
	public String rectifier(String mins) {
		String tempMins = mins;
		if(mins.length() == 1) {
			tempMins = "0" + tempMins;
		}
		return tempMins;
	}

	/**Adjusts an hour from 24hr to 12hr
	 * 
	 * @param time The hours passed in
	 * @return the time but fixed
	*/
	public int timeFix(int time) {
		if(time > 12) {
			int timeFixed = time % 12;
			return timeFixed;
		}
		else if(time == 0) {
			return 12;
		}
		return time;
	}

	/**Checks whether the given time is AM or PM
	 * @param time is the time in military time
	 * @return the string AM or PM
	 */
	public String timeOfDayCheck(int time) {
		if(time >= 12) {
			return "PM";
		}
		return "AM";
	}

	/** returns the start time
	 * @return the startTime
	 */
	public int getStartTime() {
		return startTime;
	}

	/**returns the end time
	 * @return the endTime
	 */
	public int getEndTime() {
		return endTime;
	}
	/**Used for displaying a  short array
	 * 
	 * @return String[]
	 */
	public abstract String[] getShortDisplayArray();
	/**Used for displaying a long array
	 * 
	 * @return String[]
	 */
	public abstract String[] getLongDisplayArray();

	/** Checks if an activity is a duplicate
	 * 
	 * @param a activity to check
	 * @return true or false
	 */
	public abstract boolean isDuplicate(Activity a);
	
	/** Generic hashing algorithm
	 * 
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + endTime;
		result = prime * result + ((meetingDays == null) ? 0 : meetingDays.hashCode());
		result = prime * result + startTime;
		result = prime * result + ((title == null) ? 0 : title.hashCode());
		return result;
	}
	
	/** Generic equals method
	 * 
	 * @return true if the objects are equal based on parameters and not memory locations
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Activity other = (Activity) obj;
		if (endTime != other.endTime)
			return false;
		if (meetingDays == null) {
			if (other.meetingDays != null)
				return false;
		} else if (!meetingDays.equals(other.meetingDays))
			return false;
		if (startTime != other.startTime)
			return false;
		if (title == null) {
			if (other.title != null)
				return false;
		} else if (!title.equals(other.title))
			return false;
		return true;
	}

	/** Checks whether an activity conflicts with a second activity
	 * 
	 */
	@Override
	public void checkConflict(Activity possibleConflictingActivity) throws ConflictException {
		boolean dayMatch = false;
		String thisDays = this.getMeetingDays();
		String compareDays = possibleConflictingActivity.getMeetingDays();
		for(int i = 0; i < thisDays.length(); i++){
			dayMatch = compareDays.contains(thisDays.substring(i, i + 1));
			if(dayMatch) {
				break;
			}
		}
		if((!(compareDays.contains("A") || thisDays.contains("A"))) && dayMatch) {
			int start1 = this.getStartTime();
			int end1 = this.getEndTime();
			int start2 = possibleConflictingActivity.getStartTime();
			int end2 = possibleConflictingActivity.getEndTime();
			if(start1 >= start2 && start1 <= end2) {
				throw new ConflictException();
			}
			if(start2 >= start1 && start2 <= end1) {
				throw new ConflictException();
			}
		}
	}
	
	


	
}