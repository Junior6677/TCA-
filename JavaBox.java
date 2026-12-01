import java.util.Random;
import java.util.Scanner;

public class JavaBox {

    static Random sorteio = new Random();

    public static Scanner sc = new Scanner(System.in);

    public static final String[][] BONECO = {
        // Estágio 0 (0 erros - Inteiro)
        {
            "    ___    ",
            "  _[___]_  ",
            "   (o_o)   ",
            "  /( : )\\  ",
            "  (  :  )  ",
            "~~~~~~~~~~~"
        },
        // Estágio 1 (1 erro - Perdeu o chapéu)
        {
            "           ",
            "           ",
            "   (o_o)   ",
            "  /( : )\\  ",
            "  (  :  )  ",
            "~~~~~~~~~~~"
        },
        // Estágio 2 (2 erros - Perdeu os braços)
        {
            "           ",
            "           ",
            "   (o_o)   ",
            "   ( : )   ",
            "  (  :  )  ",
            "~~~~~~~~~~~"
        },
        // Estágio 3 (3 erros - Base derretendo)
        {
            "           ",
            "           ",
            "   (o_o)   ",
            "   ( : )   ",
            "  (_____)  ",
            "~~~~~~~~~~~"
        },
        // Estágio 4 (4 erros - Só a cabeça)
        {
            "           ",
            "           ",
            "           ",
            "   (o_o)   ",
            "  (_____)  ",
            "~~~~~~~~~~~"
        },
        // Estágio 5 (5 erros - Quase uma poça)
        {
            "           ",
            "           ",
            "           ",
            "           ",
            "   (o_o)   ",
            "~~~~~~~~~~~"
        },
        // Estágio 6 (6 erros - Derreteu)
        {
            "           ",
            "           ",
            "           ",
            "           ",
            "  _..o.._  ",
            "~~~~~~~~~~~"
        },
        // Estágio 7 (7 erros - Apenas uma bolinha)
        {
            "           ",
            "           ",
            "           ",
            "           ",
            "     o     ",
            "~~~~~~~~~~~"
        },
        // Estágio 8 (8 erros - Fim de jogo)
        {
            "           ",
            "           ",
            "YOU LOSE :(",
            "           ",
            "           ",
            "~~~~~~~~~~~"
        }
    };
    // Matriz em que cada linha do estágio é uma String, e que o índice do estágio é o número de erros

    public static void mostrarBoneco(int erros) {
        for (int j = 0; j < BONECO[erros].length; j++) {
            System.out.println(BONECO[erros][j]);
        }
    }
    // "BONECO[erros]" é o estágio atual, o laço imprime as 6 linhas do desenho
    // Ex.: Se erros = 2, será imprimido o estágio 2 do boneco (perdeu os braços)

    public static void jogoDaPhorka(String palavraSecreta) {

        int erros = 0;
        int maxErros = 8;

        char[] palavra = palavraSecreta.toCharArray();
        // "toCharArray" converte uma String num novo vetor de char
        // O caso acima transforma a variável "palavraSecreta" num vetor de char chamado de "palavra"
        // Ex.: "java" => palavra = {'j', 'a', 'v', 'a'}

        char[] progresso = new char[palavraSecreta.length()];
        // "progresso" será os travessões que o jogador vê na tela

        for (int i = 0; i < progresso.length; i++) {
            progresso[i] = '_';
        }
        // transforma o progresso nos travessões

        boolean[] letrasChutadas = new boolean[26];

        while (erros < maxErros) {

            System.out.printf("\nTentativas restantes: %d\n", (maxErros - erros));
            mostrarBoneco(erros);
            System.out.println(progresso);
            System.out.println("\nDigite uma letra: ");

            String letra = sc.nextLine().trim().toUpperCase();
            // "toUpperCase" converte uma String digitada para maiúsculo
            // "trim" ignora os espaços em branco ao lado da String. Ex.: "a "

            BibliotecaTCA.limparTela();
            // método da BibliotecaTCA.java

            if (letra.isEmpty()) {
                System.out.println("\nSem resposta");
                continue;
            }
            // verifica se o usuário não respondeu (deu enter sem uma entrada)

            char chute = letra.charAt(0);
            // "charAt" retorna um caractere de uma posição específica da entrada
            // O caso acima está retornando um caractere da posição 0 da entrada

            System.out.println("\nVocê chutou: " + letra);

            if (chute < 'A' || chute > 'Z') {
                System.out.printf("%c não é uma letra de A a Z\n", chute);
                continue;
            }
            // É usado como referência os valores dos caracteres 'A' e 'Z' em decimal
            // 'A' = 65 em decimal; 'Z' = 90 em decimal
            // Acima ou abaixo disso são outros caracteres

            if (letrasChutadas[chute - 'A']) {
                System.out.printf("A letra %c já foi digitada\n", chute);
                continue;
            }
            // Usa como referência o 'A' pois "(chute - 'A')" dá como resultado o índice do vetor das letras chutadas

            letrasChutadas[chute - 'A'] = true;
            // marca a letra como já chutada, para bloquear um segundo chute igual

            // 167 - 181: verifica se acertou o chute
            boolean acertou = false;

            for (int j = 0; j < palavra.length; j++) {
                if (chute == palavra[j]) {
                    progresso[j] = palavra[j];
                    acertou = true;
                }
            }

            if (acertou) {
                System.out.println("Parabéns, você acertou uma letra!!");
            } else {
                System.out.printf("A letra %c não está na palavra secreta\n", chute);
                erros++;
            }

            // 183 - 210: verifica a vítoria ou derrota no jogo da phorka
            boolean ganhou = true;

            for (int k = 0; k < progresso.length; k++) {
                if (progresso[k] == '_') {
                    ganhou = false;
                }
            }
            // o for acima verifica no progresso se há algum travessão
            // a palavra é descoberta quando não sobra nenhum travessão no progresso

            if (ganhou) {
                BibliotecaTCA.limparTela();
                mostrarBoneco(erros);
                System.out.println("");
                System.out.println(progresso);
                System.out.println("\nParabéns, você descobriu a palavra secreta!!");
                BibliotecaTCA.esperar(5000);
                break;
            }
        }
        if (erros == maxErros) {
            BibliotecaTCA.limparTela();
            mostrarBoneco(erros);
            System.out.println("\nBoa tentativa, não foi dessa vez");
            System.out.println("A palavra secreta era: " + palavraSecreta);
            BibliotecaTCA.esperar(5000);
        }
    }

    public static String[] lerTema(String arquivo) {

        String texto = BibliotecaTCA.lerDoArquivo(arquivo);

        if (texto == null) {
            return null;
        }

        String[] palavras = texto.trim().split("\n");

        for (int i = 0; i < palavras.length; i++) {
            palavras[i] = palavras[i].trim();
        }

        return palavras;
    }
    // "split("\n")" transforma em vetor (sugestão de BibliotecaTCA.java, linha 585). "null" indica arquivo ausente

    static void inicializarTabuleiro(char[][] tabuleiro) {

        for (int y = 0; y < tabuleiro.length; y++) {

            for (int z = 0; z < tabuleiro.length; z++) {
                tabuleiro[y][z] = '~';
            }
        }
    }

    static void imprimirTabuleiro(char[][] tabuleiro) {

        System.out.print("  ");

        for (int c = 0; c < tabuleiro.length; c++) {
            System.out.print(c + " ");
        }
        
        System.out.println();

        for (int i = 0; i < tabuleiro.length; i++) {

            System.out.print(i + " ");

            for (int j = 0; j < tabuleiro.length; j++) {
                char celula = tabuleiro[i][j];
                System.out.print((celula == 'N' ? '~' : celula) + " ");
            }
            System.out.println();
        }
    }

    public static boolean cabeNoTabuleiro(char[][] tabuleiro, int linha, int coluna, int tamanhoDosNavios) {

        if (coluna + tamanhoDosNavios > tabuleiro.length) {
            return false;
        }

        for (int i = 0; i < tamanhoDosNavios; i++) {
            if (tabuleiro[linha][coluna + i] != '~') {
                return false;
            }
        }

        return true;
    }

    static void posicionarNavios(char[][] tabuleiro, int quantidadeDeNavios, int tamanhoDosNavios) {

        for (int n = 0; n < quantidadeDeNavios; n++) {

            int linha = sorteio.nextInt(tabuleiro.length);
            int coluna = sorteio.nextInt(tabuleiro.length);

            while (!cabeNoTabuleiro(tabuleiro, linha, coluna, tamanhoDosNavios)) {
                linha = sorteio.nextInt(tabuleiro.length);
                coluna = sorteio.nextInt(tabuleiro.length);
            }

            for (int i = 0; i < tamanhoDosNavios; i++) {
                tabuleiro[linha][coluna + i] = 'N';
            }
        }
    }

    static void mostrarNaviosRestantes(char[][] tabuleiro) {

        System.out.println("Navios que restaram:");

        for (int i = 0; i < tabuleiro.length; i++) {
            for (int j = 0; j < tabuleiro.length; j++) {
                if (tabuleiro[i][j] == 'N') {
                    System.out.println("Linha " + i + ", coluna " + j);
                }
            }
        }
    }

    public static void main(String[] args) {

        BibliotecaTCA.esperar(1000);
        BibliotecaTCA.limparTela();
        System.out.println("\nJogo feito por:\n\nJunior Felipe L. dos Anjos\nRaphael Victor D. Eleoteri");
        BibliotecaTCA.esperar(4000);
        
        while (true) {

            BibliotecaTCA.limparTela();
            System.out.println("""
             _                   ____            
            | | __ ___   ____ _ | __ )  _____  __
         _  | |/ _` \\ \\ / / _` ||  _ \\ / _ \\ \\/ /
        | |_| | (_| |\\ V / (_| || |_) | (_) >  < 
         \\___/ \\__,_| \\_/ \\__,_||____/ \\___/_/\\_\\
        """);

        System.out.println("Olá! Bem-vindo ao JavaBox. Escolha um minigame para jogar:\n");
        System.out.println("1 => JOGO DA PHORKA\n2 => BATALHA NAVAL\n\n(Insira 3 para sair do jogo)\n");

        int escolhaJogos = sc.nextInt();
        sc.nextLine();
        BibliotecaTCA.limparTela();

            switch (escolhaJogos) {

                case 1:

                System.out.println();
                String[] modosJogoDaPhorka = {"MODO NORMAL", "MODO PERSONALIZADO"};
                int escolhaJogoDaPhorka = BibliotecaTCA.escolherNoMenu("ESCOLHA O MODO DE JOGO:", modosJogoDaPhorka);

                    switch (escolhaJogoDaPhorka) {

                        
                        case 0:

                            BibliotecaTCA.limparTela();

                            System.out.println("\nModo Escolhido: NORMAL");
                            BibliotecaTCA.esperar(2000);

                            System.out.println("\nEscolha seu tema: \n0 => tema padrão \n1 => verbos \n2 => nomes \n3 => adjetivos \n4 => estados e capitais\n");

                            int lista = sc.nextInt();
                            sc.nextLine();
                            // O "nextLine" acima consome o Enter que ficou no buffer depois do número

                            String[] palavras;

                            switch (lista) {

                                case 0:

                                    BibliotecaTCA.limparTela();
                                    System.out.println("\nTEMA ESCOLHIDO: PADRÃO");
                                    BibliotecaTCA.esperar(2000);
                                    System.out.println("\nVamos Lá!! Descubra a palavra secreta");
                                    palavras = lerTema("temaPadrao.txt");
                                    break;

                                case 1:

                                    BibliotecaTCA.limparTela();
                                    System.out.println("\nTEMA ESCOLHIDO: VERBOS");
                                    BibliotecaTCA.esperar(2000);
                                    System.out.println("\nVamos Lá!! Descubra a palavra secreta");
                                    palavras = lerTema("temaVerbos.txt");
                                    break;

                                case 2:

                                    BibliotecaTCA.limparTela();
                                    System.out.println("\nTEMA ESCOLHIDO: NOMES");
                                    BibliotecaTCA.esperar(2000);
                                    System.out.println("\nVamos Lá!! Descubra a palavra secreta");
                                    palavras = lerTema("temaNomes.txt");
                                    break;

                                case 3:

                                    BibliotecaTCA.limparTela();
                                    System.out.println("\nTEMA ESCOLHIDO: ADJETIVOS");
                                    BibliotecaTCA.esperar(2000);
                                    System.out.println("\nVamos Lá!! Descubra a palavra secreta");
                                    palavras = lerTema("temaAdjetivos.txt");
                                    break;

                                case 4:

                                    BibliotecaTCA.limparTela();
                                    System.out.println("\nTEMA ESCOLHIDO: ESTADOS E CAPITAIS");
                                    BibliotecaTCA.esperar(2000);
                                    System.out.println("\nVamos Lá!! Descubra a palavra secreta");
                                    palavras = lerTema("temaEstadosCapitais.txt");
                                    break;

                                default:

                                    BibliotecaTCA.limparTela();
                                    System.out.println("\nNÚMERO ESCOLHIDO NÃO EXISTE, TEMA PADRÃO ESCOLHIDO");
                                    BibliotecaTCA.esperar(2000);
                                    System.out.println("\nVamos Lá!! Descubra a palavra secreta");
                                    palavras = lerTema("temaPadrao.txt");
                                    break;

                            }//SWITCH (TEMAS)

                            if (palavras == null) {
                                System.out.println("\nNão foi possível carregar o tema.");
                                BibliotecaTCA.esperar(3000);
                                break;
                            }

                            int posicao = sorteio.nextInt(palavras.length);
                            String palavraSecreta = palavras[posicao];

                            jogoDaPhorka(palavraSecreta);
                            break;

                        // OPÇÃO 0 (MODO NORMAL)
                        ////////////////////////////////////////////////////////////////////////////////////////////////
                    
                        case 1:

                            BibliotecaTCA.limparTela();

                            System.out.println("\nModo Escolhido: PERSONALIZADO");
                            BibliotecaTCA.esperar(2000);

                            System.out.println("\nVamos Lá!! Digite sua palavra secreta abaixo:\n(OBS.: Use apenas letras de A a Z, sem espaços, sem acentos/outros caracteres, não deixe em branco)\n");

                            // O valor inicial existe só para a variável ser declarada antes do while, e o laço sempre a substitui
                            String palavraDoUsuario = "";
                            boolean valida = false;

                            while (!valida) {

                                palavraDoUsuario = sc.nextLine().trim().toUpperCase();
                                // "toUpperCase" converte uma String digitada para maiúsculo
                                // "trim" ignora os espaços em branco ao lado da String. Ex.: "a "

                                BibliotecaTCA.limparTela();
                                valida = true;

                                for (int i = 0; i < palavraDoUsuario.length(); i++) {

                                    char c = palavraDoUsuario.charAt(i);

                                    if (c < 'A' || c > 'Z') {
                                        valida = false;
                                        break;
                                    }
                                }

                                if (palavraDoUsuario.isEmpty()) {
                                    valida = false;
                                }
                                if (!valida) {
                                    System.out.println("\nA palavra digitada é inválida, por favor digite novamente:\n");
                                }
                            }
                            //Este while repete até a palavra ser válida, ou seja: quando não há acentos/outros caracteres

                            jogoDaPhorka(palavraDoUsuario);
                            break;

                        // OPÇÃO 1 (MODO PERSONALIZADO)    
                        ///////////////////////////////////////////////////////////////////////////////////////////////
    
                    }// SWITCH (escolhaJogoDaPhorka)

                    break;
                
                // JOGO DA PHORKA
                ///////////////////////////////////////////////////////////////////////////////////////////////
                
                case 2:

                BibliotecaTCA.limparTela();
                System.out.println("\nJOGO ESCOLHIDO: BATALHA NAVAL\n\n");
                BibliotecaTCA.esperar(3500);

                BibliotecaTCA.limparTela();
                System.out.println("Insira o tamanho do tabuleiro:\n");
                int tamanhoDoTabuleiro = sc.nextInt();

                BibliotecaTCA.limparTela();
                System.out.println("Insira a quantidade de navios:\n");
                int quantidadeDeNavios = sc.nextInt();

                BibliotecaTCA.limparTela();
                System.out.println("Insira o tamanho dos navios:\n");
                int tamanhoDosNavios = sc.nextInt();

                char[][] tabuleiro = new char[tamanhoDoTabuleiro][tamanhoDoTabuleiro];
                int totalDePartesNavios = 0;
                int tentativas = 0;
                int pontos = 0;
                String mensagem = "";

                while (tamanhoDosNavios > tamanhoDoTabuleiro) {
                    System.out.println("Digite um número menor ou igual ao tamanho do tabuleiro");
                    tamanhoDosNavios = sc.nextInt();
                    BibliotecaTCA.limparTela();
                }

                int maxNavios = tamanhoDoTabuleiro * tamanhoDoTabuleiro;
                int maxTentativas = maxNavios / 2;

                totalDePartesNavios = quantidadeDeNavios * tamanhoDosNavios;

                BibliotecaTCA.limparTela();
                inicializarTabuleiro(tabuleiro);
                posicionarNavios(tabuleiro, quantidadeDeNavios, tamanhoDosNavios);

                while (tentativas < maxTentativas && pontos < totalDePartesNavios) {

                    BibliotecaTCA.limparTela();
                    imprimirTabuleiro(tabuleiro);
                    System.out.println();

                    if (!mensagem.isEmpty()) {
                        System.out.println(mensagem);
                        System.out.println();
                        mensagem = "";
                    }

                    System.out.println("Tentativas restantes: " + (maxTentativas - tentativas));
                    System.out.println("Insira linha e coluna:\n");
                    int linha = sc.nextInt();
                    int coluna = sc.nextInt();

                    if (linha < 0 || linha >= tamanhoDoTabuleiro) {
                        mensagem = "erro, disparo fora de campo";
                        System.out.println();
                        continue;
                    }

                    if (coluna < 0 || coluna >= tamanhoDoTabuleiro) {
                        mensagem = "erro, disparo fora de campo";
                        System.out.println();
                        continue;
                    }

                    if (tabuleiro[linha][coluna] == 'X' || tabuleiro[linha][coluna] == 'A') {
                        mensagem = "Você já atirou nessa posição! Escolha outra";
                        System.out.println();
                        continue;
                    }

                    tentativas++;

                    if (tabuleiro[linha][coluna] == 'N') {
                        tabuleiro[linha][coluna] = 'X';
                        pontos++;
                        mensagem = "FOGO! Você acertou parte de um navio!";
                        System.out.println();
                    } else {
                        tabuleiro[linha][coluna] = 'A';
                        mensagem = "ÁGUA! Nada por aqui";
                        System.out.println();
                    }
                }

                BibliotecaTCA.limparTela();
                imprimirTabuleiro(tabuleiro);

                if (!mensagem.isEmpty()) {
                    System.out.println(mensagem);
                    System.out.println();
                }

                if (pontos == totalDePartesNavios) {
                    imprimirTabuleiro(tabuleiro);
                    System.out.println("\nParabéns!! Você ganhou!!");
                    BibliotecaTCA.esperar(5000);
                } else {
                    System.out.println("Que pena, não foi dessa vez\n");
                    System.out.println();
                    mostrarNaviosRestantes(tabuleiro);
                    BibliotecaTCA.esperar(15000);
                }

                break;

                // BATALHA NAVAL
                ///////////////////////////////////////////////////////////////////////////////////////////////

            } // SWITCH (escolhaJogos)

            if (escolhaJogos == 3) {
                System.out.println("\nObrigado por jogar :)");
                break;
            } // OPÇÃO DE SAIR

        } // WHILE (true)

    } // MAIN

} // CLASS
