Feature: Buscar um pedido inexistente

  Scenario: Buscar um pedido inexistente
    Given a API está disponível
    When eu faço uma requisição GET para "/store/order/99999"
    Then a resposta deve ter status 404