package com.gkfcsolution.springbootfileupload;

import com.gkfcsolution.springbootfileupload.entity.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Created on 2025 at 21:51
 * File: null.java
 * Project: spring-boot-file-upload
 *
 * @author Frank GUEKENG
 * @date 09/12/2025
 * @time 21:51
 */
public interface AttachmentRepository extends JpaRepository<Attachment, String> {
}
