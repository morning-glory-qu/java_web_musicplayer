package com.music.servlet;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.entity.Cart;
import com.music.entity.Comments;
import com.music.entity.Music;
import com.music.entity.Person;
import com.music.entity.Type;
import com.music.entity.User;
import com.music.service.CommentsService;
import com.music.service.MusicService;
import com.music.service.PersonService;
import com.music.service.TypeService;
import com.music.service.UserService;

public class IndexServlet extends BaseServlet{
	
	TypeService ts = new TypeService();
	
	MusicService ms = new  MusicService();
	
	PersonService ps = new PersonService();
	
	 UserService us =new UserService();

	 
		private CommentsService cs =new CommentsService();


	 public IndexServlet() {
	        super();
	    }
	
	/**
	 * 去主页面
	 * @param request
	 * @param response
	 */
	 protected void toIndex(HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub
		try {
			String type = request.getParameter("type");
			String names = request.getParameter("names");
			Map map = new HashMap();
			map.put("type", type);
			map.put("names", names);
			List<Person> personList = ps.selectList();
			for(Person pp : personList) {
				List<Music> mmlist = ms.selectMusicByCreater(pp.getNames());
				if(mmlist != null && mmlist.size()>0) {
					pp.setAllMusic(mmlist.size());
					int total = 0;
					for(Music mm : mmlist) {
						total+=mm.getOpencount();
					}
					pp.setAllListen(total);
				}else {
					pp.setAllMusic(0);
					pp.setAllListen(0);
				}
			}
			List<Type> typeList = ts.selectList();
			request.setAttribute("personList", personList);
			request.setAttribute("typeList", typeList);
			
			String p=request.getParameter("p");//接收页码
	        int pageSize=6;//每页显示5条
	        int pageNum=1; //默认第一页
	        if(p!=null){
	            pageNum= Integer.parseInt(p);
	        }
	        //调用分页查询
	        List<Music> musicList=ms.getMusicPage(pageNum,pageSize,map);
	        //携带参数到页面
	        int nums=ms.queryMusicCount(map); //查询总数
	        //计算总页数
	        int totalPage=(nums%pageSize==0)? (nums/pageSize):(nums/pageSize+1);
	        request.setAttribute("cp",pageNum); //当前页
	        request.setAttribute("tp",totalPage); //总页数
	        request.setAttribute("musicList" ,musicList);
	        request.setAttribute("names" ,names);
            request.getRequestDispatcher("/WEB-INF/views/index/index.jsp").forward(request, response);
		}catch(Exception e){
			e.printStackTrace();
		}  
	}
	 
	//歌单页面
	 protected void toRelease(HttpServletRequest request, HttpServletResponse response) {
			// TODO Auto-generated method stub
			try {
				String pid = request.getParameter("pid");
				String names = request.getParameter("names");
				String type = request.getParameter("type");
				Map map = new HashMap();
				map.put("type", type);
				map.put("names", names);
				
				Person pp = ps.selectPerson(pid);
				List<Comments> commentList = cs.selectCommentsByPid(pid);
				for(Comments data :  commentList) {
					data.setUser(us.selectUser(data.getUid().toString()));
				}
				request.setAttribute("commentList", commentList);
				request.setAttribute("counts", commentList.size());

				List<Music> mmlist = ms.selectMusicByCreater(pp.getNames());
				if(mmlist != null && mmlist.size()>0) {
					pp.setAllMusic(mmlist.size());
					int total = 0;
					for(Music mm : mmlist) {
						total+=mm.getOpencount();
					}
					pp.setAllListen(total);
				}else {
					pp.setAllMusic(0);
					pp.setAllListen(0);
				}
				List<Type> typeList = ts.selectList();
				request.setAttribute("person", pp);
				request.setAttribute("typeList", typeList);
				map.put("creater", pp.getNames());
				String p=request.getParameter("p");//接收页码
		        int pageSize=6;//每页显示5条
		        int pageNum=1; //默认第一页
		        if(p!=null){
		            pageNum= Integer.parseInt(p);
		        }
		       
		        List<Music> musicList=ms.selectMusicList(map);
		        request.setAttribute("names" ,names);
		        request.setAttribute("musicList" ,musicList);
		        //调用分页查询
		        //List<Music> musicList=ms.getMusicPage(pageNum,pageSize,map);
		        //携带参数到页面
//		        int nums=ms.queryMusicCount(map); //查询总数
//		        //计算总页数
//		        int totalPage=(nums%pageSize==0)? (nums/pageSize):(nums/pageSize+1);
//		        request.setAttribute("cp",pageNum); //当前页
//		        request.setAttribute("tp",totalPage); //总页数
//		        request.setAttribute("musicList" ,musicList);
	            request.getRequestDispatcher("/WEB-INF/views/index/release.jsp").forward(request, response);
			}catch(Exception e){
				e.printStackTrace();
			}  
		}
	 
	//我的收藏页面
 protected void toUserMusic(HttpServletRequest request, HttpServletResponse response) {
				// TODO Auto-generated method stub
	try {
	 	
  	    User user = (User)request.getSession().getAttribute("user");

		Map<String,Object> map = new HashMap<>();
		map.put("uid", user!=null?user.getId():null);
		
		List<Cart> cartList = ms.selectCartMusic(map);
		for(Cart data : cartList) {
			data.setMusic(ms.selectMusic(data.getMid().toString()));
			data.setUser(us.selectUser(data.getUid().toString()));
		}
        request.setAttribute("cartList" ,cartList);
        request.getRequestDispatcher("/WEB-INF/views/index/cart.jsp").forward(request, response);
		}catch(Exception e){
			e.printStackTrace();
		}  
	}
 
	 

}
