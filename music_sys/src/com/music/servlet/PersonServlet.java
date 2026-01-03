package com.music.servlet;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import com.music.entity.Person;
import com.music.service.PersonService;

public class PersonServlet extends BaseServlet{
	
	private PersonService service =new PersonService();

	 public PersonServlet() {
	        super();
	    }
	 
	protected void PersonList(HttpServletRequest request, HttpServletResponse response) throws Exception {//跳转到添加用户界�?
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
        List<Person> list=service.getPersonPage(pageNum,pageSize,map);
        request.setAttribute("list",list); //绑定参数
        int nums=service.queryPersonCount(map); //查询总数
        int totalPage=(nums%pageSize==0)? (nums/pageSize):(nums/pageSize+1);
        request.setAttribute("cp",pageNum); //当前�?
        request.setAttribute("tp",totalPage); //总页�?

        request.getRequestDispatcher("/WEB-INF/views/person/list.jsp").forward(request,response); //页面转发
	}
	

	
//	//模糊查询
//    protected void selectPersonLike(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
//        String name=request.getParameter("name");
//        List<Person> list=service.selectPersonLike(name);
//        if(null == list || list.size() ==0 ){
//            request.setAttribute("msg" ,"无此信息");
//            request.getRequestDispatcher("/WEB-INF/views/person/Person_list.jsp").forward(request,response); //页面转发
//        }else {
//            request.removeAttribute("msg");
//            request.setAttribute("list" ,list);
//            request.getRequestDispatcher("/WEB-INF/views/person/Person_list.jsp").forward(request,response); //页面转发
//        }
//    }
    
    protected void toAddPerson(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
        request.getRequestDispatcher("/WEB-INF/views/person/add.jsp").forward(request,response); //页面转发
    }
    
    
    protected void addPerson(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
    	Person ss = fileUpload(request);
	    service.addPerson(ss);
        response.sendRedirect(request.getContextPath()+"/PersonServlet?action=PersonList");//重定向防止重复提交哦
       
    }
    
    private Person fileUpload(HttpServletRequest request) {
    	Person ss=new Person();
		try {
		DiskFileItemFactory factory = new DiskFileItemFactory();
		ServletFileUpload upload = new ServletFileUpload(factory);
		List<FileItem> list = upload.parseRequest(request);
		for(FileItem item : list){
			if(item.isFormField()){
				String name = item.getFieldName();
				String value = item.getString("UTF-8");
				BeanUtils.setProperty(ss, name, value);
			}else{
				String filename = item.getName();
				String savefilename = makeFileName(filename);
				//String savepath="D:\\WorkspaceForZGN\\book_system\\WebContent\\img\\";
				String savepath="D:\\upload\\";
				InputStream in = item.getInputStream();
				FileOutputStream out = new FileOutputStream(savepath + "\\" + savefilename);
				int len = 0;
				byte buffer[] = new byte[1024];
				while((len = in.read(buffer)) > 0){
					out.write(buffer, 0, len);
				}
				in.close();
				out.close();
				item.delete();
				ss.setImg(savefilename);
				System.out.println(ss.getImg());
			}
				}
		        return ss;
			} catch (Exception e) {
				e.printStackTrace();
				throw new RuntimeException(e);
			}
	}

	private String makeFileName(String filename) {
		String ext = filename.substring(filename.lastIndexOf(".") + 1);
		return UUID.randomUUID().toString() + "." + ext;
	}
    
	/*
	 * protected void toUpdatePerson(HttpServletRequest request, HttpServletResponse
	 * response) throws Exception {//条件查询 String id=request.getParameter("id");
	 * Person Person = service.selectPerson(id); request.removeAttribute("msg");
	 * request.setAttribute("Person" ,Person);
	 * request.getRequestDispatcher("/WEB-INF/views/person/update.jsp").forward(
	 * request,response); //页面转发
	 * 
	 * } //修改学生信息 protected void updatePerson(HttpServletRequest request,
	 * HttpServletResponse response) throws Exception {//条件查询 Object type
	 * =request.getSession().getAttribute("flag"); String
	 * stno=request.getParameter("stno"); String pwd=request.getParameter("pwd");
	 * String name=request.getParameter("name"); String
	 * email=request.getParameter("email"); String
	 * sums=request.getParameter("sums"); String id=request.getParameter("sid");
	 * 
	 * Person Person = new Person(); Person.setEmail(email); Person.setName(name);
	 * Person.setPwd(pwd); Person.setStno(stno); //
	 * Person.setSums(Double.parseDouble(sums)); Person.setId(Integer.parseInt(id));
	 * // Person.setSums(sums != null ? Double.parseDouble(sums): 0);
	 * service.updatePerson(Person); if(type != null &&
	 * type.toString().equals("1")){ response.sendRedirect(request.getContextPath()+
	 * "/PersonServlet?action=PersonList");//重定向防止重复提交哦 }else{
	 * response.sendRedirect(request.getContextPath()+
	 * "/IndexServlet?action=toSet&id="+id); } }
	 */
    protected void deletePerson(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
   	     String id=request.getParameter("id");
	     service.deletePerson(id);
	     response.sendRedirect(request.getContextPath()+"/PersonServlet?action=PersonList");//重定向防止重复提交哦
   }
    
    
    
}
