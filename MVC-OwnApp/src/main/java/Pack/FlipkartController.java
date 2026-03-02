package Pack;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class FlipkartController
{

	@RequestMapping("/flipkart")
	public String registeringFlipkart()
	{
		
		
		return "home";  
	}
	
	
	
}
