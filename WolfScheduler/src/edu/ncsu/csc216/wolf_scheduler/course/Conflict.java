
package edu.ncsu.csc216.wolf_scheduler.course;

/** Interface to blueprint for conflict methods
 * 
 */
public interface Conflict {
	
	/** checks for conflicts
	 * 
	 * @param possibleConflictingActivity An activity object thats being checked against
	 * @throws ConflictException Custom exception that will be thrown if a conflict is found
	 */
	void checkConflict(Activity possibleConflictingActivity) throws ConflictException;

}
