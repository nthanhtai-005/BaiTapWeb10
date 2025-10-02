package thanhtai.Controller.user;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import thanhtai.Model.UserRegistrationModel;

@Controller
@RequestMapping("/user")
public class UserRegistrationController {

	@GetMapping("/register")
	public String showRegistrationForm(Model model) {
		model.addAttribute("userRegistration", new UserRegistrationModel());
		return "user/register";
	}

	@PostMapping("/register")
	public String processRegistration(@Valid @ModelAttribute("userRegistration") UserRegistrationModel userRegistration,
			BindingResult result, Model model) {

		if (result.hasErrors()) {
			model.addAttribute("userRegistration", userRegistration);
			return "user/register";
		}


		model.addAttribute("success", "Đăng ký thành công! Vui lòng đăng nhập.");
		return "redirect:/login";
	}
}