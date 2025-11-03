package com.dailygroupcode.foodeiblog.controller;

import com.dailygroupcode.foodeiblog.dto.response.ApiResponse;
import com.dailygroupcode.foodeiblog.service.imp.MediaService;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@Slf4j
@RequestMapping("/api/media")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor

public class MediaController {
    MediaService mediaService;

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse<String>> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        String file_url = mediaService.uploadFile(file);
        return ResponseEntity.ok(new ApiResponse<>(200, "Tai len thanh cong", file_url));
    }
}

//    @PostMapping("/upload-multiple")// upload nhieu file
//    public ResponseEntity<ApiResponse<?>> uploadMultipleFiles(@RequestParam("files",MultipartFile[] files)){
//        return ResponseEntity.ok(mediaService.uploadMedia(file));
//    }
    // lay file hien anh
//    @GetMapping("/{filename:.+}")
//    public ResponseEntity<?> getFile(@PathVariable String filename){
//        return mediaService.getFileName(filename);
//    }
//}
