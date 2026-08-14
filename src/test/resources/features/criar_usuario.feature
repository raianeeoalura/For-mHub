# language: pt
Funcionalidade: Cadastro de usuário

  Cenário: cadastrar usuário com sucesso
    Quando eu cadastrar o usuário "João da Silva" com username "joaodasilva", email "joao@test.com" e senha "123456"
    Então o usuário "João da Silva" deve ser criado com sucesso
    E a senha do usuário deve ser armazenada de forma hasheada

  Cenário: rejeitar o cadastro quando o email já existe
    Quando eu cadastrar o usuário "João da Silva" com username "joaodasilva", email "joao@test.com" e senha "123456"
    E eu cadastrar o usuário "Maria Souza" com username "mariasouza", email "joao@test.com" e senha "654321"
    Então a operação deve falhar com a exceção "UserAlreadyExistsException"
    E a mensagem da exceção deve conter "joao@test.com"

  Cenário: rejeitar o cadastro quando o username já existe
    Quando eu cadastrar o usuário "João da Silva" com username "joaodasilva", email "joao@test.com" e senha "123456"
    E eu cadastrar o usuário "Maria Souza" com username "joaodasilva", email "maria@test.com" e senha "654321"
    Então a operação deve falhar com a exceção "UserAlreadyExistsException"
    E a mensagem da exceção deve conter "joaodasilva"
