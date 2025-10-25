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
import com.doc.librarydoc.service.IUserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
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
    private IUserService userService;



    public fileService(fileRepository fileRepository, userRepository userRepository,FileMapper fileMapper,IUserService userService) {
        this.fileRepository = fileRepository;
        this.userRepository = userRepository;
        this.fileMapper = fileMapper;
        this.userService = userService;


    }
    @Override
    public File addFIle(FileDto newFile,MultipartFile uploadFile) {
        try {
            Path uploadPath = Paths.get(uploadDirectory).toAbsolutePath().normalize();
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            if ( uploadFile == null || uploadFile.isEmpty()) {
                throw new IOException("File is empty or null");
            }


            String originalFilename = uploadFile.getOriginalFilename();
            if (originalFilename == null || originalFilename.isEmpty()) {
                throw new IllegalArgumentException("File name is empty");
            }

            String fileExtension = StringUtils.getFilenameExtension(originalFilename);
            System.out.println("File extension: " + fileExtension);


            if (fileExtension == null || fileExtension.isEmpty()) {
                throw new IllegalArgumentException("File has no extension");
            }


            fileExtension = fileExtension.toLowerCase();


            try {
                FileType fileType = FileType.valueOf(fileExtension);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("File extension '" + fileExtension + "' is not allowed. Allowed extensions: " +
                        Arrays.toString(FileType.values()));
            }

            File saveFile = new File();
            saveFile.setFileType(FileType.valueOf(fileExtension));

            String newFileName = UUID.randomUUID().toString() + "." + fileExtension;
            Path filePath = uploadPath.resolve(newFileName);
             uploadFile.transferTo(filePath);
            saveFile.setFileName(newFile.getFileName());
            saveFile.setFileSaveName(newFileName);
            saveFile.setFilePath(filePath.toString());
            saveFile.setDescription(newFile.getDescription());

           User user = userService.getConnectedUser();
            
            saveFile.setUser(user);
            return fileRepository.save(saveFile);

        } catch (IllegalArgumentException e) {

            throw new IllegalArgumentException(e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("File upload failed: " + e.getMessage(), e);
        }
    }


    public List<FileResponseDto> getAllFiles(){
       return fileMapper.toListFileResponseDto(fileRepository.findAll());
    }

    public File getPathFile(String fileName){
        File f =  fileRepository.findByFileSaveName(fileName);
        if(f != null)
            return f;
        return null;
    }

}
