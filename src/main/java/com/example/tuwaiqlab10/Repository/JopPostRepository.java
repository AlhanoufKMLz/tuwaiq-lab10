package com.example.tuwaiqlab10.Repository;

import com.example.tuwaiqlab10.Model.JopPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JopPostRepository extends JpaRepository<JopPost, Integer> {

    JopPost findJopPostById(Integer id);
}
