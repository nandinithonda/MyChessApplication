package com.taashee.training.web.security;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.taashee.training.web.dao.PlayerJdbcDAO;

@Service
public class DaoUserDataService implements UserDetailsService{
    @Autowired
    PlayerJdbcDAO playerDao;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		return  playerDao.getUserByUsername(username);
	}


	}
