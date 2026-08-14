# language: pt
Funcionalidade: Atualização de tópicos

  Cenário: atualizar o título e o conteúdo com sucesso
    Dado que existe um usuário ativo cadastrado
    E que esse usuário possui um tópico ativo cadastrado
    Quando eu atualizar o tópico cadastrado com título "Título atualizado" e conteúdo "Conteúdo atualizado"
    Então o tópico deve estar atualizado com título "Título atualizado" e conteúdo "Conteúdo atualizado"

  Cenário: atualizar apenas o título
    Dado que existe um usuário ativo cadastrado
    E que esse usuário possui um tópico ativo cadastrado
    Quando eu atualizar o tópico cadastrado apenas com o título "Novo título"
    Então o tópico deve estar atualizado com o título "Novo título"
    E o conteúdo do tópico deve permanecer o mesmo

  Cenário: rejeitar a atualização quando o tópico não existe
    Dado que existe um usuário ativo cadastrado
    Quando eu atualizar um tópico inexistente com título "Título" e conteúdo "Conteúdo"
    Então a operação deve falhar com a exceção "ResourceNotFoundException"

  Cenário: rejeitar a atualização quando o usuário não é o autor
    Dado que existe um usuário ativo cadastrado
    E que esse usuário possui um tópico ativo cadastrado
    E que existe outro usuário ativo cadastrado
    Quando eu tentar atualizar o tópico cadastrado como outro usuário com título "Título hackeado" e conteúdo "Conteúdo hackeado"
    Então a operação deve falhar com a exceção "NotAllowedResourceException"

  Cenário: rejeitar a atualização quando o autor está inativo
    Dado que existe um usuário inativo cadastrado
    E que esse usuário possui um tópico ativo cadastrado
    Quando eu atualizar o tópico cadastrado com título "Título" e conteúdo "Conteúdo"
    Então a operação deve falhar com a exceção "InactiveResourceException"

  Cenário: rejeitar a atualização quando o tópico está inativo
    Dado que existe um usuário ativo cadastrado
    E que existe um tópico inativo cadastrado
    Quando eu atualizar o tópico cadastrado com título "Título" e conteúdo "Conteúdo"
    Então a operação deve falhar com a exceção "InactiveResourceException"
