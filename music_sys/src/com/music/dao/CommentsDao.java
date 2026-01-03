package com.music.dao;

import java.util.List;
import java.util.Map;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import com.music.entity.Comments;
import com.music.util.C3p0Utils;

public class CommentsDao {
	
	private QueryRunner runner=new QueryRunner(C3p0Utils.getDs());


	public List<Comments> getCommentsPage(int pageNum, int pageSize,Map map) {
		String sql="select * from Comments  where  1 = 1 ";
		if(map.get("names") != null && !map.get("names").toString().equals("")) {
			sql+=" and content like  '%"+map.get("names")+"%'";
		}
		sql += " limit ?,? ";
        int startNo=(pageNum-1)*pageSize;
        List<Comments> list=null;
        try {
            list= runner.query(sql, new BeanListHandler<Comments>(Comments.class),new Object[] {startNo,pageSize});//添加实体类的适配器进行类的反�?
            return list;
        } catch (Exception e) {//捕获异常
            throw new RuntimeException(e);//抛出运行异常
        }
	}


	public int queryCommentsCount(Map map) {
		String sql="select count(*) from Comments where 1 = 1 ";
		if(map.get("names") != null && !map.get("names").toString().equals("")) {
			sql+=" and content like  '%"+map.get("names")+"%'";
		}
        try {
            Long count =  (Long) runner.query(sql, new ScalarHandler());
            return count.intValue();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
	}


	public void addComments(Comments ss) {
		// TODO Auto-generated method stub
		 try {
	            //执行插入sql
	            runner.update("insert into Comments(content,pid,uid,times) values (?,?,?,?)",
	            		ss.getContent(),ss.getPid(),ss.getUid(),ss.getTimes());
	        } catch (Exception e) {
	            throw new RuntimeException(e);
	        }

	}


	public Comments selectComments(String id) {
		try {//
            return runner.query("select * from Comments where id=?", new BeanHandler<Comments>(Comments.class),Integer.parseInt(id));
        } catch (Exception e) {
            throw new RuntimeException(e);//抛出运行异常
        }
	}


	public void updateComments(Comments ss) {
		// TODO Auto-generated method stub
		try {
            //执行插入sql
            runner.update("update Comments set content=? where id=?",
            		ss.getContent(),ss.getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
	}


	public void deleteComments(String id) {
		// TODO Auto-generated method stub
		try {
            //执行插入sql
            runner.update("delete from  Comments  where id=?",
            		Integer.parseInt(id));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
	}


	public List<Comments> selectList() {
		String sql="select * from Comments  ";
        List<Comments> list=null;
        try {
            list= runner.query(sql, new BeanListHandler<Comments>(Comments.class));//添加实体类的适配器进行类的反�?
            return list;
        } catch (Exception e) {//捕获异常
            throw new RuntimeException(e);//抛出运行异常
        }
	}


	public List<Comments> selectCommentsByPid(String pid) {
		String sql="select * from Comments  where  pid = "+pid;
        List<Comments> list=null;
        try {
            list= runner.query(sql, new BeanListHandler<Comments>(Comments.class));//添加实体类的适配器进行类的反�?
            return list;
        } catch (Exception e) {//捕获异常
            throw new RuntimeException(e);//抛出运行异常
        }
	}

}
