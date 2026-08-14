package br.alura.ForumHub.bdd;

import java.util.List;

import org.springframework.stereotype.Component;

import br.alura.ForumHub.domain.entity.Answer;
import br.alura.ForumHub.domain.entity.Topic;
import br.alura.ForumHub.domain.entity.User;
import br.alura.ForumHub.domain.valueobject.TopicWithAnswers;
import io.cucumber.spring.ScenarioScope;

@Component
@ScenarioScope
public class TestContext {

  public User author;
  public User otherUser;
  public Topic topic;
  public String originalTopicContent;
  public String previousTopicSlug;
  public String plainPassword;
  public User createdUser;
  public Topic createdTopic;
  public Answer createdAnswer;
  public RuntimeException exception;
  public List<Answer> answers;
  public TopicWithAnswers topicWithAnswers;

  public void reset() {
    author = null;
    otherUser = null;
    topic = null;
    originalTopicContent = null;
    previousTopicSlug = null;
    plainPassword = null;
    createdUser = null;
    createdTopic = null;
    createdAnswer = null;
    exception = null;
  }
}
