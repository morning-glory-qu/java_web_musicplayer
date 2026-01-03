package com.music.servlet;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.entity.Comments;
import com.music.entity.User;
import com.music.service.CommentsService;
import com.music.service.UserService;

public class CommentsServlet extends BaseServlet{
	
	private CommentsService service =new CommentsService();

	 UserService us =new UserService();

	
	 public CommentsServlet() {
	        super();
	    }
	 
	//分页加模糊查询评论
	protected void CommentsList(HttpServletRequest request, HttpServletResponse response) throws Exception {//跳转到添加用户界�?
		String p=request.getParameter("p");//接收页码
		String names=request.getParameter("names");//接收页码
        System.out.println(p);
        int pageSize=8;//每页显示5�?
        int pageNum=1; //默认第一�?
        if(p!=null){
            pageNum= Integer.parseInt(p);
        }
        Map map = new HashMap();
        map.put("names", names);
        //调用分页查询
        List<Comments> list=service.getCommentsPage(pageNum,pageSize,map);
        for(Comments data :  list) {
			data.setUser(us.selectUser(data.getUid().toString()));
		}
        request.setAttribute("list",list); //绑定参数
        int nums=service.queryCommentsCount(map); //查询总数
        int totalPage=(nums%pageSize==0)? (nums/pageSize):(nums/pageSize+1);
        request.setAttribute("cp",pageNum); //当前�?
        request.setAttribute("tp",totalPage); //总页�?

        request.getRequestDispatcher("/WEB-INF/views/comments/list.jsp").forward(request,response); //页面转发
	}
	

	
    
    //去新增评论
    protected void toAddComments(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
        request.getRequestDispatcher("/WEB-INF/views/comments/add.jsp").forward(request,response); //页面转发
    }
    
    //新增评论
    protected void addComments(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
  	    String message = "no";
    	User user = (User)request.getSession().getAttribute("user");
  	    if(user!=null) {
	  	  	String content = request.getParameter("content");
	        String pid = request.getParameter("pid");
	    	Comments ss = new  Comments();
	    	ss.setContent(content);
	    	ss.setPid(Integer.parseInt(pid));
	    	ss.setUid(user.getId());
	    	ss.setTimes(new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date()));
	    	service.addComments(ss);
	    	message = "yes";
  	    }
  	  response.getWriter().print(message);
       
    }
    
    
    protected void toUpdateComments(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
        String id=request.getParameter("id");
        Comments Comments = service.selectComments(id);
        request.removeAttribute("msg");
        request.setAttribute("Comments" ,Comments);
        request.getRequestDispatcher("/WEB-INF/views/comments/update.jsp").forward(request,response); //页面转发

    }
    
    //删除评论
    protected void deleteComments(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
    	 String message = "no"; 
    	 String id=request.getParameter("id");
	     service.deleteComments(id);
	     message = "yes";
	     response.getWriter().print(message);
   }
    
    
    
}
