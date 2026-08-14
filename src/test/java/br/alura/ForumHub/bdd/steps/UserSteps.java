package br.alura.ForumHub.bdd.steps;

import org.springframework.beans.factory.annotation.Autowired;

import br.alura.ForumHub.application.usecase.user.CreateUserUseCase;
import br.alura.ForumHub.application.usecase.user.CreateUserUseCase.CreateUserRequest;
import br.alura.ForumHub.bdd.TestContext;
import br.alura.ForumHub.factory.UserFactory;
import br.alura.ForumHub.infra.persistence.repository.UserRepositoryImpl;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;

public class UserSteps {

  @Autowired
  private CreateUserUseCase createUserUseCase;

  @Autowired
  private UserRepositoryImpl userRepository;

  @Autowired
  private UserFactory userFactory;

  @Autowired
  private TestContext context;

  @Dado("que existe um usuário ativo cadastrado")
  public void existeUsuarioAtivo() {
    context.author = userFactory.persisteUser();
  }

  @Dado("que existe outro usuário ativo cadastrado")
  public void existeOutroUsuarioAtivo() {
    context.otherUser = userFactory.persisteUser();
  }

  @Dado("que existe um usuário inativo cadastrado")
  public void existeUsuarioInativo() {
    var user = UserFactory.makeUser();
    user.deactivate();
    context.author = userRepository.save(user);
  }

  @Quando("eu cadastrar o usuário {string} com username {string}, email {string} e senha {string}")
  public void cadastrarUsuario(String name, String username, String email, String password) {
    context.plainPassword = password;
    try {
      context.createdUser = createUserUseCase.execute(new CreateUserRequest(name, username, email, password));
      context.exception = null;
    } catch (RuntimeException e) {
      context.createdUser = null;
      context.exception = e;
    }
  }
}
