package com.music.servlet;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.entity.Type;
import com.music.service.TypeService;

public class TypeServlet extends BaseServlet{
	
	private TypeService service =new TypeService();

	 public TypeServlet() {
	        super();
	    }
	 
	//分页加模糊查询类型
	protected void TypeList(HttpServletRequest request, HttpServletResponse response) throws Exception {//跳转到添加用户界�?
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
        List<Type> list=service.getTypePage(pageNum,pageSize,map);
        request.setAttribute("list",list); //绑定参数
        int nums=service.queryTypeCount(map); //查询总数
        int totalPage=(nums%pageSize==0)? (nums/pageSize):(nums/pageSize+1);
        request.setAttribute("cp",pageNum); //当前�?
        request.setAttribute("tp",totalPage); //总页�?

        request.getRequestDispatcher("/WEB-INF/views/type/list.jsp").forward(request,response); //页面转发
	}
	

	
    
    //去新增
    protected void toAddType(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
        request.getRequestDispatcher("/WEB-INF/views/type/add.jsp").forward(request,response); //页面转发
    }
    
    //新增类型
    protected void addType(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
        String names = request.getParameter("names");
    	Type ss = new  Type();
    	ss.setNames(names);
    	service.addType(ss);
        response.sendRedirect(request.getContextPath()+"/TypeServlet?action=TypeList");//重定向防止重复提交哦
       
    }
    
    
    protected void toUpdateType(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
        String id=request.getParameter("id");
        Type Type = service.selectType(id);
        request.removeAttribute("msg");
        request.setAttribute("Type" ,Type);
        request.getRequestDispatcher("/WEB-INF/views/type/update.jsp").forward(request,response); //页面转发

    }
    //修改类型信息
    protected void updateType(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
    	 String names=request.getParameter("names");
         String id=request.getParameter("tid");

         Type Type = new Type();
         Type.setNames(names);
         Type.setId(Integer.parseInt(id));
	     service.updateType(Type);
		 response.sendRedirect(request.getContextPath()+"/TypeServlet?action=TypeList");//重定向防止重复提交哦
    }
    
    //删除类型
    protected void deleteType(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
   	     String id=request.getParameter("id");
	     service.deleteType(id);
	     response.sendRedirect(request.getContextPath()+"/TypeServlet?action=TypeList");//重定向防止重复提交哦
   }
    
    
    
}
