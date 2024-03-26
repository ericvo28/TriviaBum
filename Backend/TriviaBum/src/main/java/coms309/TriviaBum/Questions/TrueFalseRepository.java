package coms309.TriviaBum.Questions;

import org.springframework.data.jpa.repository.JpaRepository;
public interface TrueFalseRepository extends JpaRepository<TrueFalse, Long>{

    TrueFalse findById(int id);

    void deleteById(int id);

}
