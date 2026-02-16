package edu.ncsu.csc216.wolf_scheduler.io;

import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Scanner;

import edu.ncsu.csc216.wolf_scheduler.course.Student;

/**
 * Reads Course records from text files.  Writes a set of CourseRecords to a file.
 * 
 * @author Sarah Heckman
 */
public class CourseRecordIO {

    /**
     * Reads course records from a file and generates a list of valid Courses.  Any invalid
     * Courses are ignored.  If the file to read cannot be found or the permissions are incorrect
     * a File NotFoundException is thrown.
     * @param fileName file to read Course records from
     * @return a list of valid Courses
     * @throws FileNotFoundException if the file cannot be found or read
     */
	public static ArrayList<Student> readCourseRecords(String fileName) throws FileNotFoundException {
	    Scanner fileReader = new Scanner(new FileInputStream(fileName));  //Create a file scanner to read the file
	    ArrayList<Student> courses = new ArrayList<Student>(); //Create an empty array of Course objects
	    while (fileReader.hasNextLine()) { //While we have more lines in the file
	        try { //Attempt to do the following
	            //Read the line, process it in readCourse, and get the object
	            //If trying to construct a Course in readCourse() results in an exception, flow of control will transfer to the catch block, below
	            Student course = readCourse(fileReader.nextLine()); 

	            //Create a flag to see if the newly created Course is a duplicate of something already in the list  
	            boolean duplicate = false;
	            //Look at all the courses in our list
	            for (int i = 0; i < courses.size(); i++) {
	                //Get the course at index i
	                Student current = courses.get(i);
	                //Check if the name and section are the same
	                if (course.getName().equals(current.getName()) &&
	                        course.getSection().equals(current.getSection())) {
	                    //It's a duplicate!
	                    duplicate = true;
	                    break; //We can break out of the loop, no need to continue searching
	                }
	            }
	            //If the course is NOT a duplicate
	            if (!duplicate) {
	                courses.add(course); //Add to the ArrayList!
	            } //Otherwise ignore
	        } catch (IllegalArgumentException e) {
	            //The line is invalid b/c we couldn't create a course, skip it!
	        }
	    }
	    //Close the Scanner b/c we're responsible with our file handles
	    fileReader.close();
	    //Return the ArrayList with all the courses we read!
	    return courses;
	}

	/** Takes in a string and creates a course object with the correct information 
	 * 
	 * @param line is the line of the file
	 * @return Course object
	 * @throws IllegalArgumentException if the input file is malformed
	 */
    private static Student readCourse(String line) {
    	String name = "";
    	String title = "";
    	String section = "";
    	int credits = 0;
    	String instructorID = "";
    	String meetingDays = "";
    	int startTime = 0;
    	int endTime = 0;
		Scanner stringScanner = new Scanner(line);
		stringScanner.useDelimiter(",");
		try {
			name = stringScanner.next();
			title = stringScanner.next();
			section = stringScanner.next();
			credits = stringScanner.nextInt();
			instructorID = stringScanner.next();
			meetingDays = stringScanner.next();
			if("A".equals(meetingDays)) {
				if(stringScanner.hasNext()) {
					stringScanner.close();
					throw new IllegalArgumentException("REPLACE THIS STRING");
				}
				else {
					Student c = new Student(name, title, section, credits, instructorID, meetingDays);
					stringScanner.close();
					return c;
				}
			}
			else {
				startTime = stringScanner.nextInt();
				endTime = stringScanner.nextInt();
				if(stringScanner.hasNext()) {
					stringScanner.close();
					throw new IllegalArgumentException("REPLACE THIS STRING");
				}
				else {
					stringScanner.close();
					Student c = new Student(name, title, section, credits, instructorID, meetingDays, startTime, endTime);
					return c;
				}
			}
		}
		catch (Exception e) {
			stringScanner.close();
			throw new IllegalArgumentException("Replace this string as well");
		}
		
	}

}