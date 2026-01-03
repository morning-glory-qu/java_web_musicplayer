package com.music.dao;

import java.util.List;
import java.util.Map;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import com.music.entity.Person;
import com.music.util.C3p0Utils;

public class PersonDao {
	
	private QueryRunner runner=new QueryRunner(C3p0Utils.getDs());


	public List<Person> getPersonPage(int pageNum, int pageSize,Map map) {
		String sql="select * from Person  where  1 = 1 ";
		if(map.get("names") != null && !map.get("names").toString().equals("")) {
			sql+=" and names like  '%"+map.get("names")+"%'";
		}
		sql += " limit ?,? ";
        int startNo=(pageNum-1)*pageSize;
        List<Person> list=null;
        try {
            list= runner.query(sql, new BeanListHandler<Person>(Person.class),new Object[] {startNo,pageSize});//添加实体类的适配器进行类的反�?
            return list;
        } catch (Exception e) {//捕获异常
            throw new RuntimeException(e);//抛出运行异常
        }
	}


	public int queryPersonCount(Map map) {
		String sql="select count(*) from Person where 1 = 1 ";
		if(map.get("names") != null && !map.get("names").toString().equals("")) {
			sql+=" and names like  '%"+map.get("names")+"%'";
		}
        try {
            Long count =  (Long) runner.query(sql, new ScalarHandler());
            return count.intValue();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
	}



	public void addPerson(Person ss) {
		// TODO Auto-generated method stub
		 try {
	            //执行插入sql
	            runner.update("insert into Person(names,img,details) values (?,?,?)",
	            		ss.getNames(),ss.getImg(),ss.getDetails());
	        } catch (Exception e) {
	            throw new RuntimeException(e);
	        }

	}


	public Person selectPerson(String id) {
		try {//
            return runner.query("select * from Person where id=?", new BeanHandler<Person>(Person.class),Integer.parseInt(id));
        } catch (Exception e) {
            throw new RuntimeException(e);//抛出运行异常
        }
	}




	public void deletePerson(String id) {
		// TODO Auto-generated method stub
		try {
            //执行插入sql
            runner.update("delete from  Person  where id=?",
            		Integer.parseInt(id));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
	}


	public void updateTx(Person ss) {
		// TODO Auto-generated method stub
		try {
            //执行插入sql
            runner.update("update Person set img=? where id=?",
            		ss.getImg(),ss.getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
	}


	public List<Person> selectList() {
		String sql="select * from Person";
        List<Person> list=null;
        try {
            list= runner.query(sql, new BeanListHandler<Person>(Person.class));//添加实体类的适配器进行类的反�?
            return list;
        } catch (Exception e) {//捕获异常
            throw new RuntimeException(e);//抛出运行异常
        }
	}

}
