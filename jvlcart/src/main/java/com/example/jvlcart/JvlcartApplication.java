////package com.example.jvlcart;
////
////import io.github.cdimascio.dotenv.Dotenv;
////import org.springframework.boot.SpringApplication;
////import org.springframework.boot.autoconfigure.SpringBootApplication;
////import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration;
////
////@SpringBootApplication
////public class JvlcartApplication {
////	Dotenv dotenv=Dotenv.configure().directory("./").ignoreIfMalformed().ignoreIfMissing().load();
////
////	if (dotenv.get("DB_URL") != null) {
////		System.setProperty("DB_URL", dotenv.get("DB_URL"));
////	}
////
////if (dotenv.get("DB_USER") != null) {
////		System.setProperty("DB_USER", dotenv.get("DB_USER"));
////	}
////
////if (dotenv.get("DB_PASS") != null) {
////		System.setProperty("DB_PASS", dotenv.get("DB_PASS"));
////	}
////	public static void main(String[] args) {
////		SpringApplication.run(JvlcartApplication.class, args);
////	}
////
////}
//
//
//package com.example.jvlcart;
//
//import io.github.cdimascio.dotenv.Dotenv;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//@SpringBootApplication
//public class JvlcartApplication {
//
//	public static void main(String[] args) {
//
//		Dotenv dotenv = Dotenv.configure()
//				.directory("./")
//				.ignoreIfMalformed()
//				.ignoreIfMissing()
//				.load();
//
//		String dbUrl = dotenv.get("DB_URL");
//		String dbUser = dotenv.get("DB_USER");
//		String dbPass = dotenv.get("DB_PASS");
//
//		if (dbUrl != null) {
//			System.setProperty("DB_URL", dbUrl);
//		}
//
//		if (dbUser != null) {
//			System.setProperty("DB_USER", dbUser);
//		}
//
//		if (dbPass != null) {
//			System.setProperty("DB_PASS", dbPass);
//		}
//
//		SpringApplication.run(JvlcartApplication.class, args);
//	}
//}
//
//
//
//


package com.example.jvlcart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JvlcartApplication {

	public static void main(String[] args) {
		SpringApplication.run(JvlcartApplication.class, args);
	}
}