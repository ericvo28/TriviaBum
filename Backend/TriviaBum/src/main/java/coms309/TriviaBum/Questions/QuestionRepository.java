package coms309.TriviaBum.Questions;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface QuestionRepository <T extends Question> extends JpaRepository<T, Long> {
    

}
