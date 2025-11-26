Feature: Testar APIs da Petstore

  Scenario: Deletar um pedido inexistente
    Given a API está disponível
    When eu faço uma requisição DELETE para "/store/order/99999"
    Then a resposta deve ter status 404