package com.doc.librarydoc.service.Impl;

import com.doc.librarydoc.dto.FileDto;
import com.doc.librarydoc.dto.FileResponseDto;
import com.doc.librarydoc.entities.File;
import com.doc.librarydoc.entities.FileType;
import com.doc.librarydoc.entities.User;
import com.doc.librarydoc.mapper.FileMapper;
import com.doc.librarydoc.repository.fileRepository;
import com.doc.librarydoc.repository.userRepository;
import com.doc.librarydoc.service.IUserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("fileService unit tests")

class fileServiceTest {



    @Mock
    private fileRepository fileRepository;
    @Mock
    private userRepository userRepository;
    @Mock
    private FileMapper fileMapper;
    @Mock
    private IUserService userService;

   @InjectMocks
    private fileService fileService; // this is what we want to test


    FileDto fileDtoTest;
    MultipartFile testFile;
    User user;


    @BeforeEach
    void setUp() throws Exception {
        Field field = fileService.class.getDeclaredField("uploadDirectory");
        field.setAccessible(true);
        field.set(fileService, "uploads");

        this.fileDtoTest = FileDto.builder()
                .fileName("testFileName")
                .description("testDescription")
                .userId(0L)
                .build();


        this.testFile = new MockMultipartFile(
                "file",
                "testFileName.pdf",
                "application/pdf",
                "Dummy PDF content".getBytes()
        );

        this.user = User.builder()
                .id(3L)
                .firstName("firstName")
                .lastName("lastName")
                .email("testEmail@gmail.com")

                .build();
    }



    @Nested
    @DisplayName("add file tests")
    class addFileTests {


        @Test
        @DisplayName("should add file successfully when formFile is valid and file is valid and size and extention  of file are valid")
        void shouldAddFileSuccessfully() {
            //Given input


            //When executing logic
            when(userService.getConnectedUser()).thenReturn(user);
            when(fileRepository.save(any(File.class))).thenAnswer(i->i.getArguments()[0]);

            final File result = fileService.addFIle(fileDtoTest,testFile);


            //Then expect result
            assertNotNull(result);
            assertEquals("testFileName", result.getFileName());
            assertEquals("testDescription", result.getDescription());
           assertEquals(user, result.getUser());
           assertEquals(FileType.pdf, result.getFileType());
           assertTrue(result.getFileSaveName().endsWith(".pdf"));

           verify(fileRepository,times(1)).save(any(File.class));
           verify(userService,times(1)).getConnectedUser();


        }



        @Test
        @DisplayName("should throw IllegalArgumentException exception due to invalid file type")
        void shouldThrowIllegalArgumentExceptionWhenInvalidFileType() {
            MultipartFile failedFile = new MockMultipartFile(
                    "file",
                    "testFileName.txt",
                    "txt/plain",
                    "Dummy PDF content".getBytes()
            );

           final  IllegalArgumentException exception= assertThrows(IllegalArgumentException.class, () -> fileService.addFIle(fileDtoTest,failedFile));

           assertEquals(exception.getMessage(), "File extension '" + "txt" + "' is not allowed. Allowed extensions: " +
                   Arrays.toString(FileType.values()));

            verifyNoInteractions(fileRepository);
            verifyNoInteractions(userService);
        }



        @Test
        @DisplayName("should throw IllegalArgumentException execption when file is null")
        void shouldThrowIllegalArgumentExceptionWhenFileIsNull() {
            MultipartFile failedFile = null;

            final RuntimeException exception= assertThrows(RuntimeException.class, () -> fileService.addFIle(fileDtoTest,failedFile));
            assertEquals(exception.getMessage(), "File upload failed: File is empty or null");
            verifyNoInteractions(fileRepository);
            verifyNoInteractions(userService);
        }

    }


    @Nested
    @DisplayName("get file tests")
    class getFileTests {

        @Test
        @DisplayName("should return the file")
        void shouldReturnTheFile() {

            String testFileName = "testFileName.pdf";
            File mockFile = new File();
            mockFile.setFileName(testFileName);
            mockFile.setDescription("testDescription");

            when(fileRepository.findByFileSaveName(testFileName)).thenReturn(mockFile);

            final File result = fileService.getPathFile(testFileName);

            assertNotNull(result);
            assertEquals("testFileName.pdf", result.getFileName());
            assertEquals("testDescription", result.getDescription());
            verify(fileRepository,times(1)).findByFileSaveName(testFileName);


        }


        @Test
        @DisplayName("should return null when file does not exists")
        void shouldReturnNullWhenFileDoesNotExists() {
            String testFileName = "testFileName.pdf";
            when(fileRepository.findByFileSaveName(testFileName)).thenReturn(null);

            final File result = fileService.getPathFile(testFileName);

            assertNull(result);
            verify(fileRepository,times(1)).findByFileSaveName(testFileName);

        }
    }


    @Nested
    @DisplayName("getFile list tests")
    class getFileListTests {

        @Test
        @DisplayName("should return all files")
        void shouldReturnAllFiles() {
        File mockFile1 = new File();
        mockFile1.setFileName("testFileName1.pdf");
        File mockFile2 = new File();
        mockFile2.setFileName("testFileName2.docx");
        File mockFile3 = new File();
        mockFile2.setFileName("testFileName3.pdf");

        List<File> mockFiles = Arrays.asList(mockFile1, mockFile2, mockFile3);


            FileResponseDto fileResponseDto1 = new FileResponseDto();
            fileResponseDto1.setFileName("testFileName1.pdf");
            FileResponseDto fileResponseDto2 = new FileResponseDto();
            fileResponseDto2.setFileName("testFileName2.docx");
            FileResponseDto fileResponseDto3 = new FileResponseDto();
            fileResponseDto3.setFileName("testFileName3.pdf");
            List<FileResponseDto> fileResponseDtos = Arrays.asList(fileResponseDto1, fileResponseDto2, fileResponseDto3);
            when(fileRepository.findAll()).thenReturn(mockFiles);
            when(fileMapper.toListFileResponseDto(mockFiles)).thenReturn(fileResponseDtos);

            List<FileResponseDto> result = fileService.getAllFiles();

            assertNotNull(result);
            assertEquals(3,result.size());
            assertEquals("testFileName1.pdf",result.get(0).getFileName());
            assertEquals("testFileName2.docx",result.get(1).getFileName());
            assertEquals("testFileName3.pdf",result.get(2).getFileName());

            verify(fileRepository,times(1)).findAll();
            verify(fileMapper,times(1)).toListFileResponseDto(mockFiles);


        }
    }



}