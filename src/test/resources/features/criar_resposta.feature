# language: pt
Funcionalidade: Criação de respostas

  Cenário: criar resposta com sucesso
    Dado que existe um usuário ativo cadastrado
    E que esse usuário possui um tópico ativo cadastrado
    Quando eu criar uma resposta com conteúdo "Minha resposta para o tópico" para o tópico do usuário cadastrado
    Então uma resposta com o conteúdo "Minha resposta para o tópico" deve ser criada para o tópico

  Cenário: rejeitar a criação quando o autor não existe
    Dado que existe um usuário ativo cadastrado
    E que esse usuário possui um tópico ativo cadastrado
    Quando eu criar uma resposta com conteúdo "Minha resposta" para o tópico do usuário como um autor inexistente
    Então a operação deve falhar com a exceção "UserNotFoundException"
    E nenhuma resposta deve ser criada

  Cenário: rejeitar a criação quando o tópico não existe
    Dado que existe um usuário ativo cadastrado
    Quando eu criar uma resposta com conteúdo "Minha resposta" para um tópico inexistente
    Então a operação deve falhar com a exceção "ResourceNotFoundException"

  Cenário: rejeitar a criação quando o autor está inativo
    Dado que existe um usuário inativo cadastrado
    E que esse usuário possui um tópico ativo cadastrado
    Quando eu criar uma resposta com conteúdo "Minha resposta" para o tópico do usuário cadastrado
    Então a operação deve falhar com a exceção "InactiveResourceException"
    E nenhuma resposta deve ser criada

  Cenário: rejeitar a criação quando o tópico está inativo
    Dado que existe um usuário ativo cadastrado
    E que existe um tópico inativo cadastrado
    Quando eu criar uma resposta com conteúdo "Minha resposta" para o tópico do usuário cadastrado
    Então a operação deve falhar com a exceção "InactiveResourceException"
    E nenhuma resposta deve ser criada
