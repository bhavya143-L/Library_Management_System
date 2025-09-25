package klu.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import klu.model.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users, String> {
	@Query("select count(U) from Users U where U.email=:emailid")
	  public int validateEmail(@Param("emailid") String emailid);
}