package br.alura.ForumHub.application.usecase.topic.validator;

import br.alura.ForumHub.application.exception.InactiveResourceException;
import br.alura.ForumHub.domain.entity.Topic;
import br.alura.ForumHub.domain.entity.User;
import org.springframework.stereotype.Component;

@Component
public class CheckAuthorActivatedStatusValidator implements TopicValidator {
  @Override
  public void validate(Topic topic, User author) {
    if (!author.isActive()) {
      throw new InactiveResourceException(author.getUsername().getValue());
    }

    if (!topic.getIsActive()) {
      throw new InactiveResourceException(topic.getSlug().getValue());
    }
  }
}
