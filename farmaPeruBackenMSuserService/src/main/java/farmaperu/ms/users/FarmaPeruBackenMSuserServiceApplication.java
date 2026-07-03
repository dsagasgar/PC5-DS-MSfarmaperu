package farmaperu.ms.users;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class FarmaPeruBackenMSuserServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FarmaPeruBackenMSuserServiceApplication.class, args);
	}

}
