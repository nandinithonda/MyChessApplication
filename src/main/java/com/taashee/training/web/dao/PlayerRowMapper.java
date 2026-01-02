package com.taashee.training.web.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;
import com.taashee.training.web.model.Player;

public class PlayerRowMapper  implements RowMapper<Player> {

    @Override
    public Player mapRow(ResultSet rs, int rowNum) throws SQLException {
    	Player player = new Player();
    	player.setPlayerId(rs.getInt("player_id"));
    	player.setPlayerName(rs.getString("player_name"));
    	player.setStatus(rs.getString("status"));
    	player.setUsername(rs.getString("username"));
    	player.setPassword(rs.getString("password"));
    	player.setRole(rs.getString("role"));
        return player;
    }
}