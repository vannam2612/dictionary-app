package com.example.dictionary.app.repository;

import com.example.dictionary.app.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WordRepository extends JpaRepository<Word, Long> {

    Word findByEnglish(String english);
}
