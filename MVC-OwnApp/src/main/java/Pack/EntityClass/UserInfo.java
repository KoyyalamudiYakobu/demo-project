package Pack.EntityClass;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="usernfo")
public class UserInfo 
{


	private String name;
	@Id
	private String email;
	private String password;
	private String mobileNO;
	
	
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getMobileNO() {
		return mobileNO;
	}
	public void setMobileNO(String mobileNO) {
		this.mobileNO = mobileNO;
	}
	
	
	@Override
	public String toString() {
		return "UserInfo [name=" + name + ", email=" + email + ", password=" + password + ", mobileNO=" + mobileNO
				+ "]";
	}
	
	
	
	
}
