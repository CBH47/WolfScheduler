package edu.ncsu.csc216.wolf_scheduler.course;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
/** A class to test conflicts in the activity class
 * 
 */
class ActivityTest {

	/**Tests if two courses that absolutely conflict properly throw the error*/
	@Test
	void testCheckConflict() {
		Activity a1 = new Student("CSC 216", "Software Development Fundamentals", "001", 3, "sesmith5", "MW", 1330, 1445);
	    Activity a2 = new Student("CSC 216", "Software Development Fundamentals", "001", 3, "sesmith5", "M", 1330, 1445);
		
	    Exception e1 = assertThrows(ConflictException.class, () -> a1.checkConflict(a2));
	    assertEquals("Schedule conflict.", e1.getMessage());
		
	    Exception e2 = assertThrows(ConflictException.class, () -> a2.checkConflict(a1));
	    assertEquals("Schedule conflict.", e2.getMessage());

	}
	
	/**Tests if two courses that don't conflict also don't spit back out the exeception*/
	@Test
	void testNoConflict() {
		Activity a1 = new Student("CSC 216", "Software Development Fundamentals", "001", 3, "sesmith5", "MW", 1330, 1445);
	    Activity a2 = new Student("CSC 216", "Software Development Fundamentals", "001", 3, "sesmith5", "TH", 1330, 1445);
	    
	    assertDoesNotThrow(() -> a1.checkConflict(a2));
	    assertDoesNotThrow(() -> a2.checkConflict(a1));
	    
	    
	}
	
	/**Tests if having the same starting and ending minute between two activities properly labels them as conflicting*/
	@Test
	void testSlightOverlap() {
		Activity a1 = new Student("CSC 216", "Software Development Fundamentals", "001", 3, "sesmith5", "MW", 1200, 1330);
	    Activity a2 = new Student("CSC 216", "Software Development Fundamentals", "001", 3, "sesmith5", "M", 1330, 1445);
		
	    Exception e1 = assertThrows(ConflictException.class, () -> a1.checkConflict(a2));
	    assertEquals("Schedule conflict.", e1.getMessage());
		
	    Exception e2 = assertThrows(ConflictException.class, () -> a2.checkConflict(a1));
	    assertEquals("Schedule conflict.", e2.getMessage());

	}

}
