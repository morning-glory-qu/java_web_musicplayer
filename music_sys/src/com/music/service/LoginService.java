package com.music.service;

import com.music.dao.LoginDao;
import com.music.entity.Admin;
import com.music.entity.User;

public class LoginService {

	LoginDao dao = new LoginDao();

	public Admin selectAdmin(String userName, String password) {
		// TODO Auto-generated method stub
		return dao.selectAdmin(userName,password);
	}

	public User selectUser(String userName, String password) {
		// TODO Auto-generated method stub
		return dao.selectUser(userName,password);
	}
}
