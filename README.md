# Jogo CRAPS
![License](https://img.shields.io/badge/Code%20License-MIT-green.svg)
![java](https://img.shields.io/badge/UFSC-APS-green.svg)

<br/>

<img src="src/main/resources/imagens/craps_display_900.png"/>

**Data:**
04/07/2017

## Descrição do projeto
Desenvolvimento de um programa que permite disputar apostas no jogo de cassino chamado CRAPS entre dois usuários. UFSC - INE5608

## Autor
Bruno Aurélio Rozza de Moura Campos

## Sumário
1. Requisitos do sistema
2. Instalação
3. Versão atual e seus aspectos
4. Restrições
5. Melhorias para próximas versões


**1. Requisitos do sistema**

Para executar o jogo é necessário:
 - Java (JDK para compilar, JRE para executar) na versão 8 ou superior.
 - Maven 3, para gerar o jar.
 - Conexão com a internet (ou um servidor local) para jogar com outros usuários em rede.
 - Os arquivos do NetGames, que não estão no repositório: `ngnrtFramework.jar`, `NetGamesFileOffline.jar` e `servidor.jar`.


**2. Instalação e execução**

 - Não é necessário instalar o jogo para que ele seja executado.
 - Copie o `ngnrtFramework.jar` para `src/main/resources/servidorNetGames/` (ou informe outro caminho com `-Dnetgames.jar=<caminho>`).
 - Gere o jar e rode os testes com: `mvn clean package`
 - Para jogar em rede local, inicie o servidor no diretório `servidorNetGames` com `java -jar servidor.jar` (veja `src/main/resources/README.md`).
 - Execute o jogo, colocando o framework no classpath:

```bash
# Linux/macOS (no Windows, troque ":" por ";")
java -cp target/game-craps-1.0.jar:src/main/resources/servidorNetGames/ngnrtFramework.jar:<caminho>/log4j-1.2.17.jar dominiodoproblema.CrapsTest
```

Para iniciar uma partida faça o seguinte:

 - No menu no canto superior esquerdo escolha a opção `conectar`.
 - Defina o nome do jogador.
 - Defina o endereço do servidor.
 - Quando os 2 jogadores estiverem conectados, um deles escolhe `iniciar nova Rodada`.

**3. Versão atual e seus aspectos**
- O jogo encontra-se na sua primeira versão com uma interface simples e funcional.
- Número de jogadores suportado: 2.
- Ambos jogadores devem se conectar ao mesmo servidor (por exemplo "venus.inf.ufsc.br" ou "localhost").
- O jogador que inicia a partida faz as primeiras apostas e passa a vez com `Confirmar Apostas`.
- Na primeira jogada (come-out) estão habilitadas as apostas "PASS LINE" e "DONT PASS".
- A mesa é composta pela mesa de aposta, painel de lançamento de dados e a lista de apostas de cada jogador.
- Regras da rodada (linha PASS):
  - Come-out: 7 ou 11 vence; 2, 3 ou 12 (craps) perde; qualquer outro valor vira o POINT.
  - Com POINT: tirar o POINT vence; tirar 7 perde; qualquer outro valor continua a rodada.
- Pagamentos: PASS LINE paga quando a rodada é vencida e DONT PASS quando é perdida.
  Números (4, 5, 6, 8, 9, 10) pagam quando a soma é o número apostado. COME (7 ou 11) e
  DONT COME (2 ou 3) são simplificados, valendo para um único lance. FIELD paga o dobro no 2,
  o triplo no 12 e devolve a aposta em 3, 4, 9, 10 e 11.

**4. Restrições**
- Depende do framework NetGames (UFSC) para a conexão distribuída.
- Os testes automatizados cobrem apenas as regras (`Regra`); a interface é testada manualmente.

**5. Melhorias para próximas versões**
- Melhorar a interface gráfica: adicionar mensagens facilitando o entendimento das possíveis jogadas que o usuário pode fazer e também transferir a imagem dos dados para o adversário.
- Melhorar as imagens das apostas, para que cada click seja inserido uma ficha a mais na aposta.

---

<p  align="left">
    <br/>
	<a href="mailto:brunocampos01@gmail.com" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/email.png" width="30">
	</a>
	<a href="https://stackoverflow.com/users/8329698/bruno-campos" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/stackoverflow.png" width="30">
	</a>
	<a href="https://www.linkedin.com/in/brunocampos01" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/linkedin.png" width="30">
	</a>
	<a href="https://github.com/brunocampos01" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/github.png" width="30"></a>
	<a href="https://medium.com/@brunocampos01" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/medium.png" width="30">
	</a>
    <a rel="license" href="http://creativecommons.org/licenses/by-sa/4.0/"><img alt="Creative Commons License" style="border-width:0" src="https://i.creativecommons.org/l/by-sa/4.0/88x31.png",  align="right" />
    </a>
    <br/>
</p>
