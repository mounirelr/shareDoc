package com.doc.librarydoc.repository;

import com.doc.librarydoc.entities.File;
import org.springframework.data.jpa.repository.JpaRepository;

public interface fileRepository  extends JpaRepository<File, Long> {
}
