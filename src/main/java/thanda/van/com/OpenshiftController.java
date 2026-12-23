package thanda.van.com;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value="/")
public class OpenshiftController {
	
	@GetMapping("/")
	public String hello() {
		System.out.println("https://www.youtube.com/watch?v=ZJhuVSAKN9Q");
		return "Successfully landed openshift project";
	}

	@GetMapping("/test/{input}")
	public String test(@PathVariable String input) {
		return "Hi {} , successfully registered"+input;
	}
}
