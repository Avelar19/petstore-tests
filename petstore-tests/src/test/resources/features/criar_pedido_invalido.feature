Feature: Testar APIs da Petstore

  Scenario: Criar um pedido com dados inválidos
    Given a API está disponível
    When eu faço uma requisição POST para "/store/order" com dados inválidos
    Then a resposta deve ter status 400