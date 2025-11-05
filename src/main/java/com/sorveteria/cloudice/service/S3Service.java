package com.sorveteria.cloudice.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.UUID;

@Service
public class S3Service {

    private final S3Client s3Client;
    
    @Value("${aws.s3.bucket.imagens}")
    private String bucketName;

    public S3Service() {
        this.s3Client = S3Client.builder()
                .region(Region.US_EAST_2)
                .credentialsProvider(DefaultCredentialsProvider.create())
                .build();
    }

    public String uploadImagem(MultipartFile file) throws IOException {
        // Gerar nome único para o arquivo
        String fileName = UUID.randomUUID().toString() + "-" + file.getOriginalFilename();
        
        // Fazer upload para S3
        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(bucketName)
                .key("sorvetes/" + fileName)
                .contentType(file.getContentType())
                .build();

        s3Client.putObject(putObjectRequest, 
            RequestBody.fromInputStream(file.getInputStream(), file.getSize()));

        // Retornar URL pública da imagem
        return String.format("https://%s.s3.%s.amazonaws.com/sorvetes/%s", 
            bucketName, "us-east-2", fileName);
    }

    public void deletarImagem(String imagemUrl) {
        // Extrair o nome do arquivo da URL
        String fileName = imagemUrl.substring(imagemUrl.lastIndexOf("/") + 1);
        
        // Deletar do S3
        s3Client.deleteObject(builder -> builder
            .bucket(bucketName)
            .key("sorvetes/" + fileName)
        );
    }
}
