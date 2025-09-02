# Desafio Técnico – Analista de QA (Selenium + Java)

Este repositório contém a solução que desenvolvi para o desafio técnico de QA.  
O objetivo foi validar pontos principais da página inicial da Amazon Brasil (https://www.amazon.com.br), cobrindo testes funcionais, usabilidade e desempenho.

---

## Ferramentas utilizadas
- Java 17
- JUnit 5
- Selenium WebDriver
- Maven
- IntelliJ IDEA

---

## Estratégia de Testes
Montei a estratégia pensando em três frentes:
1. Funcionalidade: garantir que busca, autocomplete e menus funcionam corretamente.
2. Usabilidade: checar se o menu aparece tanto em desktop quanto no modo mobile.
3. Desempenho: medir o tempo de carregamento da página inicial e validar se está dentro de um limite aceitável.

Automatizei os cenários mais críticos e repetitivos e deixei alguns complementares para execução manual.

---

## Casos de Teste

### Autocomplete (Sugestões de Pesquisa)
| ID | Cenário | Tipo | Resultado Esperado | Status |
|----|---------|------|--------------------|--------|
| CT-001 | Digitar texto válido (ex: “iPhone 16”) | Positivo | Exibir lista de sugestões de busca | Automatizado |
| CT-002 | Digitar menos de 3 caracteres (ex: “ip”) | Negativo | Não exibir sugestões | Manual |
| CT-003 | Digitar palavra inexistente (ex: “xpto123”) | Negativo | Não exibir sugestões | Manual |

---

### Menu de Navegação (Desktop e Mobile)
| ID | Cenário | Tipo | Resultado Esperado | Status |
|----|---------|------|--------------------|--------|
| CT-004 | Acessar site em resolução desktop | Positivo | Menu principal visível | Automatizado |
| CT-005 | Acessar site em resolução 390x844 (mobile) | Positivo | Botão hambúrguer visível | Automatizado |
| CT-006 | Clicar no botão hambúrguer no mobile | Positivo | Exibir opções de navegação lateral | Manual |
| CT-007 | Acessar com internet lenta | Negativo | Menu deve carregar corretamente sem quebrar layout | Manual |

---

### Performance/Carregamento
| ID | Cenário | Tipo | Resultado Esperado | Status |
|----|---------|------|--------------------|--------|
| CT-008 | Acessar página inicial | Positivo | Página deve carregar em menos de 4s | Automatizado |
| CT-009 | Simular rede lenta (3G) | Negativo | Página deve carregar em até 10s | Manual |

---

## Resultados
- Todos os testes automatizados foram executados com sucesso e passaram.
- Os testes manuais foram mapeados, mas não automatizados por não serem o foco principal neste desafio.

---

## Dificuldades e aprendizados
- Tive que lidar com caracteres invisíveis no código e ajustes em seletores dinâmicos da Amazon.
- Melhorei a organização do código, evitando duplicações e mantendo o padrão de clean code.
- Validei que o site responde bem em desktop e mobile, mas o menu em mobile pode exigir melhorias de acessibilidade.

---

## Conclusão
O desafio foi concluído cobrindo testes funcionais, usabilidade (desktop e mobile) e performance (tempo de carregamento).  
Os cenários mais críticos estão automatizados e os demais estão documentados para execução manual.