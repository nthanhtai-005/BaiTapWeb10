package thanhtai.Model;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;
import thanhtai.Validator.ValidVietnameseName;
import thanhtai.Validator.ValidVietnamesePhone;
import thanhtai.Validator.ValidEmail;
import thanhtai.Validator.ValidFileSize;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserProfileModel {

	private Long userId;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public Date getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public String getWebsite() {
		return website;
	}

	public void setWebsite(String website) {
		this.website = website;
	}

	public String getTwitterHandle() {
		return twitterHandle;
	}

	public void setTwitterHandle(String twitterHandle) {
		this.twitterHandle = twitterHandle;
	}

	public String getContactEmail() {
		return contactEmail;
	}

	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}

	public String getCurrentAvatar() {
		return currentAvatar;
	}

	public void setCurrentAvatar(String currentAvatar) {
		this.currentAvatar = currentAvatar;
	}

	public MultipartFile getAvatarFile() {
		return avatarFile;
	}

	public void setAvatarFile(MultipartFile avatarFile) {
		this.avatarFile = avatarFile;
	}

	@NotBlank(message = "Họ tên không được để trống")
	@Size(min = 2, max = 100, message = "Họ tên phải có từ 2 đến 100 ký tự")
	@ValidVietnameseName
	private String fullName;

	@NotBlank(message = "Email không được để trống")
	@Size(max = 100, message = "Email không được vượt quá 100 ký tự")
	@ValidEmail
	private String email;

	@ValidVietnamesePhone
	private String phoneNumber;

	@NotNull(message = "Ngày sinh không được để trống")
	@Past(message = "Ngày sinh phải là ngày trong quá khứ")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date dateOfBirth;

	@NotBlank(message = "Địa chỉ không được để trống")
	@Size(min = 10, max = 200, message = "Địa chỉ phải có từ 10 đến 200 ký tự")
	private String address;

	@Size(max = 500, message = "Mô tả không được vượt quá 500 ký tự")
	private String bio;

	@Pattern(regexp = "^(https?://)?([\\da-z\\.-]+)\\.([a-z\\.]{2,6})([/\\w \\.-]*)*/?$", message = "Website không hợp lệ")
	private String website;

	@Pattern(regexp = "^@[a-zA-Z0-9_]{1,15}$", message = "Twitter handle không hợp lệ (bắt đầu bằng @)")
	private String twitterHandle;

	@Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message = "Email liên hệ không hợp lệ")
	private String contactEmail;

	private String currentAvatar;

	@ValidFileSize(maxSize = 5 * 1024 * 1024, allowedTypes = { "image/jpeg", "image/png",
			"image/gif" }, message = "File ảnh đại diện phải có kích thước tối đa 5MB và định dạng JPG, PNG, GIF")
	private MultipartFile avatarFile;
}