package com.music.servlet;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import com.music.entity.Admin;
import com.music.entity.Cart;
import com.music.entity.Music;
import com.music.entity.Person;
import com.music.entity.Type;
import com.music.entity.User;
import com.music.service.MusicService;
import com.music.service.PersonService;
import com.music.service.TypeService;
import com.music.util.WebUtils;
import com.music.util.MyUtil;

public class MusicServlet extends BaseServlet{
	
	private MusicService service =new MusicService();
	
	TypeService ts = new TypeService();
	
	PersonService ps = new PersonService();

	 public MusicServlet() {
	        super();
	    }
	 
	//分页加模糊查询音乐
	protected void MusicList(HttpServletRequest request, HttpServletResponse response) throws Exception {//跳转到添加用户界�?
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
        List<Music> list=service.getMusicPage(pageNum,pageSize,map);
        request.setAttribute("list",list); //绑定参数
        int nums=service.queryMusicCount(map); //查询总数
        int totalPage=(nums%pageSize==0)? (nums/pageSize):(nums/pageSize+1);
        request.setAttribute("cp",pageNum); //当前�?
        request.setAttribute("tp",totalPage); //总页�?

        request.getRequestDispatcher("/WEB-INF/views/music/list.jsp").forward(request,response); //页面转发
	}
	

	
//	//模糊查询
//    protected void selectMusicLike(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
//        String name=request.getParameter("name");
//        List<Music> list=service.selectMusicLike(name);
//        if(null == list || list.size() ==0 ){
//            request.setAttribute("msg" ,"无此信息");
//            request.getRequestDispatcher("/WEB-INF/views/music/Music_list.jsp").forward(request,response); //页面转发
//        }else {
//            request.removeAttribute("msg");
//            request.setAttribute("list" ,list);
//            request.getRequestDispatcher("/WEB-INF/views/music/Music_list.jsp").forward(request,response); //页面转发
//        }
//    }
    
    //去新增音乐页
    protected void toAddMusic(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
    	List<Type> typeList = ts.selectList();
    	List<Person> personList =ps.selectList(); 
    	request.setAttribute("typeList", typeList);
    	request.setAttribute("personList", personList);
        request.getRequestDispatcher("/WEB-INF/views/music/add.jsp").forward(request,response); //页面转发
    }
    
    
    
    //新增音乐
    protected void addMusic(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
        Admin admin = (Admin)request.getSession().getAttribute("admin");
    	Music ss = fileUpload(request);
    	ss.setTimes(new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date()));
    	ss.setAlltime(WebUtils.message("D:\\upload\\"+ss.getUrl()));
    	 service.addMusic(ss);
          response.sendRedirect(request.getContextPath()+"/MusicServlet?action=MusicList");//重定向防止重复提交哦
       
    }
    
    private Music fileUpload(HttpServletRequest request) {
    	Music ss=new Music();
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
				if(savefilename.contains("jpg") || savefilename.contains("jpeg")
						|| savefilename.contains("png")|| savefilename.contains("gif")|| savefilename.contains("bmp")) {
					ss.setImg(savefilename);
				}else {
					ss.setUrl(savefilename);
				}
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
    
    protected void toUpdateMusic(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
        String id=request.getParameter("id");
        Music Music = service.selectMusic(id);
        List<Type> typeList = ts.selectList();
    	List<Person> personList =ps.selectList(); 
    	request.setAttribute("typeList", typeList);
    	request.setAttribute("personList", personList);
        request.removeAttribute("msg");
        request.setAttribute("Music" ,Music);
        request.getRequestDispatcher("/WEB-INF/views/music/update.jsp").forward(request,response); //页面转发

    }
    //修改音乐信息
    protected void updateMusic(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
    	 String names=request.getParameter("names");
    	 String creater=request.getParameter("creater");
    	 String type=request.getParameter("type");
         String id=request.getParameter("mid");

         Music Music = new Music();
         Music.setNames(names);
         Music.setCreater(creater);
         Music.setType(type);
        // Music.setSums(Double.parseDouble(sums));
         Music.setId(Integer.parseInt(id));
        // Music.setSums(sums != null ? Double.parseDouble(sums): 0);
	     service.updateMusic(Music);
		     response.sendRedirect(request.getContextPath()+"/MusicServlet?action=MusicList");//重定向防止重复提交哦
    }
    
    //删除音乐
    protected void deleteMusic(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
   	     String id=request.getParameter("id");
	     service.deleteMusic(id);
	     response.sendRedirect(request.getContextPath()+"/MusicServlet?action=MusicList");//重定向防止重复提交哦
   }
    
    protected void upload(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//File downLoadFileDir=new File(getServletContext().getRealPath("/uploadFiles"));
		String id = request.getParameter("id");
		Music mm = service.selectMusic(id);
		if(mm != null) {
			service.updateMusicDownCount(mm.getDowncount()+1,mm.getId());
		}
		
		File downLoadFileDir=new File("D:\\upload");
		String aFileName=null;//要下载的文件名
		FileInputStream in=null;
		ServletOutputStream out=null;
		request.setCharacterEncoding("utf-8");
		try{
			aFileName=request.getParameter("resPath");
			response.setHeader("Content-Type","application/x-msdownload");//设置下载文件使用的报头
			response.setHeader("Content-Disposition","attachment;filename="+MyUtil.toUTF8String(aFileName));
			in=new FileInputStream(downLoadFileDir+File.separator+aFileName);//读入文件
			out=response.getOutputStream();//得到输出流,用于向客户端输出二进制数据
			out.flush();
			int aRead=0;
			byte b[]=new byte[1024];
			while((aRead=in.read(b))!=-1 && in!=null){
			out.write(b,0,aRead);}
			out.flush();
			in.close();
			out.close();
			}catch(Throwable e){
				e.printStackTrace();
	       }

	}
    
    //修改音乐播放次数
    protected void updateMusicCounts(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
         String id=request.getParameter("id");

         Music Music = service.selectMusic(id);
         Music.setOpencount(Music.getOpencount()+1);
	     service.updateMusicCounts(Music);
    }
    
    
    //收藏音乐
    protected void addCart(HttpServletRequest request, HttpServletResponse response) throws Exception {//条件查询
        String message = "no";  
    	String mid=request.getParameter("mid");
    	  User user = (User)request.getSession().getAttribute("user");
    	  if(user!=null) {
    		  Cart cart = service.selectCartByUidAndMid(mid,user.getId());
    		  if(cart == null) {
    			  Cart data = new Cart();
        		  data.setUid(user.getId());
        		  data.setMid(Integer.parseInt(mid));
        		  service.addCart(data);
        		  message = "yes";
    		  }else {
        		  message = "is";

    		  }
    	  }
    	  response.getWriter().print(message); 
    }
    
    
    
}
