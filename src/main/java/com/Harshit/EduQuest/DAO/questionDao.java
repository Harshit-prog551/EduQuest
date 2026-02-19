package com.Harshit.EduQuest.DAO;
import com.Harshit.EduQuest.model.question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface questionDao extends JpaRepository<question,Integer> {

    List<question> findByCategory(String category);


    @Query(value = "select * from question q where q.category = :category order by rand() limit :numQ",
            nativeQuery = true
    )
    List<question> findRandomQuestionByCategory(String category, int numQ);

}
