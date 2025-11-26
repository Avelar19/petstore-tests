Feature: Obter inventário de pets

  Scenario: Obter inventário de pets
    Given a API está disponível
    When eu faço uma requisição GET para "/store/inventory"
    Then a resposta deve ter status 200
    And o corpo da resposta não deve estar vazio