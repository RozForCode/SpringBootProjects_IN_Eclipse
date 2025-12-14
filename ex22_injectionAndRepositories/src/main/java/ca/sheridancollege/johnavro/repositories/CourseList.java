package ca.sheridancollege.johnavro.repositories;

import java.util.List;

import ca.sheridancollege.johnavro.beans.Course;

public interface CourseList {
	public List<Course> getCourseList();
	public void setCourseList(List<Course> courseList);
	public void emptyList();
}
