package com.dailygroupcode.foodeiblog.service.imp;

import com.dailygroupcode.foodeiblog.dto.response.ApiResponse;
import com.dailygroupcode.foodeiblog.model.Media;
import com.dailygroupcode.foodeiblog.repository.MediaRepository;
import com.dailygroupcode.foodeiblog.service.IMediaService;
import jakarta.annotation.Resource;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@Slf4j
@Transactional
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class MediaService implements IMediaService {
    @Value("${file.upload-dir}")
    String uploadDir;
    @Autowired
    MediaRepository mediaRepository;


    public void deletePost(String id, String page) {
        mediaRepository.deletePost(id, page);
    }

    // upload 1 file
    public String uploadFile(MultipartFile file) throws IOException {
        try {
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            String originalName = file.getOriginalFilename(); // lay ten goc cua file
            String fileName = UUID.randomUUID() + "_" + originalName;
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            return "/api/media/" + fileName;


        } catch (IOException e) {
            throw new RuntimeException("loi khi upload file" + e.getMessage());
        }
        }
//        // update nhieu file
//     public ApiResponse<List<String>> uploadMultiple (MultipartFile[] files){
//            List<String> urls = new ArrayList<>();
//            for (MultipartFile file : files) {
//                urls.add(uploadFile[].file);
//            }
//            return new ApiResponse<>(200, "Upload nhieu file thanh cong", urls);
//
//        }
//
//    }

//    public ResponseEntity<Media> getFile(String filename) {
//        try {
//            Path filePath = Paths.get(uploadDir).resolve(filename).normalize();
//            Media media = new Media(filePath.getFileName());
//            if (media.equals()) {
//                return ResponseEntity.ok()
//                        .header(HttpHeaders.CONTENT_DISPOSITION,
//                                "inline; filename =\"" + media.getFileName() +"\"");
//                .body(media);
//            } else {
//                return ResponseEntity.notFound().build();
//            }
//
//        } catch (MalformedURLException e) {
//            return ResponseEntity.badRequest().build();
//        }
//    }



}


























/*


















package com.example.foodeiblog.service;

import com.example.foodeiblog.dto.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.*;
        import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MediaService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    // 🔹 Upload 1 file
    public String uploadFile(MultipartFile file) {
        try {
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String originalName = file.getOriginalFilename();
            String fileName = UUID.randomUUID() + "_" + originalName;
            Path filePath = uploadPath.resolve(fileName);

            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // Trả về đường dẫn truy cập file qua API
            return "/api/media/" + fileName;

        } catch (IOException e) {
            throw new RuntimeException("Lỗi khi upload file: " + e.getMessage());
        }
    }

    // 🔹 Upload nhiều file
    public ApiResponse<List<String>> uploadMultiple(MultipartFile[] files) {
        List<String> urls = new ArrayList<>();
        for (MultipartFile file : files) {
            urls.add(uploadFile(file));
        }
        return new ApiResponse<>(200, "Upload nhiều file thành công", urls);
    }

    // 🔹 Lấy file từ server (dùng khi client gọi /api/media/{filename})
    public ResponseEntity<Resource> getFile(String filename) {
        try {
            Path filePath = Paths.get(uploadDir).resolve(filename).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists()) {
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION,
                                "inline; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (MalformedURLException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}


 */