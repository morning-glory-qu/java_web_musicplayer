package com.music.dao;

import java.util.List;
import java.util.Map;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import com.music.entity.Cart;
import com.music.entity.Music;
import com.music.util.C3p0Utils;

public class MusicDao {
	
	private QueryRunner runner=new QueryRunner(C3p0Utils.getDs());


	public List<Music> getMusicPage(int pageNum, int pageSize,Map map) {
		String sql="select * from Music  where  1 = 1 ";
		if(map.get("names") != null && !map.get("names").toString().equals("")) {
			sql+=" and names like  '%"+map.get("names")+"%'";
		}
		if(map.get("type") != null && !map.get("type").toString().equals("")) {
			sql+=" and type =  '"+map.get("type")+"'";
		}
		if(map.get("creater") != null && !map.get("creater").toString().equals("")) {
			sql+=" and creater =  '"+map.get("creater")+"'";
		}
		sql += " limit ?,? ";
        int startNo=(pageNum-1)*pageSize;
        List<Music> list=null;
        try {
            list= runner.query(sql, new BeanListHandler<Music>(Music.class),new Object[] {startNo,pageSize});//添加实体类的适配器进行类的反�?
            return list;
        } catch (Exception e) {//捕获异常
            throw new RuntimeException(e);//抛出运行异常
        }
	}


	public int queryMusicCount(Map map) {
		String sql="select count(*) from Music where 1 = 1 ";
		if(map.get("names") != null && !map.get("names").toString().equals("")) {
			sql+=" and names like  '%"+map.get("names")+"%'";
		}
		if(map.get("type") != null && !map.get("type").toString().equals("")) {
			sql+=" and type =  '"+map.get("type")+"'";
		}
		if(map.get("creater") != null && !map.get("creater").toString().equals("")) {
			sql+=" and creater =  '"+map.get("creater")+"'";
		}
        try {
            Long count =  (Long) runner.query(sql, new ScalarHandler());
            return count.intValue();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
	}



	public void addMusic(Music ss) {
		// TODO Auto-generated method stub
		 try {
	            //执行插入sql
	            runner.update("insert into Music(names,creater,times,alltime,img,url,type) values (?,?,?,?,?,?,?)",
	            		ss.getNames(),ss.getCreater(),ss.getTimes(),ss.getAlltime(),ss.getImg(),ss.getUrl(),ss.getType());
	        } catch (Exception e) {
	            throw new RuntimeException(e);
	        }

	}


	public Music selectMusic(String id) {
		try {//
            return runner.query("select * from Music where id=?", new BeanHandler<Music>(Music.class),Integer.parseInt(id));
        } catch (Exception e) {
            throw new RuntimeException(e);//抛出运行异常
        }
	}


	public void updateMusic(Music ss) {
		// TODO Auto-generated method stub
		try {
            //执行插入sql
            runner.update("update Music set names=?,creater=?,type=? where id=?",
            		ss.getNames(),ss.getCreater(),ss.getType(),ss.getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
	}


	public void deleteMusic(String id) {
		// TODO Auto-generated method stub
		try {
            //执行插入sql
            runner.update("delete from  Music  where id=?",
            		Integer.parseInt(id));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
	}


	public void updateMusicDownCount(Integer counts, Integer id) {
		// TODO Auto-generated method stub
		try {
            //执行插入sql
            runner.update("update Music set downcount=? where id=?",
            		counts,id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
	}


	public List<Music> selectMusicByCreater(String names) {
		String sql="select * from Music  where  creater = '"+names+"'";
        List<Music> list=null;
        try {
            list= runner.query(sql, new BeanListHandler<Music>(Music.class));//添加实体类的适配器进行类的反�?
            return list;
        } catch (Exception e) {//捕获异常
            throw new RuntimeException(e);//抛出运行异常
        }
	}


	public List<Music> selectMusicList(Map map) {
		String sql="select * from Music  where  1 = 1 ";
		if(map.get("names") != null && !map.get("names").toString().equals("")) {
			sql+=" and names like  '%"+map.get("names")+"%'";
		}
		if(map.get("type") != null && !map.get("type").toString().equals("")) {
			sql+=" and type =  '"+map.get("type")+"'";
		}
		if(map.get("creater") != null && !map.get("creater").toString().equals("")) {
			sql+=" and creater =  '"+map.get("creater")+"'";
		}
        List<Music> list=null;
        try {
            list= runner.query(sql, new BeanListHandler<Music>(Music.class));//添加实体类的适配器进行类的反�?
            return list;
        } catch (Exception e) {//捕获异常
            throw new RuntimeException(e);//抛出运行异常
        }
	}


	public void updateMusicCounts(Music music) {
		// TODO Auto-generated method stub
		try {
            //执行插入sql
            runner.update("update Music set opencount=? where id=?",
            		music.getOpencount(),music.getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
	}


	public Cart selectCartByUidAndMid(String mid, Integer id) {
		try {//
            return runner.query("select * from cart where mid=? and uid=?", new BeanHandler<Cart>(Cart.class),Integer.parseInt(mid),id);
        } catch (Exception e) {
            throw new RuntimeException(e);//抛出运行异常
        }
	}


	public void addCart(Cart data) {
		// TODO Auto-generated method stub
		 try {
	            //执行插入sql
	            runner.update("insert into cart(mid,uid) values (?,?)",
	            		data.getMid(),data.getUid());
	        } catch (Exception e) {
	            throw new RuntimeException(e);
	        }
	}


	public List<Cart> selectCartMusic(Map map) {
		String sql="select * from cart  where  1 = 1 ";
		if(map.get("uid") != null && !map.get("uid").toString().equals("")) {
			sql+=" and uid =  "+map.get("uid");
		}
        List<Cart> list=null;
        try {
            list= runner.query(sql, new BeanListHandler<Cart>(Cart.class));//添加实体类的适配器进行类的反�?
            return list;
        } catch (Exception e) {//捕获异常
            throw new RuntimeException(e);//抛出运行异常
        }
	}



}
