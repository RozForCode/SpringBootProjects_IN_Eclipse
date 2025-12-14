package ca.sheridancollege.kau15618.database;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.kau15618.beans.Student;

@Repository
public class DatabaseAccess {
	@Autowired
	protected NamedParameterJdbcTemplate jdbc;
//	public void insertStudentHardCoded() {
//		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
//		String query="INSERT INTO student(name) VALUES ('Frank')";
//		In rowsAffected = jdbc.update(query, namedParameters);
//		if (rowsAffected > 0)
//		System.out.println("Hard coded student inserted into database");
//		}
	public void insertStudent(Student student) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query="INSERT INTO student(name) VALUES (:name)";
		namedParameters.addValue("name", student.getName());
		int rowsAffected = jdbc.update(query, namedParameters);
		System.out.println(rowsAffected);
	}
	public List<Student> getStudentList() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "SELECT * FROM student";
		return jdbc.query(query, namedParameters, new BeanPropertyRowMapper<Student>(Student.class));
	}
	public void deleteStudentById(Long id) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "DELETE FROM student WHERE id = :id";
		namedParameters.addValue("id", id);
		if (jdbc.update(query, namedParameters) > 0) {
		System.out.println("Deleted student " + id + " from database.");
		}
	}
	
	
	
	
	public List<Student> getStudentListById(Long id) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "SELECT * FROM student WHERE id = :id";
		namedParameters.addValue("id", id);
		return jdbc.query(query, namedParameters, new	BeanPropertyRowMapper<Student>(Student.class));
		}
}
