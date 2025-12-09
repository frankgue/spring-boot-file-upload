package com.gkfcsolution.springbootfileupload.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Created on 2025 at 21:51
 * File: null.java
 * Project: spring-boot-file-upload
 *
 * @author Frank GUEKENG
 * @date 09/12/2025
 * @time 21:51
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseData {
    private String fileName;
    private String downloadURL;
    private String fileType;
    private long fileSize;
}
