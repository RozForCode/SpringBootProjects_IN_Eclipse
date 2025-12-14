package ca.sheridancollege.johnavro.controllers;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.johnavro.beans.VideoGames;

@Controller
public class VideoGameController {
	
	List<VideoGames> videoGameList = new CopyOnWriteArrayList<VideoGames>();
	
	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("videoGames", new VideoGames());
		model.addAttribute("videoGameList",videoGameList);
		return "index";
	}
	
	@PostMapping("/addVideoGame")
	public String addVideoGame(Model model, @ModelAttribute VideoGames videoGame) {
		videoGameList.add(videoGame);
		model.addAttribute("videoGames", videoGame);
		model.addAttribute("videoGameList", videoGameList);
		return "addVideoGame";
		
	}
	

}
