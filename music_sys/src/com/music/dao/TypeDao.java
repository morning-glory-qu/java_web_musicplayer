package com.music.dao;

import java.util.List;
import java.util.Map;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import com.music.entity.Type;
import com.music.util.C3p0Utils;

public class TypeDao {
	
	private QueryRunner runner=new QueryRunner(C3p0Utils.getDs());


	public List<Type> getTypePage(int pageNum, int pageSize,Map map) {
		String sql="select * from Type  where  1 = 1 ";
		if(map.get("names") != null && !map.get("names").toString().equals("")) {
			sql+=" and names like  '%"+map.get("names")+"%'";
		}
		sql += " limit ?,? ";
        int startNo=(pageNum-1)*pageSize;
        List<Type> list=null;
        try {
            list= runner.query(sql, new BeanListHandler<Type>(Type.class),new Object[] {startNo,pageSize});//添加实体类的适配器进行类的反�?
            return list;
        } catch (Exception e) {//捕获异常
            throw new RuntimeException(e);//抛出运行异常
        }
	}


	public int queryTypeCount(Map map) {
		String sql="select count(*) from Type where 1 = 1 ";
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


	public void addType(Type ss) {
		// TODO Auto-generated method stub
		 try {
	            //执行插入sql
	            runner.update("insert into Type(names) values (?)",
	            		 ss.getNames());
	        } catch (Exception e) {
	            throw new RuntimeException(e);
	        }

	}


	public Type selectType(String id) {
		try {//
            return runner.query("select * from Type where id=?", new BeanHandler<Type>(Type.class),Integer.parseInt(id));
        } catch (Exception e) {
            throw new RuntimeException(e);//抛出运行异常
        }
	}


	public void updateType(Type ss) {
		// TODO Auto-generated method stub
		try {
            //执行插入sql
            runner.update("update Type set names=? where id=?",
            		ss.getNames(),ss.getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
	}


	public void deleteType(String id) {
		// TODO Auto-generated method stub
		try {
            //执行插入sql
            runner.update("delete from  Type  where id=?",
            		Integer.parseInt(id));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
	}


	public List<Type> selectList() {
		String sql="select * from Type  ";
        List<Type> list=null;
        try {
            list= runner.query(sql, new BeanListHandler<Type>(Type.class));//添加实体类的适配器进行类的反�?
            return list;
        } catch (Exception e) {//捕获异常
            throw new RuntimeException(e);//抛出运行异常
        }
	}

}
