/**
 * 
 */
package edu.ncsu.csc216.wolf_scheduler.course;

/** Custom exception for when two activities conflict
 * 
 */
public class ConflictException extends Exception {

	/** ID used for serialization. */
	private static final long serialVersionUID = 1L;

	/** Parameterized constructor
	 * 
	 * @param msg The message to return upon the exception getting thrown
	 */
	public ConflictException(String msg) {
		super(msg);
	}
	
	/**Default constructor
	 * 
	 */
	public ConflictException() {
		super("Schedule conflict.");
	}
	

}
