package com.doc.librarydoc.mapper;

import com.doc.librarydoc.dto.FileResponseDto;
import com.doc.librarydoc.entities.File;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-25T22:15:47+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.2 (Oracle Corporation)"
)
@Component
public class FileMapperImpl implements FileMapper {

    @Override
    public FileResponseDto toFileResponseDto(File file) {
        if ( file == null ) {
            return null;
        }

        FileResponseDto fileResponseDto = new FileResponseDto();

        fileResponseDto.setFullName( mapUserToFullName( file.getUser() ) );
        fileResponseDto.setId( file.getId() );
        fileResponseDto.setFileName( file.getFileName() );
        fileResponseDto.setFileSaveName( file.getFileSaveName() );
        fileResponseDto.setDescription( file.getDescription() );
        fileResponseDto.setFileType( file.getFileType() );
        fileResponseDto.setFilePath( file.getFilePath() );

        return fileResponseDto;
    }

    @Override
    public List<FileResponseDto> toListFileResponseDto(List<File> files) {
        if ( files == null ) {
            return null;
        }

        List<FileResponseDto> list = new ArrayList<FileResponseDto>( files.size() );
        for ( File file : files ) {
            list.add( toFileResponseDto( file ) );
        }

        return list;
    }
}
