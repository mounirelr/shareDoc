package com.doc.librarydoc.mapper;

import com.doc.librarydoc.dto.FileResponseDto;
import com.doc.librarydoc.entities.File;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FileMapper {

    @Mapping(source = "user.id", target = "userId")
    FileResponseDto toFileResponseDto(File file);

    List<FileResponseDto> toListFileResponseDto(List<File> files);
}
