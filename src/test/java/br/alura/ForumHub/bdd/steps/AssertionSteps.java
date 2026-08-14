package br.alura.ForumHub.bdd.steps;

import static org.assertj.core.api.Assertions.assertThat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import br.alura.ForumHub.application.exception.InactiveResourceException;
import br.alura.ForumHub.application.exception.NotAllowedResourceException;
import br.alura.ForumHub.application.exception.ResourceNotFoundException;
import br.alura.ForumHub.application.exception.UserAlreadyExistsException;
import br.alura.ForumHub.application.exception.UserNotFoundException;
import br.alura.ForumHub.bdd.TestContext;
import br.alura.ForumHub.infra.persistence.repository.AnswerRepositoryImpl;
import br.alura.ForumHub.infra.persistence.repository.TopicRepositoryImpl;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Então;

public class AssertionSteps {

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Autowired
  private TopicRepositoryImpl topicRepository;

  @Autowired
  private AnswerRepositoryImpl answerRepository;

  @Autowired
  private TestContext context;

  @Então("o usuário {string} deve ser criado com sucesso")
  public void usuarioCriadoComSucesso(String name) {
    assertThat(context.createdUser).isNotNull();
    assertThat(context.createdUser.getId()).isNotNull();
    assertThat(context.createdUser.getName()).isEqualTo(name);
  }

  @Então("a senha do usuário deve ser armazenada de forma hasheada")
  public void senhaArmazenadaDeFormaHasheada() {
    assertThat(context.createdUser.getPassword()).isNotEqualTo(context.plainPassword);
    assertThat(passwordEncoder.matches(context.plainPassword, context.createdUser.getPassword())).isTrue();
  }

  @Então("um tópico com o título {string} e conteúdo {string} deve ser criado")
  public void topicCriadoComSucesso(String title, String content) {
    assertThat(context.createdTopic).isNotNull();
    assertThat(context.createdTopic.getId()).isNotNull();
    assertThat(context.createdTopic.getTitle()).isEqualTo(title);
    assertThat(context.createdTopic.getContent()).isEqualTo(content);
  }

  @Então("um segundo tópico deve ser criado com um slug diferente")
  public void segundoTopicComSlugDiferente() {
    assertThat(context.createdTopic).isNotNull();
    assertThat(context.createdTopic.getSlug().getValue()).isNotEqualTo(context.previousTopicSlug);
  }

  @Então("uma resposta com o conteúdo {string} deve ser criada para o tópico")
  public void respostaCriadaComSucesso(String content) {
    assertThat(context.createdAnswer).isNotNull();
    assertThat(context.createdAnswer.getId()).isNotNull();
    assertThat(context.createdAnswer.getContent()).isEqualTo(content);
    assertThat(context.createdAnswer.getTopicId()).isEqualTo(context.topic.getId());
    assertThat(context.createdAnswer.getAuthorId()).isEqualTo(context.author.getId());
  }

  @Então("o tópico deve estar atualizado com título {string} e conteúdo {string}")
  public void topicAtualizadoCompleto(String title, String content) {
    assertThat(context.topic.getTitle()).isEqualTo(title);
    assertThat(context.topic.getContent()).isEqualTo(content);
  }

  @Então("o tópico deve estar atualizado com o título {string}")
  public void topicAtualizadoSomenteTitulo(String title) {
    assertThat(context.topic.getTitle()).isEqualTo(title);
  }

  @Então("deve retornar o tópico com suas {int} respostas")
  public void retornaTopicComRespostas(int count) {
    assertThat(context.topicWithAnswers).isNotNull();
    assertThat(context.topicWithAnswers.getTopic().getId()).isEqualTo(context.topic.getId());
    assertThat(context.topicWithAnswers.getAnswers()).hasSize(count);
  }

  @E("o conteúdo do tópico deve permanecer o mesmo")
  public void conteudoDoTopicPermanecente() {
    assertThat(context.topic.getContent()).isEqualTo(context.originalTopicContent);
  }

  @Então("o tópico deve ser excluído")
  public void topicExcluido() {
    assertThat(topicRepository.findById(context.topic.getId())).isEmpty();
  }

  @Então("a operação deve falhar com a exceção {string}")
  public void operacaoFalhaComExcecao(String exceptionName) {
    assertThat(context.exception).isNotNull();
    assertThat(context.exception).isInstanceOf(exceptionClass(exceptionName));
  }

  @E("a mensagem da exceção deve conter {string}")
  public void mensagemDaExcecaoContem(String text) {
    assertThat(context.exception.getMessage()).contains(text);
  }

  @E("nenhuma resposta deve ser criada")
  public void nenhumaRespostaCriada() {
    assertThat(answerRepository.findManyByTopicId(context.topic.getId(), 0, 10)).isEmpty();
  }

  @Então("o contador de visualizações do tópico deve ser {int}")
  public void incrementaContadorDeVisualizacoes(int count) {
    assertThat(context.topicWithAnswers.getTopic().getViewCount()).isEqualTo(count);
  }

  private Class<? extends RuntimeException> exceptionClass(String name) {
    return switch (name) {
      case "UserNotFoundException" -> UserNotFoundException.class;
      case "ResourceNotFoundException" -> ResourceNotFoundException.class;
      case "InactiveResourceException" -> InactiveResourceException.class;
      case "NotAllowedResourceException" -> NotAllowedResourceException.class;
      case "UserAlreadyExistsException" -> UserAlreadyExistsException.class;
      default -> throw new IllegalArgumentException("Exceção desconhecida: " + name);
    };
  }
}
