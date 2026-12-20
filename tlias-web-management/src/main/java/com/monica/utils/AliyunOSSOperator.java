package com.monica.utils;

import com.aliyun.sdk.service.oss2.OSSClient;
import com.aliyun.sdk.service.oss2.OSSClientBuilder;
import com.aliyun.sdk.service.oss2.credentials.CredentialsProvider;
import com.aliyun.sdk.service.oss2.credentials.EnvironmentVariableCredentialsProvider;
import com.aliyun.sdk.service.oss2.models.PutObjectRequest;
import com.aliyun.sdk.service.oss2.models.PutObjectResult;
import com.aliyun.sdk.service.oss2.transport.BinaryData;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

@Component
public class AliyunOSSOperator {

    @Autowired
    private AliyunOSSProperties properties;

    private OSSClient client;

    @PostConstruct
    public void init() {
        // 凭证从环境变量 OSS_ACCESS_KEY_ID / OSS_ACCESS_KEY_SECRET 读取
        CredentialsProvider provider = new EnvironmentVariableCredentialsProvider();

        OSSClientBuilder builder = OSSClient.newBuilder()
                .credentialsProvider(provider)
                .region(properties.getRegion());
        if (StringUtils.hasText(properties.getEndpoint())) {
            builder.endpoint(properties.getEndpoint());
        }
        this.client = builder.build();
    }

    /**
     * 上传字节数组到 OSS（用于 MultipartFile 上传）。
     *
     * @param key     对象完整名称（可含目录前缀，如 "dir/photo.jpg"）
     * @param content 文件内容
     * @return PutObjectResult 包含状态码、requestId、eTag 等
     */
    public PutObjectResult uploadFile(String key, byte[] content) {
        return client.putObject(PutObjectRequest.newBuilder()
                .bucket(properties.getBucket())
                .key(key)
                .body(BinaryData.fromBytes(content))
                .build());
    }

    /**
     * 上传本地文件到 OSS。
     *
     * @param key           对象完整名称（可含目录前缀，如 "dir/photo.jpg"）
     * @param localFilePath 本地文件绝对路径
     * @return PutObjectResult 包含状态码、requestId、eTag 等
     */
    public PutObjectResult uploadFile(String key, String localFilePath) throws IOException {
        try (InputStream in = Files.newInputStream(Paths.get(localFilePath))) {
            return client.putObject(PutObjectRequest.newBuilder()
                    .bucket(properties.getBucket())
                    .key(key)
                    .body(BinaryData.fromStream(in))
                    .build());
        }
    }

    @PreDestroy
    public void shutdown() {
        if (client != null) {
            try {
                client.close();
            } catch (Exception ignored) {
            }
        }
    }
}
