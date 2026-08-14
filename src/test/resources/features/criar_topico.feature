# language: pt
Funcionalidade: Criação de tópicos

  Cenário: criar tópico com sucesso
    Dado que existe um usuário ativo cadastrado
    Quando eu criar um tópico com título "Introdução ao Cucumber" e conteúdo "Como escrever testes BDD" para o usuário cadastrado
    Então um tópico com o título "Introdução ao Cucumber" e conteúdo "Como escrever testes BDD" deve ser criado

  Cenário: rejeitar a criação quando o autor não existe
    Quando eu criar um tópico com título "Meu tópico" e conteúdo "Conteúdo do tópico" para um usuário inexistente
    Então a operação deve falhar com a exceção "UserNotFoundException"

  Cenário: rejeitar a criação quando o autor está inativo
    Dado que existe um usuário inativo cadastrado
    Quando eu criar um tópico com título "Meu tópico" e conteúdo "Conteúdo do tópico" para o usuário cadastrado
    Então a operação deve falhar com a exceção "InactiveResourceException"

  Cenário: permitir tópicos com o mesmo título usando um slug único
    Dado que existe um usuário ativo cadastrado
    Quando eu criar um tópico com título "Tópico duplicado" e conteúdo "Conteúdo do tópico" para o usuário cadastrado
    E eu criar um tópico com título "Tópico duplicado" e conteúdo "Conteúdo do tópico" para o usuário cadastrado
    Então um segundo tópico deve ser criado com um slug diferente
