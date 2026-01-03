package com.music.servlet;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.music.entity.Admin;
import com.music.entity.User;
import com.music.service.LoginService;

public class LoginServlet extends BaseServlet{
	
	private LoginService service = new LoginService();

    public LoginServlet() {
        super();
    }
    
	protected void login(HttpServletRequest request, HttpServletResponse response) throws Exception {//璺宠浆鍒版坊鍔犵敤鎴风晫锟??
	    String userName = request.getParameter("userName");
        String password = request.getParameter("password");
        String type = request.getParameter("type");
	  if(type != null && type.equals("1")){//admin
	    	Admin admin = service.selectAdmin(userName,password);
	    	 if (admin == null) {
				  request.setAttribute("msg","管理员不存在或者密码错误?"); //缁戝畾鍙傛暟
				  request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request,response);
             } else {
          	    request.getSession().setAttribute("flag",1);
               request.getSession().setAttribute("admin",admin);
               request.getRequestDispatcher("/WEB-INF/views/main.jsp").forward(request,response);
           }
	    }else if(type != null && type.equals("2")){//瀛︾敓
	    	User ss = service.selectUser(userName,password);
	    	 if (ss == null) {
				  request.setAttribute("msg","用户不存在或者密码错误?"); //缁戝畾鍙傛暟
				  request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request,response);
            } else {
         	    request.getSession().setAttribute("flag",2);
                request.getSession().setAttribute("user",ss);
	 			response.sendRedirect(request.getContextPath()+"/IndexServlet?action=toIndex");
          }
	    }else{
	    	 request.setAttribute("msg","璇烽?夋嫨鐧诲綍瑙掕壊"); 
			  request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request,response);
	    }
	}
 
	protected void toMenu(HttpServletRequest request, HttpServletResponse response) throws Exception {//璺宠浆鍒版坊鍔犵敤鎴风晫锟??
	        request.getRequestDispatcher("/WEB-INF/views/menu.jsp").forward(request,response);
	}
	protected void toTop(HttpServletRequest request, HttpServletResponse response) throws Exception {//璺宠浆鍒版坊鍔犵敤鎴风晫锟??
        request.getRequestDispatcher("/WEB-INF/views/top.jsp").forward(request,response);
	}
	
	protected void welcome(HttpServletRequest request, HttpServletResponse response) throws Exception {//璺宠浆鍒版坊鍔犵敤鎴风晫锟??
        request.getRequestDispatcher("/WEB-INF/views/console.jsp").forward(request,response);
	}

	 protected void loginOut(HttpServletRequest request, HttpServletResponse response) throws Exception {//锟??锟??
	        request.getSession().invalidate();
	        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request,response);

	  }
	 
	 protected void toRegister(HttpServletRequest request, HttpServletResponse response) throws Exception {//璺宠浆鍒版坊鍔犵敤鎴风晫锟??
	        request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request,response);
		}
	 
}
