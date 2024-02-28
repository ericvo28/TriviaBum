package coms309.TriviaBum;
import coms309.TriviaBum.Questions.*;
import coms309.TriviaBum.Users.*;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TriviaBumApplication {

	public static void main(String[] args) {
		SpringApplication.run(TriviaBumApplication.class, args);
	}

	// Create 3 dummy questions
	/**
	 *
	 * @param MCquestionRepository repository for the Question entity
	 * Creates a commandLine runner to enter dummy data into the database
	 * currently messing around with this
	 */
	@Bean
	CommandLineRunner initQuestion(MultipleChoiceQuestionRepository MCquestionRepository) {
		return args -> {
//			MultipleChoice question1 = new MultipleChoice("2","60","68","I don't know",
//					"What is 1 + 1?");
//			MultipleChoice question2 = new MultipleChoice("4","60","68","I don't know",
//					"What is 2 * 2?");
//			MultipleChoice question3 = new MultipleChoice("19","109","21","I don't know",
//					"What is 9 + 10?");
//			//String correctAnswer, String incorrectAnswer1, String incorrectAnswer2, String incorrectAnswer3, String question
//			MCquestionRepository.save(question1);
//			MCquestionRepository.save(question2);
//			MCquestionRepository.save(question3);


		};
	}

}
