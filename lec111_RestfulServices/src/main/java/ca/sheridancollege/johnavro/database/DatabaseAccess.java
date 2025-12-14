package ca.sheridancollege.johnavro.database;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import org.springframework.jdbc.support.KeyHolder;
import org.springframework.jdbc.support.GeneratedKeyHolder;

// ctrl+space
import ca.sheridancollege.johnavro.beans.Student;

@Repository
public class DatabaseAccess {
	@Autowired
	protected NamedParameterJdbcTemplate jdbc;
	public List<Student> findAll() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "SELECT * FROM student";
		return jdbc.query(query, namedParameters, new
		BeanPropertyRowMapper<Student>(Student.class));
		}
	
	public Student findById(Long id) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "SELECT * FROM student WHERE id = :id";
		namedParameters.addValue("id", id);
		return jdbc.queryForObject(query, namedParameters,
		new BeanPropertyRowMapper<Student>(Student.class));
		}
	
	public Long save(Student student) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		KeyHolder generatedKeyHolder = new GeneratedKeyHolder();
		String query = "INSERT INTO student(name, grade, letterGrade, attended, participated) VALUES(:name, :grade, :letterGrade, :attended, :participated)";
		namedParameters.addValue("name", student.getName());
		namedParameters.addValue("grade", student.getGrade());
		namedParameters.addValue("letterGrade", student.getLetterGrade());
		namedParameters.addValue("attended", student.getAttended());
		namedParameters.addValue("participated", student.getParticipated());

		jdbc.update(query, namedParameters, generatedKeyHolder);
		return (Long) generatedKeyHolder.getKey();
	}
	public void saveAll(List<Student> studentList) {
		for(Student s: studentList) {
		save(s);
		}
	}
	//collection
	public void deleteAll() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "DELETE FROM student";
		jdbc.update(query, namedParameters);
	}
	// delete individual
	public void deleteById(Long id) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "Delete FROM student WHERE id = :id";
		namedParameters.addValue("id", id);
		jdbc.update(query, namedParameters);
	}
	
	public Long count() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "SELECT count(*) FROM student";
		return jdbc.queryForObject(query, namedParameters, Long.TYPE);
	}





}
