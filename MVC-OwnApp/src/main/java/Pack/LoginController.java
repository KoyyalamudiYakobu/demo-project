package Pack;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import Pack.EntityClass.UserInfo;
import Pack.service.UserService;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class LoginController
{
	@Autowired
	UserService userService;
	
	

	@RequestMapping("/log")
	public String userloginMethod()
	{
		
		return "login";
	}
	
	@RequestMapping( path="/userlogin",method=RequestMethod.GET)
	public ModelAndView loginmethod(HttpServletRequest request)
	{
		

		
	
		String email=request.getParameter("email");
		
		String password=request.getParameter("password");
		
	
	

		Optional<UserInfo> response=userService.userlogin(email, password);
	
	 
	 
		ModelAndView modelandview=new ModelAndView();
		
		modelandview.setViewName("result");
		
		if(response.isPresent()) {
			
			
			modelandview.addObject("result"," welcome user :::-->"+email);
		
		}
		else {
		
			modelandview.addObject("result"," user not found please try again:::-->"+email);
		}
		
		return modelandview;
	}
	
	
	
	
}
