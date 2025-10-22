    package com.example.dictionary.app.mapper;

    import com.example.dictionary.app.dto.response.WordResponse;
    import com.example.dictionary.app.dto.request.WordRequest;
    import com.example.dictionary.app.entity.Word;
    import org.mapstruct.Mapper;


    @Mapper(componentModel = "spring")
    public interface WordMapper {
        Word toWord(WordRequest wordRequest);

        WordResponse toWordResponse(Word word);

    }
