package com.hjay.mydemo.minio.controller;


import com.hjay.mydemo.minio.service.MinioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


@RequestMapping("/minio")
@RestController
public class MinioController {

    @Autowired
    private MinioService minioService;

    @PostMapping("/upload")
    public String upload(@RequestParam MultipartFile file) {
        try {
            String url = minioService.upload(file);
            return url;
        } catch (Exception e) {
            e.printStackTrace();
            return "fail";
        }
    }

}
