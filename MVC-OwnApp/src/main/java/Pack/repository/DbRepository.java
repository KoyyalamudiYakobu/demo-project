package Pack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Pack.EntityClass.UserInfo;


@Repository
public interface DbRepository extends JpaRepository<UserInfo,String> 
{

	
	
}
