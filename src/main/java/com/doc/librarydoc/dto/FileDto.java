package com.doc.librarydoc.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileDto {

    private String fileName;
    private String description;
//    private MultipartFile file;
    private Long userId;
}
