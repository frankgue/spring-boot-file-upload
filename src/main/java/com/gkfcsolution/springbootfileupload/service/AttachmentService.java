package com.gkfcsolution.springbootfileupload.service;

import com.gkfcsolution.springbootfileupload.entity.Attachment;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

/**
 * Created on 2025 at 21:53
 * File: null.java
 * Project: spring-boot-file-upload
 *
 * @author Frank GUEKENG
 * @date 09/12/2025
 * @time 21:53
 */
public interface AttachmentService {
    Attachment saveAttachment(MultipartFile file) throws Exception;

    Attachment getAttachment(String fileId) throws Exception;
}
