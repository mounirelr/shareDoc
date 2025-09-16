package com.doc.librarydoc.service.Impl;

import com.doc.librarydoc.dto.FileDto;
import com.doc.librarydoc.dto.FileResponseDto;
import com.doc.librarydoc.entities.File;
import com.doc.librarydoc.entities.FileType;
import com.doc.librarydoc.entities.User;
import com.doc.librarydoc.mapper.FileMapper;
import com.doc.librarydoc.repository.fileRepository;
import com.doc.librarydoc.repository.userRepository;
import com.doc.librarydoc.service.IFilesService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Service
public class fileService implements IFilesService {
    @Value("${uploadDirectory}")
    private String uploadDirectory;

    private fileRepository fileRepository;
    private userRepository userRepository;
    private FileMapper fileMapper;



    public fileService(fileRepository fileRepository, userRepository userRepository,FileMapper fileMapper) {
        this.fileRepository = fileRepository;
        this.userRepository = userRepository;
        this.fileMapper = fileMapper;


    }
    @Override
    public File addFIle(FileDto newFIle) {
    try{
        Path uploadPath = Paths.get(uploadDirectory).toAbsolutePath().normalize();
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        MultipartFile file = newFIle.getFile();
        if (file.isEmpty() || file==null) {
            throw new IOException("File is empty or null");
        }
        String fileExtention = StringUtils.getFilenameExtension(file.getOriginalFilename());
        File saveFile = new File();
        saveFile.setFileType(FileType.valueOf(fileExtention));
        String newFileName = UUID.randomUUID().toString()+"."+fileExtention;
        Path filePath = uploadPath.resolve(newFileName);
        file.transferTo(filePath);


        saveFile.setFileName(newFileName);
        saveFile.setFilePath(filePath.toString());
        saveFile.setDescription(newFIle.getDescription());

        Optional<User> user = userRepository.findById(newFIle.getUserId());
        if(!user.isPresent()) {
            throw new IllegalArgumentException("User not exists");
        }
        saveFile.setUser(user.get());
        return fileRepository.save(saveFile);



    } catch (IllegalArgumentException e){
        throw  new IllegalArgumentException("File extention is not allowed");
    }
    catch (Exception e) {
        throw new RuntimeException(e);
    }

    }


    public List<FileResponseDto> getAllFiles(){
       return fileMapper.toListFileResponseDto(fileRepository.findAll());
    }

}
