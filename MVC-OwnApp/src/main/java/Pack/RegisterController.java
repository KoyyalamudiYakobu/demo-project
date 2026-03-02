package Pack;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import Pack.service.UserService;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class RegisterController
{

	@Autowired
	UserService userService;
	
	@RequestMapping("/register")
	public String  loadUserRegistationFrom()
	{
		
		// configuring jsp file  name which has to be Loaded
	
		
		return "userRegister";
		
	}

	@RequestMapping( path="user/register",method=RequestMethod.POST)
	public ModelAndView UserRegister( HttpServletRequest request)
	{
		
		// logic for reading data from Request
		
		
		String name=request.getParameter("fullname");
	
		String email=request.getParameter("email");
		
		String password=request.getParameter("password");
		
	String mobileNo=request.getParameter("contact");
		
	

	 System.out.println(name);
     System.out.println(email);
     System.out.println(password);
	 System.out.println(mobileNo);
	// To Do : pass this Data to Service Layer
	 
	 
	 String response=userService.createUser(email, name, password, mobileNo);
	 
	 
		ModelAndView modelandview=new ModelAndView();
		
		modelandview.setViewName("result");
		
		
		modelandview.addObject("result",response+":::-->"+email);
		
	
		return modelandview;
		
	}
	

	
	
}
