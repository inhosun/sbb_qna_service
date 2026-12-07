package com.sbs.exam.sbb;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface RepositoryUtil {

    @Transactional
    @Modifying //생략가능
    @Query(value = "SET FOREIGN_KEY_CHECKS = 0", nativeQuery = true)
    void disalbleForeignKey();

    @Transactional
    @Modifying //생략가능
    @Query(value = "SET FOREIGN_KEY_CHECKS = 1", nativeQuery = true)
    void ensalbleForeignKey();

    default void trucateTable() {
        //disalbleForeignKey();
        truncate();
        //ensalbleForeignKey();
    }

    void truncate();
}
