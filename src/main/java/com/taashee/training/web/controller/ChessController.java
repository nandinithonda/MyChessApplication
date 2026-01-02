package com.taashee.training.web.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.taashee.training.web.model.Player;
import com.taashee.training.web.service.ChessService;

@Controller
@RequestMapping("/player")
public class ChessController {
    private final ChessService playerService;
    
    @Autowired
    public ChessController(ChessService playerService) {
		this.playerService = playerService;
	}
    @GetMapping("/all")
    public String showDefaultPage(ModelMap modelMap) {
    	List<Player> players=playerService.getAllPlayer();
    	modelMap.put("players", players);
        return "player-list"; 
    }
    @GetMapping("/addPlayerForm")
	public String addPlayerForm()
	{
		return "save-player-form";
	}
	@PostMapping("/addPlayer")
	public String addPlayer(@RequestParam("playerName") String playerName,
	                       @RequestParam("status") String status,
	                       ModelMap modelMap) {
	    System.out.println("Received Parameters: name=" + playerName + ", status=" + status);
	    playerService.addPlayer(playerName,status);
	    return showDefaultPage(modelMap);
	}
	@GetMapping("/updatePlayerForm")
	public String updateplayerForm(@RequestParam("playerId") int id, ModelMap modelMap)
	{
		Player existingPlayer=playerService.getPlayerById(id);
		modelMap.put("player",existingPlayer);
		return "save-player-form";
	}
	@PostMapping("/updatePlayer")
	public String updatePlayer(@RequestParam("playerId") int playerId,@RequestParam("playerName") String playerName,
	                       @RequestParam("status") String status,
	                       ModelMap modelMap) {
	    System.out.println("Received Parameters: id = "+ playerId + "name=" + playerName + ", status=" + status);
	    playerService.updatePlayer( playerId,playerName,status);
	    return showDefaultPage(modelMap);
	}
	@GetMapping("/deletePlayer")
	public String deletePlayerForm(@RequestParam("playerId") int id, ModelMap modelMap)
	{
		Player existingPlayer=playerService.getPlayerById(id);
		modelMap.put("player",existingPlayer);
		playerService.deletePlayer(id);
		return showDefaultPage(modelMap);
	}
	@GetMapping("/logout")
	public String playerLogout()
	{
		return "login";
	}
	
}

