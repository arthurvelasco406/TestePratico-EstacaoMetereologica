# Teste Prático-Estação Meteorológica

## Requisitos para executar
- JDK 27.0.1

## Como executar
- Baixe o projeto em seu computador a partir da branch `main` do repositório.
- Abra o projeto em sua IDE. Para evitar qualquer incompatibilidade, sugiro que utilize o Intellij, pois foi a IDE usada no desenvolvimento.
- Execute o arquivo `Main`, localizado em `src/main/java/org/project`

## Decisões
**Interação com o usuário**
<br>
Para melhor interação com o usuário, decidi criar um menu para ele digitar a opção que deseja realizar. Acredito que dessa forma seja mais agradável do que por linha de comando, pois assim o usuário não precisa decorar comando específicos. 

**Problemas de leituras e arquivos**
<br>
Como uma leitura pode ter mais de um problema, decidi criar no objeto uma lista de problemas que são adicionado a ela durante sua validação e criação. Como ter um problema não impede a leitura de existir ou de ter algum dado que possa ser usado de outra forma, ela pode ser instanciada mesmo tendo problemas em sua lista. Porém, se ela tiver pelo menos 1 problema na lista, automaticamente ela altera a situação para inválida.
<br>

**Caminho fornecido não contém pastas das estações**
<br>
Caso o usuário digite a url de uma pasta que não contenha subpastas com "EST-" no nome, o sistema considera uma pasta válida, se ela existir. Porém, ao tentar realizar uma ação do menu, o sistema irá informar que não foram encontradas as estações e pede que o usuário digite uma nova url através da opção 3 do menu.
<br>

## Limitações conhecidas
O sistema não foi projeto para ser executado através de linha de comando. Ele deve ser executado conforme as instruções e interagir através do menu.

## Uso de I.A
**Modelo: Gemini**

- Criação de regex e DateTimeFormatter para validar o formato dos dados de uma linha de leitura.
<br>
Nessa parte quase não precisei alterar a resposta da IA, pois usei basicamente a regex que ela forneceu de acordo com as regras que descrevi para ela.
<br><br>
- Criação da estrutura do Menu e das funções de capturar a url e opção que o usuário digita no teclado.
<br>
Aqui, precisei alterar algumas partes que ela me forneceu e dividir melhor os comandos em funções novas e mais organizadas, como o uso de Scanner para capturar os dados do teclado.
<br><br>
- Formatação de prints nas funções da classe OpcoesMenu.
<br>
Foi útil para descobir como colocar duas casas decimais em valores do tipo double em Java, algo que não me recordava.
<br><br>
- Criação do leitor de arquivos
<br>
A IA me forneceu o código básico que recebe a url e lê as linhas do arquivo. Novamente, apenas aproveitei esse código e organizei melhor o a estrutura em funções seperadas, pois a IA gerou muitas etapas na mesma função com blocos try-catch aninhados.
<br><br>
- Criacao de Comparator para ordenar a lista de estações em ordem alfabética pelo código.
<br><br>
- Conferência de resultados do programa com os dados dos arquivos.
<br>
Usei a IA para conferir se havia erros de horário repetidos em alguns arquivos de teste pois os resultados da aplicação estavam mostrando problemas. Assim, consegui identificar uma validação incorreta que estava adicionando problemas em leituras que estavam corretas. Durante esse uso específico também foi utilizado o ChatGPT para dupla conferência.
