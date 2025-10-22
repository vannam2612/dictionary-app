package com.example.dictionary.app.service;


import com.example.dictionary.app.dto.response.WordResponse;
import com.example.dictionary.app.dto.request.WordRequest;
import com.example.dictionary.app.entity.Word;
import com.example.dictionary.app.mapper.WordMapper;
import com.example.dictionary.app.repository.WordRepository;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true)
public class WordService {
    private WordRepository wordRepository;
    private WordMapper wordMapper;

    public WordResponse createWord(WordRequest request){
        Word word=wordMapper.toWord(request);
        wordRepository.save(word);

        return wordMapper.toWordResponse(word);
    }

    public List<WordResponse> getAll(){
        List<Word> wordList =wordRepository.findAll();
        List<WordResponse> wordResponseList=new ArrayList<>();
        for(Word word: wordList){
            wordResponseList.add(wordMapper.toWordResponse(word));
        }
        return wordResponseList;
    }

    public WordResponse getById(Long id){
        Word word=wordRepository.findById(id).orElseThrow();
        return wordMapper.toWordResponse(word);
    }

    public WordResponse findByEnglish(String el) throws NullPointerException{
        Word word=wordRepository.findByEnglish(el) ;
        return wordMapper.toWordResponse(word);
    }
    public void delete(Long id){
        wordRepository.deleteById(id);
    }

}
