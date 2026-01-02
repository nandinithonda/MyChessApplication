package com.taashee.training.web.service;


	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

import com.taashee.training.web.SpringWebApp.config.CustomAppConfiguration;
import com.taashee.training.web.dao.PlayerJdbcDAO;
	import com.taashee.training.web.model.Player;

	@Service
	public class ChessService { 
		
	   private final PlayerJdbcDAO playerDAO;
	   private final CustomAppConfiguration config;
	   
	   @Autowired
	   public ChessService(PlayerJdbcDAO playerDAO,CustomAppConfiguration config ) {   
		this.playerDAO = playerDAO;
		this.config = config;
		
	   }
	   
		public List<Player> getAllPlayer()
		{
			System.out.println(config.getUrl()+ " | " +config.getState());
			return playerDAO.getAllPlayers();
		}
		
		public Player getPlayerById(int id) {
		
			return playerDAO.getPlayerById(id);
			
		}
		
		public void updatePlayer(Player player) {
			
			int rowsAffected=playerDAO.updatePlayer(player);
		}
		
		public void deletePlayer(int id) {
			int rowsAffected=playerDAO.deletePlayer(id);
		}

		public void addPlayer(String playerName, String status) {
			// TODO Auto-generated method stub
			 playerDAO.addPlayer(playerName,status);
		}

		public void updatePlayer(int playerId, String playerName, String status) {
			
			int rowsAffected=playerDAO.updatePlayer(playerId,playerName,status);
		}


	}

