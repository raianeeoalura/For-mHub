# language: pt
Funcionalidade: Exclusão de tópicos

  Cenário: excluir tópico com sucesso
    Dado que existe um usuário ativo cadastrado
    E que esse usuário possui um tópico ativo cadastrado
    Quando eu excluir o tópico cadastrado
    Então o tópico deve ser excluído

  Cenário: rejeitar a exclusão quando o tópico não existe
    Dado que existe um usuário ativo cadastrado
    Quando eu excluir um tópico inexistente
    Então a operação deve falhar com a exceção "ResourceNotFoundException"

  Cenário: rejeitar a exclusão quando o usuário não é o autor
    Dado que existe um usuário ativo cadastrado
    E que esse usuário possui um tópico ativo cadastrado
    E que existe outro usuário ativo cadastrado
    Quando eu tentar excluir o tópico cadastrado como outro usuário
    Então a operação deve falhar com a exceção "NotAllowedResourceException"

  Cenário: rejeitar a exclusão quando o autor está inativo
    Dado que existe um usuário inativo cadastrado
    E que esse usuário possui um tópico ativo cadastrado
    Quando eu excluir o tópico cadastrado
    Então a operação deve falhar com a exceção "InactiveResourceException"

  Cenário: rejeitar a exclusão quando o tópico está inativo
    Dado que existe um usuário ativo cadastrado
    E que existe um tópico inativo cadastrado
    Quando eu excluir o tópico cadastrado
    Então a operação deve falhar com a exceção "InactiveResourceException"
