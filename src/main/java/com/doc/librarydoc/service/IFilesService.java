package com.doc.librarydoc.service;

import com.doc.librarydoc.dto.FileDto;
import com.doc.librarydoc.dto.FileResponseDto;
import com.doc.librarydoc.entities.File;

import java.util.List;


public interface IFilesService {

    public File addFIle(FileDto newFIle);

    public List<FileResponseDto> getAllFiles();
}
