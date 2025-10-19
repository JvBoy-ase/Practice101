package practice.day.com;






import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Practice101Application {

	public static void main(String[] args) {
		SpringApplication.run(Practice101Application.class, args);
		
		
		
		//String name = "Henry Loyogoy";
		//String pass = "12356";
		//UsersDAOImpl.updateUser(name, pass, 5);
		
		UsersDAOImpl.deleteUser(1);
		
		//UsersDAOImpl.addUser(name , pass);
		
		
		UsersDAOImpl get = new UsersDAOImpl();
		get.getByID();

		
		
		
		
		
	}

}
