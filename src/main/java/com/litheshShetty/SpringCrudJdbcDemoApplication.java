package com.litheshShetty;

import com.litheshShetty.entity.User;
import com.litheshShetty.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class SpringCrudJdbcDemoApplication implements CommandLineRunner {
	@Autowired
	private UserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(SpringCrudJdbcDemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

//	    ----------------Insertion-----------------------
//		User user2 = new User("Chiru","chiru@gmail.com","Male","Karwar");
//		boolean status = userRepository.insertUser(user2);
//		if (status)
//			System.out.println("Insertion Successful");
//		else
//			System.out.println("Insertion failed");

//	    -------------------Update-----------------
//		User user2 = new User("Kiran","kiran@gmail.com","Male","Karwar");
//		boolean status = userRepository.updateUser(user2);
//		if (status)
//			System.out.println("Updated Successful");
//		else
//			System.out.println("Update failed");


//		-----------------------Delete-------------------------
//		boolean status = userRepository.deleteUser("karwar");
//		if (status)
//			System.out.println("Deletion Successful");
//		else
//			System.out.println("Deletion failed");


		List<User> list = userRepository.selectQuery();
		for(User l: list){
			System.out.println("Name: "+l.getName());
			System.out.println("email: "+l.getEmail());
			System.out.println("gender: "+l.getGender());
			System.out.println("city: "+l.getCity());
			System.out.println("-------------------");
		}
	}
}