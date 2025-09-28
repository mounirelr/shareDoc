package com.doc.librarydoc.controller;

import com.doc.librarydoc.dto.FileDto;

import com.doc.librarydoc.dto.FileResponseDto;
import com.doc.librarydoc.entities.File;
import com.doc.librarydoc.service.IFilesService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;


@RestController
@RequestMapping("/file")
public class FileController {

    private final IFilesService fileService;

    public FileController(IFilesService fileService) {
        this.fileService = fileService;
    }
@PostMapping(value = "/addFile" ,consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<File> addFile(@RequestPart("newFile") FileDto newFile,
                                        @RequestPart("file") MultipartFile file)  throws Exception {
        try{
     return new ResponseEntity<>(fileService.addFIle(newFile ,file), HttpStatus.OK);
    }
        catch(Exception e){

       throw new Exception(e.getMessage());
        }
}


@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<FileResponseDto>> getAllFiles() {
        return new ResponseEntity<>(fileService.getAllFiles(), HttpStatus.OK);
}


@GetMapping(value = "/{fileName}")
    public ResponseEntity<Resource> getFile(@PathVariable String fileName) throws IOException {
        File file = fileService.getPathFile(fileName);
        if(file != null){
            Resource fileResource = new FileSystemResource(file.getFilePath());

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + file.getFileName());
            return ResponseEntity.ok().headers(headers).contentLength(fileResource.contentLength()).contentType(MediaType.parseMediaType("application/octect-stream")).body(fileResource);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}

}
