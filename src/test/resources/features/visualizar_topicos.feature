# language: pt
Funcionalidade: Visualização de Tópicos

  Cenário: visualizar tópicos com suas respostas
    Dado que existe um usuário ativo cadastrado
    E que esse usuário possui um tópico ativo cadastrado
    E que o tópico possui 3 respostas cadastradas
    Quando eu visualizar o tópico cadastrado na página 0 com limite de 10 respostas por página
    Então deve retornar o tópico com suas 3 respostas

  Cenário: incrementar o contador de visualizações ao visualizar o tópico
    Dado que existe um usuário ativo cadastrado
    E que esse usuário possui um tópico ativo cadastrado
    Quando eu visualizar o tópico cadastrado na página 0 com limite de 10 respostas por página
    Então o contador de visualizações do tópico deve ser 1
    Quando eu visualizar o tópico cadastrado na página 0 com limite de 10 respostas por página
    Então o contador de visualizações do tópico deve ser 2

  Cenário: rejeitar a visualização quando o tópico não existe
    Quando eu visualizar um tópico inexistente
    Então a operação deve falhar com a exceção "ResourceNotFoundException"
