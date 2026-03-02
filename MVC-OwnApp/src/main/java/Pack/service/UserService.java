package Pack.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Pack.EntityClass.UserInfo;
import Pack.repository.DbRepository;

@Service
public class UserService
{
	@Autowired
	DbRepository dbRepository;
	
	

	public UserService()
	{
		System.out.println(" UserService method is Instance created by Spring");
	}
	// method: taking data from Controller
	public String createUser(String email,String name,String password,String contact)
	{
		// create Entity Object 
		
		UserInfo userinfo=new UserInfo();
		userinfo.setEmail(email);
		userinfo.setName(name);
		userinfo.setPassword(password);
		userinfo.setMobileNO(contact);
		
		if(dbRepository.findById(email).isPresent())
		{
		return "Email already Existd. Try New One";
		}
		else {	
		dbRepository.save(userinfo);
		return " User Registration Successfull.";
		}
	}
	
	public Optional<UserInfo> userlogin( String email,String password)
	{

		Optional<UserInfo> u1= dbRepository.findById(email);
		
		return u1  ;
		}
		
	
	public List<UserInfo> loadusers()
	{

		List<UserInfo> u1= dbRepository.findAll();
		
		return u1  ;
		}
	
	
	
	
	
	
	
	}
	
	

	
	
	
	

