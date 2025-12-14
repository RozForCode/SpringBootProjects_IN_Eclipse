package ca.sheridancollege.johnavro.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.johnavro.beans.Appointment;
import ca.sheridancollege.johnavro.database.DatabaseAccess;

@Controller
public class AppointmentController {
	@Autowired
	private DatabaseAccess da;
	@GetMapping("/")
	public String index(Model model) {
		Appointment appointment = new Appointment();
		List<Appointment> appointmentList = da.getAppointmentList();
		model.addAttribute("appointment", appointment);
		model.addAttribute("appointmentList", appointmentList);
		return "index";
	}
	@PostMapping("/insertAppointment")
	public String insertAppointment(Model model,@ModelAttribute Appointment appointment) {
		if(appointment.getId() == null) {
			da.insertAppointment(appointment);
		}else {
			da.updateAppointment(appointment);
		}
		model.addAttribute("appointment", new Appointment());
		model.addAttribute("appointmentList", da.getAppointmentList());
		return "index";
	}
	@GetMapping("/deleteAppointment/{id}")
	public String deleteAppointment(Model model, @PathVariable Long id) {
		da.deleteAppointment(id);
		model.addAttribute("appointment",new Appointment());
		model.addAttribute("appointmentList",da.getAppointmentList());
		
		return "index";
	}
	@GetMapping("/updateAppointment/{id}")
	public String editAppiontment(Model model, @PathVariable Long id) {
		Appointment currentAppointment = da.getAppointmentById(id).get(0);
		model.addAttribute("appointment", currentAppointment);
		
		model.addAttribute("appointmentList", da.getAppointmentList());
		return "index";
	}
}
