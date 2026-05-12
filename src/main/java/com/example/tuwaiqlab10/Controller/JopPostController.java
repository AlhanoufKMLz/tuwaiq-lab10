package com.example.tuwaiqlab10.Controller;

import com.example.tuwaiqlab10.Api.ApiResponse;
import com.example.tuwaiqlab10.Model.JopPost;
import com.example.tuwaiqlab10.Service.JopPostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/jop-post")
@RequiredArgsConstructor
public class JopPostController {

    private final JopPostService jopPostService;


    //BASIC CRUD ENDPOINTS
    @GetMapping("/get")
    public ResponseEntity<?> getAllJopPosts(){
        return ResponseEntity.status(200).body(jopPostService.getAllJopPosts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addJopPost(@RequestBody @Valid JopPost jopPost, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));

        jopPostService.addJopPost(jopPost);
        return ResponseEntity.status(200).body(new ApiResponse("Jop Post added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateJopPost(@PathVariable Integer id, @RequestBody @Valid JopPost jopPost, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));

        jopPostService.updateJopPost(id, jopPost);
        return ResponseEntity.status(200).body(new ApiResponse("Jop Post updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteJopPost(@PathVariable Integer id){
        jopPostService.deleteJopPost(id);
        return ResponseEntity.status(200).body(new ApiResponse("Jop Post deleted successfully"));
    }
}
