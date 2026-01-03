package com.music.service;

import java.util.List;
import java.util.Map;

import com.music.dao.PersonDao;
import com.music.entity.Person;

public class PersonService {

	PersonDao dao = new PersonDao();

	public List<Person> getPersonPage(int pageNum, int pageSize, Map map) {
		// TODO Auto-generated method stub
		return dao.getPersonPage(pageNum, pageSize, map);
	}

	public int queryPersonCount(Map map) {
		// TODO Auto-generated method stub
		return dao.queryPersonCount(map);
	}

	public void addPerson(Person ss) {
		// TODO Auto-generated method stub
		dao.addPerson(ss);
	}

	public Person selectPerson(String id) {
		// TODO Auto-generated method stub
		return dao.selectPerson(id);
	}
	
	public List<Person> selectList() {
		// TODO Auto-generated method stub
		return dao.selectList();
	}

	/*
	 * public void updatePerson(Person Person) { // TODO Auto-generated method stub
	 * dao.updatePerson(Person); }
	 */

	public void deletePerson(String id) {
		// TODO Auto-generated method stub
		dao.deletePerson(id);
	}

	public void updateTx(Person ss) {
		// TODO Auto-generated method stub
		dao.updateTx(ss);
	}

}
