package br.alura.ForumHub.application.usecase.topic.validator;

import br.alura.ForumHub.domain.entity.Topic;
import br.alura.ForumHub.domain.entity.User;

public interface TopicValidator {
    void validate(Topic topic, User author);
}
