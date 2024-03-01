package coms309.TriviaBum.Questions;

import org.springframework.data.jpa.repository.JpaRepository;

/*
for now using this repository with only multiplechoice questions
in the process of figuring out how to use it with the generic (but abstract) questions
 */

public interface MultipleChoiceQuestionRepository extends JpaRepository<MultipleChoice, Long> {

//    MultipleChoice findById(int id);
//
//
//    void deleteById(int id);

}
