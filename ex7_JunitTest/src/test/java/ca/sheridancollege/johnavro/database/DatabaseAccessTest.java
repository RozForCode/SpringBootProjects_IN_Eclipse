package ca.sheridancollege.johnavro.database;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import ca.sheridancollege.johnavro.beans.Appointment;

@SpringBootTest
@AutoConfigureTestDatabase
public class DatabaseAccessTest {
	@Autowired
	private DatabaseAccess da;
	
	@Test
	public void whenInsertAppointmentGetAppointmentList() {
		int initialSize = da.getAppointmentList().size();
		Appointment appointment = new Appointment();
		appointment.setFirstName("John");
		da.insertAppointment(appointment);
		assertEquals(da.getAppointmentList().size(),++initialSize, "List should be equals if insert was successful");
	}
	
	@Test
	public void whenUpdateAppointment_checkAppointment() {
		Long id = (long) 4;
		Appointment appointment = da.getAppointmentById(id).get(0);
		appointment.setFirstName("Navro");
		da.updateAppointment(appointment);
		Appointment updatedAppointment = da.getAppointmentById(id).get(0);
		assertEquals("Navro",updatedAppointment.getFirstName(),"Name should be the same");
		
	}
	@Test
	public void whenDeleteAppointment_GetAppointmentList() {
		int initialSize = da.getAppointmentList().size();
		Appointment appointment = da.getAppointmentList().get(0);
		Long id = appointment.getId();
		da.deleteAppointment(id);
		assertEquals(da.getAppointmentList().size(),--initialSize, "List length should be one less");
		
	}

}
