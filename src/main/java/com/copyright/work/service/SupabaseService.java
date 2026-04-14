package com.copyright.work.service;

import com.copyright.work.config.SupabaseProperties;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Objects;
import java.util.UUID;

@Service
public class SupabaseService {

    private final SupabaseProperties properties;

    public SupabaseService(SupabaseProperties properties) {
        this.properties = properties;
    }


    public String uploadFile(MultipartFile file) throws IOException {
        OkHttpClient client = new OkHttpClient();

        String path = "uploads/" + UUID.randomUUID() + "_" + file.getOriginalFilename();
        RequestBody body = RequestBody.create(file.getBytes(),
                MediaType.parse(Objects.requireNonNull(file.getContentType())));
        Request request = new Request.Builder()
                .url(properties.getUrl() + "/storage/v1/object/" + properties.getBucket() + "/" + path)
                .addHeader("Authorization", "Bearer " + properties.getServiceRoleKey())
                .addHeader("apikey", properties.getApi().getKey())
                .post(body)
                .build();
        Response response = client.newCall(request).execute();
        assert response.body() != null;
        if (response.isSuccessful()) {
            System.out.println("response :Successful() ");
            return properties.getUrl() + "/storage/v1/object/" + properties.getBucket() + "/" + path;
        } else {
            System.out.println("else Upload failed ");
            throw new IOException("Upload failed: " + response.message());
        }
    }
}