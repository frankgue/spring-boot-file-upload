package com.gkfcsolution.springbootfileupload.service.impl;

import com.gkfcsolution.springbootfileupload.AttachmentRepository;
import com.gkfcsolution.springbootfileupload.entity.Attachment;
import com.gkfcsolution.springbootfileupload.service.AttachmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

/**
 * Created on 2025 at 21:53
 * File: AttachmentServiceImpl.java.java
 * Project: spring-boot-file-upload
 *
 * @author Frank GUEKENG
 * @date 09/12/2025
 * @time 21:53
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class AttachmentServiceImpl implements AttachmentService {
    private final AttachmentRepository attachmentRepository;
    @Override
    public Attachment saveAttachment(MultipartFile file) throws Exception {
        String fileName = StringUtils.cleanPath(file.getOriginalFilename());

        try {
            if (fileName.contains("..")){
                log.error("Filemane contains invalid path sequence {}", fileName);
                throw new Exception("Filemane contains invalid path sequence " + fileName);
            }

            Attachment attachment = Attachment.builder()
                    .fileName(fileName)
                    .filetype(file.getContentType())
                    .data(file.getBytes())
                    .build();

            return attachmentRepository.save(attachment);

        } catch (Exception e) {
            log.error("Could not save File. {}", fileName);
            throw new Exception("Could not save File: " + fileName);
        }
    }

    @Override
    public Attachment getAttachment(String fileId) throws Exception {
        Attachment attachment = attachmentRepository.findById(fileId).orElseThrow(() -> new Exception("File not found with Id: " + fileId));
        return attachment;
    }
}
