package br.alura.ForumHub.bdd.steps;

import java.util.ArrayList;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;

import br.alura.ForumHub.application.usecase.answer.CreateAnswerUseCase;
import br.alura.ForumHub.application.usecase.answer.CreateAnswerUseCase.CreateAnswerRequest;
import br.alura.ForumHub.bdd.TestContext;
import br.alura.ForumHub.factory.AnswerFactory;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;

public class AnswerSteps {

  @Autowired
  private AnswerFactory answerFactory;

  @Autowired
  private CreateAnswerUseCase createAnswerUseCase;

  @Autowired
  private TestContext context;

  @Dado("que o tópico possui {int} respostas cadastradas")
  public void possuiRespostasCadastradas(int count) {
    context.answers = new ArrayList<>();

    for (int i = 0; i < count; i++) {
      var answer = answerFactory.persisteAnswer(context.author.getId(), context.topic.getId());
      context.answers.add(answer);
    }
  }

  @Quando("eu criar uma resposta com conteúdo {string} para o tópico do usuário cadastrado")
  public void criarResposta(String content) {
    runCreate(content, context.topic.getId().toString(), context.author.getId().toString());
  }

  @Quando("eu criar uma resposta com conteúdo {string} para o tópico do usuário como um autor inexistente")
  public void criarRespostaAutorInexistente(String content) {
    runCreate(content, context.topic.getId().toString(), UUID.randomUUID().toString());
  }

  @Quando("eu criar uma resposta com conteúdo {string} para um tópico inexistente")
  public void criarRespostaTopicInexistente(String content) {
    runCreate(content, UUID.randomUUID().toString(), context.author.getId().toString());
  }

  private void runCreate(String content, String topicId, String authorId) {
    try {
      context.createdAnswer = createAnswerUseCase.execute(new CreateAnswerRequest(content, topicId, authorId));
      context.exception = null;
    } catch (RuntimeException e) {
      context.createdAnswer = null;
      context.exception = e;
    }
  }
}
