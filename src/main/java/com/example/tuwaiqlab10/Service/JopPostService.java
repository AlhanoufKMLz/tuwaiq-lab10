package com.example.tuwaiqlab10.Service;

import com.example.tuwaiqlab10.Api.ApiException;
import com.example.tuwaiqlab10.Model.JopPost;
import com.example.tuwaiqlab10.Repository.JopPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JopPostService {

    private final JopPostRepository jopPostRepository;


    //BASIC CRUD
    public List<JopPost> getAllJopPosts(){
        return jopPostRepository.findAll();
    }

    public void addJopPost(JopPost jopPost){
        jopPostRepository.save(jopPost);
    }

    public void updateJopPost(Integer id, JopPost jopPost){
        JopPost oldJopPost = jopPostRepository.findJopPostById(id);
        if(oldJopPost == null)
            throw new ApiException("Jop Post not found");

        oldJopPost.setTitle(jopPost.getTitle());
        oldJopPost.setDescription(jopPost.getTitle());
        oldJopPost.setLocation(jopPost.getLocation());
        oldJopPost.setSalary(jopPost.getSalary());
        oldJopPost.setPostingDate(jopPost.getPostingDate());

        jopPostRepository.save(oldJopPost);
    }

    public void deleteJopPost(Integer id){
        JopPost jopPost = jopPostRepository.findJopPostById(id);
        if(jopPost == null) throw new ApiException("Jop Post not found");

        jopPostRepository.delete(jopPost);
    }
}
