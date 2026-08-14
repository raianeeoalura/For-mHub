package br.alura.ForumHub.bdd;

import org.springframework.beans.factory.annotation.Autowired;

import br.alura.ForumHub.infra.persistence.repository.AnswerRepositoryImpl;
import br.alura.ForumHub.infra.persistence.repository.TopicRepositoryImpl;
import br.alura.ForumHub.infra.persistence.repository.UserRepositoryImpl;
import io.cucumber.java.Before;

public class Hooks {

  @Autowired
  private AnswerRepositoryImpl answerRepository;

  @Autowired
  private TopicRepositoryImpl topicRepository;

  @Autowired
  private UserRepositoryImpl userRepository;

  @Autowired
  private TestContext state;

  @Before
  public void cleanDatabase() {
    answerRepository.deleteAll();
    topicRepository.deleteAll();
    userRepository.deleteAll();
    // state.reset();
  }
}
