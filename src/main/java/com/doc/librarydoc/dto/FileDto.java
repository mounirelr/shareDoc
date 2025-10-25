package com.doc.librarydoc.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FileDto {

    private String fileName;
    private String description;
//    private MultipartFile file;
    private Long userId;
}
