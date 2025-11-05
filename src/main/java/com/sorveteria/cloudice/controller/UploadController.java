package com.sorveteria.cloudice.controller;

import com.sorveteria.cloudice.service.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/upload")
@CrossOrigin(origins = {"http://localhost:4200", "http://sorveteria-cloudice-frontend.s3-website.us-east-2.amazonaws.com"})
public class UploadController {

    @Autowired
    private S3Service s3Service;

    @PostMapping("/imagem")
    public ResponseEntity<Map<String, String>> uploadImagem(
            @RequestParam("file") MultipartFile file) {
        
        try {
            // Validar arquivo
            if (file.isEmpty()) {
                Map<String, String> error = new HashMap<>();
                error.put("erro", "Arquivo vazio");
                return ResponseEntity.badRequest().body(error);
            }

            // Validar tipo de arquivo
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                Map<String, String> error = new HashMap<>();
                error.put("erro", "Arquivo deve ser uma imagem");
                return ResponseEntity.badRequest().body(error);
            }

            // Fazer upload
            String imageUrl = s3Service.uploadImagem(file);

            // Retornar URL
            Map<String, String> response = new HashMap<>();
            response.put("url", imageUrl);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("erro", "Erro ao fazer upload: " + e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }
}
