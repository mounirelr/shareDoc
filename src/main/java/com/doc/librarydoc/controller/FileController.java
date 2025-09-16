package com.doc.librarydoc.controller;

import com.doc.librarydoc.dto.FileDto;

import com.doc.librarydoc.dto.FileResponseDto;
import com.doc.librarydoc.service.IFilesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/file")
public class FileController {

    private final IFilesService fileService;

    public FileController(IFilesService fileService) {
        this.fileService = fileService;
    }
@PostMapping(value = "/addFile" ,consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> addFile(@ModelAttribute FileDto newFIle)  throws Exception {
        try{
     return new ResponseEntity<>(fileService.addFIle(newFIle), HttpStatus.OK);
    }
        catch(Exception e){

        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
}


@GetMapping
    public ResponseEntity<List<FileResponseDto>> getAllFiles() {
        return new ResponseEntity<>(fileService.getAllFiles(), HttpStatus.OK);
}

}
