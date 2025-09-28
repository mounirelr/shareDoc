package com.doc.librarydoc.mapper;

import com.doc.librarydoc.dto.FileResponseDto;
import com.doc.librarydoc.entities.File;
import com.doc.librarydoc.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FileMapper {

    @Mapping(source = "user", target = "fullName")
    FileResponseDto toFileResponseDto(File file);

    List<FileResponseDto> toListFileResponseDto(List<File> files);

    default String mapUserToFullName(User user) {
        if (user == null) return null;
        return user.getFirstName() + " " + user.getLastName();
    }
}
