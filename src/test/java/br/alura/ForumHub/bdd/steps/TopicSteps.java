package br.alura.ForumHub.bdd.steps;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;

import br.alura.ForumHub.application.usecase.topic.CreateTopicUseCase;
import br.alura.ForumHub.application.usecase.topic.CreateTopicUseCase.CreateTopicRequest;
import br.alura.ForumHub.application.usecase.topic.DeleteTopicByIdUseCase;
import br.alura.ForumHub.application.usecase.topic.GetTopicWithAnswersUseCase;
import br.alura.ForumHub.application.usecase.topic.GetTopicWithAnswersUseCase.GetTopicWithAnswersRequest;
import br.alura.ForumHub.application.usecase.topic.DeleteTopicByIdUseCase.DeleteTopicRequest;
import br.alura.ForumHub.application.usecase.topic.UpdateTopicByIdUseCase;
import br.alura.ForumHub.application.usecase.topic.UpdateTopicByIdUseCase.UpdateTopicRequest;
import br.alura.ForumHub.bdd.TestContext;
import br.alura.ForumHub.factory.TopicFactory;
import br.alura.ForumHub.infra.persistence.repository.TopicRepositoryImpl;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;

public class TopicSteps {

  @Autowired
  private CreateTopicUseCase createTopicUseCase;

  @Autowired
  private UpdateTopicByIdUseCase updateTopicUseCase;

  @Autowired
  private DeleteTopicByIdUseCase deleteTopicUseCase;

  @Autowired
  private GetTopicWithAnswersUseCase getTopicWithAnswersUseCase;

  @Autowired
  private TopicFactory topicFactory;

  @Autowired
  private TopicRepositoryImpl topicRepository;

  @Autowired
  private TestContext context;

  @Dado("que esse usuário possui um tópico ativo cadastrado")
  public void usuarioPossuiTopicAtivo() {
    context.topic = topicFactory.persisteTopic(context.author.getId());
    context.originalTopicContent = context.topic.getContent();
  }

  @Dado("que existe um tópico inativo cadastrado")
  public void existeTopicInativo() {
    var topic = topicFactory.persisteTopic(context.author.getId());
    topic.setActive(false);
    context.topic = topicRepository.update(topic);
    context.originalTopicContent = context.topic.getContent();
  }

  @Quando("eu criar um tópico com título {string} e conteúdo {string} para o usuário cadastrado")
  public void criarTopicComUsuario(String title, String content) {
    runCreate(title, content, context.author.getId().toString());
  }

  @Quando("eu criar um tópico com título {string} e conteúdo {string} para um usuário inexistente")
  public void criarTopicUsuarioInexistente(String title, String content) {
    runCreate(title, content, UUID.randomUUID().toString());
  }

  @Quando("eu atualizar o tópico cadastrado com título {string} e conteúdo {string}")
  public void atualizarTopicCompleto(String title, String content) {
    runUpdate(title, content, context.author.getId().toString());
  }

  @Quando("eu atualizar o tópico cadastrado apenas com o título {string}")
  public void atualizarTopicSomenteTitulo(String title) {
    runUpdate(title, null, context.author.getId().toString());
  }

  @Quando("eu atualizar um tópico inexistente com título {string} e conteúdo {string}")
  public void atualizarTopicInexistente(String title, String content) {
    try {
      context.topic = updateTopicUseCase.execute(
          new UpdateTopicRequest(UUID.randomUUID().toString(), context.author.getId().toString(), title, content));
      context.exception = null;
    } catch (RuntimeException e) {
      context.exception = e;
    }
  }

  @Quando("eu tentar atualizar o tópico cadastrado como outro usuário com título {string} e conteúdo {string}")
  public void atualizarTopicOutroUsuario(String title, String content) {
    runUpdate(title, content, context.otherUser.getId().toString());
  }

  @Quando("eu excluir o tópico cadastrado")
  public void excluirTopic() {
    runDelete(context.topic.getId().toString(), context.author.getId().toString());
  }

  @Quando("eu tentar excluir o tópico cadastrado como outro usuário")
  public void excluirTopicOutroUsuario() {
    runDelete(context.topic.getId().toString(), context.otherUser.getId().toString());
  }

  @Quando("eu excluir um tópico inexistente")
  public void excluirTopicInexistente() {
    runDelete(UUID.randomUUID().toString(), context.author.getId().toString());
  }

  @Quando("eu visualizar o tópico cadastrado na página {int} com limite de {int} respostas por página")
  public void visualizarTopicos(int page, int size) {
    try {
      context.topicWithAnswers = getTopicWithAnswersUseCase
          .execute(new GetTopicWithAnswersRequest(context.topic.getId().toString(), page, size));
      context.exception = null;
    } catch (RuntimeException e) {
      context.exception = e;
    }
  }

  @Quando("eu visualizar um tópico inexistente")
  public void visualizarTopicInexistente() {
    try {
      context.topicWithAnswers = getTopicWithAnswersUseCase
          .execute(new GetTopicWithAnswersRequest(UUID.randomUUID().toString(), 0, 10));
      context.exception = null;
    } catch (RuntimeException e) {
      context.exception = e;
    }
  }

  private void runCreate(String title, String content, String authorId) {
    context.previousTopicSlug = context.createdTopic == null ? null : context.createdTopic.getSlug().getValue();
    try {
      context.createdTopic = createTopicUseCase.execute(new CreateTopicRequest(title, content, authorId));
      context.exception = null;
    } catch (RuntimeException e) {
      context.createdTopic = null;
      context.exception = e;
    }
  }

  private void runUpdate(String title, String content, String authorId) {
    try {
      context.topic = updateTopicUseCase.execute(
          new UpdateTopicRequest(context.topic.getId().toString(), authorId, title, content));
      context.exception = null;
    } catch (RuntimeException e) {
      context.exception = e;
    }
  }

  private void runDelete(String topicId, String authorId) {
    try {
      deleteTopicUseCase.execute(new DeleteTopicRequest(topicId, authorId));
      context.exception = null;
    } catch (RuntimeException e) {
      context.exception = e;
    }
  }
}
