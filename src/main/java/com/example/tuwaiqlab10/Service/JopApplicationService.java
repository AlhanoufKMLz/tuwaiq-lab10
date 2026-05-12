package com.example.tuwaiqlab10.Service;

import com.example.tuwaiqlab10.Api.ApiException;
import com.example.tuwaiqlab10.Model.JopApplication;
import com.example.tuwaiqlab10.Model.JopPost;
import com.example.tuwaiqlab10.Model.User;
import com.example.tuwaiqlab10.Repository.JopApplicationRepository;
import com.example.tuwaiqlab10.Repository.JopPostRepository;
import com.example.tuwaiqlab10.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JopApplicationService {

    private final JopApplicationRepository jopApplicationRepository;
    private final UserRepository userRepository;
    private final JopPostRepository jopPostRepository;

    public List<JopApplication> getAllJopApplications(){
        return jopApplicationRepository.findAll();
    }

    public void applyForJop(JopApplication jopApplication){
        User user = userRepository.findUserById(jopApplication.getUserId());
        if(user == null) throw new ApiException("User not found");

        JopPost jopPost = jopPostRepository.findJopPostById(jopApplication.getJopPostId());
        if(jopPost == null) throw new ApiException("Jop Post not found");

        JopApplication jopApplicationFound = jopApplicationRepository.findJopApplication(jopApplication.getUserId(), jopApplication.getJopPostId());
        if(jopApplicationFound != null) throw new ApiException("User already applied to this jop");

        jopApplicationRepository.save(jopApplication);
    }

    public void withdrawJopApplication(Integer id){
        JopApplication jopApplication = jopApplicationRepository.findJopApplicationById(id);
        if(jopApplication == null) throw new ApiException("Jop Application not found");

        jopApplicationRepository.delete(jopApplication);
    }


}
