package com.music.service;

import java.util.List;
import java.util.Map;

import com.music.dao.CommentsDao;
import com.music.entity.Comments;

public class CommentsService {
	
	CommentsDao dao = new CommentsDao();

	public List<Comments> getCommentsPage(int pageNum, int pageSize,Map map) {
		// TODO Auto-generated method stub
		return dao.getCommentsPage(pageNum,pageSize,map);
	}
	
	public List<Comments> selectList() {
		// TODO Auto-generated method stub
		return dao.selectList();
	}

	public int queryCommentsCount(Map map) {
		// TODO Auto-generated method stub
		return dao.queryCommentsCount(map);
	}

	public void addComments(Comments ss) {
		// TODO Auto-generated method stub
		dao.addComments(ss);
	}

	public Comments selectComments(String id) {
		// TODO Auto-generated method stub
		return dao.selectComments(id);
	}

	public void updateComments(Comments Comments) {
		// TODO Auto-generated method stub
		dao.updateComments(Comments);
	}

	public void deleteComments(String id) {
		// TODO Auto-generated method stub
		dao.deleteComments(id);
	}

	public List<Comments> selectCommentsByPid(String pid) {
		// TODO Auto-generated method stub
		return 	dao.selectCommentsByPid(pid);
	}

}
