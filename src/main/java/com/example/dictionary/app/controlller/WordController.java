package com.example.dictionary.app.controlller;

import com.example.dictionary.app.dto.request.WordRequest;
import com.example.dictionary.app.dto.response.ApiResponse;
import com.example.dictionary.app.dto.response.WordResponse;
import com.example.dictionary.app.entity.Word;
import com.example.dictionary.app.service.WordService;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/word")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true)
@Slf4j
public class WordController {
    private WordService wordService;

    @PostMapping("/create")
    public ApiResponse<WordResponse> createWord(@RequestBody WordRequest request){
        log.info("Creating new word: {}",request.getEnglish());
        return ApiResponse.<WordResponse>builder()
                .code(1000)
                .result(wordService.createWord(request))
                .build();
    }

    @GetMapping("/all")
    public ApiResponse<List<WordResponse>> getWords(){
        return ApiResponse.<List<WordResponse>>builder()
                .code(1000)
                .result(wordService.getAll())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<WordResponse> getById(@PathVariable("id") Long id){
        return ApiResponse.<WordResponse>builder()
                .code(1000)
                .result(wordService.getById(id))
                .build();
    }

    @GetMapping("/search/{english}")
    public ApiResponse<WordResponse> findByEnglish(@PathVariable("english") String english){
        return ApiResponse.<WordResponse>builder()
                .code(1000)
                .result(wordService.findByEnglish(english))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteById(@PathVariable("id") Long id){
        wordService.delete(id);
        return ApiResponse.<String>builder()
                .code(1000)
                .result("Word has been deleted")
                .build();
    }





}
