package com.doc.librarydoc.dto;

import com.doc.librarydoc.entities.FileType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileResponseDto {
    private String fileName;
    private String description;
    private FileType fileType;
    private String filePath;
    private Long userId;
}
