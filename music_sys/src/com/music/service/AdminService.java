package com.music.service;

import com.music.dao.AdminDao;
import com.music.entity.Admin;

public class AdminService {
	
	AdminDao dao = new AdminDao();

	public Admin selectAdmin(String id) {
		// TODO Auto-generated method stub
		return dao.selectAdmin(id);
	}

	public void updateAdmin(Admin admin) {
		// TODO Auto-generated method stub
		dao.updateAdmin(admin);
	}

}
