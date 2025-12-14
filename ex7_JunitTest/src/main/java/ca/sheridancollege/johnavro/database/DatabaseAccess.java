package ca.sheridancollege.johnavro.database;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.johnavro.beans.Appointment;

@Repository
public class DatabaseAccess {

	@Autowired
	protected NamedParameterJdbcTemplate jdbc;
	
	public List<Appointment> getAppointmentList(){
		String query = "SELECT * FROM appointment";
		return jdbc.query(query, new BeanPropertyRowMapper<>(Appointment.class));
	}
	
	
	
	
	public List<Appointment> getAppointmentById(Long id){
		MapSqlParameterSource namedParameter = new MapSqlParameterSource();
		namedParameter.addValue("id", id);
		String query = "select * from appointment  WHERE id=:id";
		return jdbc.query(query,namedParameter, new BeanPropertyRowMapper<Appointment>(Appointment.class));
	}
	
	
	
	public void insertAppointment(Appointment appointment) {
		MapSqlParameterSource namedParameter = new MapSqlParameterSource();
		namedParameter.addValue("name",appointment.getFirstName());
		namedParameter.addValue("email",appointment.getEmail());
		namedParameter.addValue("appointmentDate",appointment.getAppointmentDate());
		namedParameter.addValue("appointmentTime",appointment.getAppointmentTime());
		String query = "Insert into appointment(firstName, email, appointmentDate,appointmentTime) values(:name,:email,:appointmentDate,:appointmentTime)";
		int rowsAffected = jdbc.update(query, namedParameter);
		System.out.println(rowsAffected);
	}
	public void updateAppointment(Appointment appointment) {
		MapSqlParameterSource namedParameter = new MapSqlParameterSource();
		namedParameter.addValue("firstName", appointment.getFirstName());
		namedParameter.addValue("email", appointment.getEmail());
		namedParameter.addValue("id", appointment.getId());
		namedParameter.addValue("appointmentDate", appointment.getAppointmentDate());
		namedParameter.addValue("appointmentTime", appointment.getAppointmentTime());
		String query = "Update appointment set firstName=:firstName, email=:email, appointmentDate=:appointmentDate,"
				+ "appointmentTime=:appointmentTime where id=:id";
		jdbc.update(query, namedParameter);
	}
	public void deleteAppointment( Long id) {
		MapSqlParameterSource namedParameter = new MapSqlParameterSource();
		namedParameter.addValue("id", id);
		String query = "DELETE FROM APPOINTMENT WHERE ID=:id";
		jdbc.update(query, namedParameter);
	}
	
}
