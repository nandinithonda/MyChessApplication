package com.taashee.training.web.dao;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.taashee.training.web.model.Player;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.core.userdetails.UserDetails;

import com.taashee.training.web.dao.PlayerRowMapper;
@Repository
public class PlayerJdbcDAO {

	 private static final String ADD_PLAYER_QUERY="insert into Players(player_name,status) values (?,?)";
		private static final String UPDATE_PLAYER_QUERY="update Players set player_name=?,status=? where player_id=?";
		private static final String DELETE_PLAYER_QUERY="delete from Players where player_id=?";
		private static final String SEARCH_PLAYER_QUERY="select * from Players where player_name like ? and status like ?  ";
		private static final String GET_PLAYER_BY_ID_QUERY = "select * from Players where player_id=?";

		private static final String GET_ALL_PLAYER_QUERY= "SELECT * FROM Players";
		private static final String GET_PLAYER_BY_USERNAME_QUERY="SELECT * FROM Players where username like ?";
		private JdbcTemplate jdbcTemplate;
		
         @Autowired
		public  PlayerJdbcDAO(JdbcTemplate jdbcTemplate) {
			this.jdbcTemplate = jdbcTemplate;
		}




		public List<Player> getAllPlayers() {
			return jdbcTemplate.query(GET_ALL_PLAYER_QUERY,new PlayerRowMapper());
		}




		public Object addPlayer(String playername, String status) {
			 return jdbcTemplate.update(ADD_PLAYER_QUERY,new Object[] {playername,status});
			
		}




		public Player getPlayerById(int id) {
			return jdbcTemplate.queryForObject(GET_PLAYER_BY_ID_QUERY, new PlayerRowMapper(),new Object[] {id});
		}




		public int updatePlayer(Player player) {
			 return jdbcTemplate.update(UPDATE_PLAYER_QUERY,new Object[] {player.getPlayerName(),player.getStatus(),player.getPlayerId()});
			
		}




		public int deletePlayer(int id) {
			// TODO Auto-generated method stub
			 return jdbcTemplate.update(DELETE_PLAYER_QUERY,new Object[] {id});
		}




		public UserDetails getUserByUsername(String username) {
			return (UserDetails) jdbcTemplate.queryForObject(GET_PLAYER_BY_USERNAME_QUERY, new PlayerRowMapper(),new Object[] {username});
		}




		public int updatePlayer(int playerId, String playerName, String status) {
			 return jdbcTemplate.update(UPDATE_PLAYER_QUERY,new Object[] {playerName,status,playerId});
		}
}	
