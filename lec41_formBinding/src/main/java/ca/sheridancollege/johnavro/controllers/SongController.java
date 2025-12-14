package ca.sheridancollege.johnavro.controllers;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.johnavro.beans.Songs;



@Controller
public class SongController {
	
	List<Songs> songList = new CopyOnWriteArrayList<Songs>();

	@GetMapping("/")
	public String index(Model model) {
		
		
		model.addAttribute("song", new Songs());
		model.addAttribute("songList",songList);
		return "index";
	}
	
	@PostMapping("/addSong")
	public String addSong(Model model, @ModelAttribute Songs song) {
		songList.add(song);
		model.addAttribute("song",song);
		model.addAttribute("songList",songList);
		return "addSong";
	}
	
	
	
	
}
