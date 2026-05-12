package com.example.tuwaiqlab10.Controller;

import com.example.tuwaiqlab10.Api.ApiResponse;
import com.example.tuwaiqlab10.Model.JopApplication;
import com.example.tuwaiqlab10.Service.JopApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/jop-application")
@RequiredArgsConstructor
public class JopApplicationController {

    private final JopApplicationService jopApplicationService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllJopApplications(){
        return ResponseEntity.status(200).body(jopApplicationService.getAllJopApplications());
    }

    @PostMapping("/apply")
    public ResponseEntity<?> applyForJop(@RequestBody @Valid JopApplication jopApplication, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));

        jopApplicationService.applyForJop(jopApplication);
        return ResponseEntity.status(200).body(new ApiResponse("Jop applied successfully"));
    }

    @DeleteMapping("/withdraw/{id}")
    public ResponseEntity<?> withdrawJopApplication(@PathVariable Integer id){
        jopApplicationService.withdrawJopApplication(id);
        return ResponseEntity.status(200).body(new ApiResponse("Jop withdrawn successfully"));
    }
}
