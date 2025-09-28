package com.doc.librarydoc.service;

import com.doc.librarydoc.dto.FileDto;
import com.doc.librarydoc.dto.FileResponseDto;
import com.doc.librarydoc.entities.File;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


public interface IFilesService {

    public File addFIle(FileDto newFile, MultipartFile file);

    public List<FileResponseDto> getAllFiles();
    public File getPathFile(String fileName);
}
