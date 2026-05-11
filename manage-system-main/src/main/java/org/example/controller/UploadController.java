package org.example.controller;

import com.example.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/upload")
public class UploadController {
    @PostMapping
    public Result upload(MultipartFile file) throws IOException {
        log.info("上传: {}",  file);
        String originFilename = file.getOriginalFilename();
        String extension = originFilename.substring(originFilename.lastIndexOf("."));
        String newFilename = UUID.randomUUID().toString() + extension;
        file.transferTo(new File("D:/" + newFilename));
        return Result.success();
    }
}
