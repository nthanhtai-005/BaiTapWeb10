package thanhtai.Service;

import org.springframework.web.multipart.MultipartFile;

public interface FileUploadService {
	String uploadFile(MultipartFile file, String uploadPath);

	boolean deleteFile(String fileName, String uploadPath);

	String getFileUrl(String fileName);
}