Feature: Criar um pedido válido

  Scenario: Criar um pedido válido
    Given a API está disponível
    When eu faço uma requisição POST para "/store/order" com um pedido válido
    Then a resposta deve ter status 200
    And o status do pedido deve ser "placed"