package com.monica.controller;

import com.monica.pojo.Result;
import com.monica.utils.AliyunOSSProperties;
import com.monica.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @Autowired
    private AliyunOSSProperties properties;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return Result.error("上传文件不能为空");
        }
        log.info("文件上传：{}", file.getOriginalFilename());

        // 保留原扩展名，文件名用 UUID 避免重名覆盖
        String originalName = file.getOriginalFilename();
        String ext = "";
        if (originalName != null && originalName.contains(".")) {
            ext = originalName.substring(originalName.lastIndexOf("."));
        }
        String key = UUID.randomUUID() + ext;

        aliyunOSSOperator.uploadFile(key, file.getBytes());

        String url = buildUrl(key);
        log.info("上传成功，访问地址：{}", url);
        return Result.success(url);
    }

    /**
     * 拼接访问地址：https://{bucket}.{endpoint域名}/{key}
     */
    private String buildUrl(String key) {
        String endpoint = properties.getEndpoint().replaceFirst("^https?://", "");
        return "https://" + properties.getBucket() + "." + endpoint + "/" + key;
    }
}
