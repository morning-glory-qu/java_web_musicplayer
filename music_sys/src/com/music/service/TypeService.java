package com.music.service;

import java.util.List;
import java.util.Map;

import com.music.dao.TypeDao;
import com.music.entity.Type;

public class TypeService {
	
	TypeDao dao = new TypeDao();

	public List<Type> getTypePage(int pageNum, int pageSize,Map map) {
		// TODO Auto-generated method stub
		return dao.getTypePage(pageNum,pageSize,map);
	}
	
	public List<Type> selectList() {
		// TODO Auto-generated method stub
		return dao.selectList();
	}

	public int queryTypeCount(Map map) {
		// TODO Auto-generated method stub
		return dao.queryTypeCount(map);
	}

	public void addType(Type ss) {
		// TODO Auto-generated method stub
		dao.addType(ss);
	}

	public Type selectType(String id) {
		// TODO Auto-generated method stub
		return dao.selectType(id);
	}

	public void updateType(Type Type) {
		// TODO Auto-generated method stub
		dao.updateType(Type);
	}

	public void deleteType(String id) {
		// TODO Auto-generated method stub
		dao.deleteType(id);
	}

}
