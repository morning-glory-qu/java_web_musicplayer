package com.music.service;

import java.util.List;
import java.util.Map;

import com.music.dao.MusicDao;
import com.music.entity.Cart;
import com.music.entity.Music;

public class MusicService {

	MusicDao dao = new MusicDao();

	public List<Music> getMusicPage(int pageNum, int pageSize, Map map) {
		// TODO Auto-generated method stub
		return dao.getMusicPage(pageNum, pageSize, map);
	}

	public int queryMusicCount(Map map) {
		// TODO Auto-generated method stub
		return dao.queryMusicCount(map);
	}


	public void addMusic(Music ss) {
		// TODO Auto-generated method stub
		dao.addMusic(ss);
	}

	public Music selectMusic(String id) {
		// TODO Auto-generated method stub
		return dao.selectMusic(id);
	}

	public void updateMusic(Music Music) {
		// TODO Auto-generated method stub
		dao.updateMusic(Music);
	}

	public void deleteMusic(String id) {
		// TODO Auto-generated method stub
		dao.deleteMusic(id);
	}

	public void updateMusicDownCount(Integer counts, Integer id) {
		// TODO Auto-generated method stub
		dao.updateMusicDownCount(counts,id);
	}

	public List<Music> selectMusicByCreater(String names) {
		// TODO Auto-generated method stub
		return dao.selectMusicByCreater( names);
	}

	public List<Music> selectMusicList(Map map) {
		// TODO Auto-generated method stub
		return dao.selectMusicList( map);
	}

	public void updateMusicCounts(Music music) {
		// TODO Auto-generated method stub
		dao.updateMusicCounts(music);
	}

	public Cart selectCartByUidAndMid(String mid, Integer id) {
		// TODO Auto-generated method stub
		return dao.selectCartByUidAndMid(mid,id);
	}

	public void addCart(Cart data) {
		// TODO Auto-generated method stub
		dao.addCart(data);
	}

	public List<Cart> selectCartMusic(Map map) {
		// TODO Auto-generated method stub
		return 	dao.selectCartMusic(map);
	}


}
