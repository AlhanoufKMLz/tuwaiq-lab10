package com.example.tuwaiqlab10.Repository;

import com.example.tuwaiqlab10.Model.JopApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface JopApplicationRepository extends JpaRepository<JopApplication, Integer> {

    JopApplication findJopApplicationById(Integer id);

    @Query("SELECT j FROM JopApplication j WHERE j.userId = ?1 AND j.jopPostId = ?2")
    JopApplication findJopApplication(Integer userId, Integer jopPostId);
}
