package com.lgvt.candidate_service.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.lgvt.candidate_service.dao.ImageDocument;
import com.lgvt.candidate_service.utils.FileUploadUtil;

import jakarta.transaction.Transactional;
import lombok.Data;

@Service
@Data
public class CloudinaryService {
    @Autowired
    private Cloudinary cloudinary;

    @Transactional
    public ImageDocument uploadFile(final MultipartFile file, final String fileName) {
        try {
            final Map uploadResult = cloudinary.uploader().upload(file.getBytes(),
                    Map.of("public_id", "lgvt/candidate/" + fileName));
            final String url = (String) uploadResult.get("url");
            final String publicId = (String) uploadResult.get("public_id");

            return ImageDocument.builder()
                    .imageCloudinaryUrl(url)
                    .imageCloudinaryId(publicId)
                    .build();
        } catch (Exception e) {
            throw new RuntimeException("Failed to upload image");
        }
    }

    @Transactional
    public void deleteFile(String publicId) {
        try {
            // Deleting the image from Cloudinary using the public_id
            Map<String, Object> result = cloudinary.uploader().destroy(publicId, Map.of());
            if ("ok".equals(result.get("result"))) {
                // Successfully deleted
                System.out.println("Image deleted successfully from Cloudinary.");
            } else {
                // Handle failure case
                throw new RuntimeException("Failed to delete image from Cloudinary.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to delete image from Cloudinary", e);
        }
    }
}
