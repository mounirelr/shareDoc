package com.doc.librarydoc.repository;

import com.doc.librarydoc.entities.File;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface fileRepository  extends JpaRepository<File, Long> {
    File findByFileSaveName(String fileSaveName);
}
