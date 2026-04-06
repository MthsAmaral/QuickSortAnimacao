package org.example.quicksortanimacao;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.util.concurrent.CountDownLatch;

import static java.lang.Thread.sleep;

public class Principal extends Application {

    private AnchorPane pane;
    private Button botao_inicio;
    private Button[] vet;
    private Text[] programa;
    private Text titulo;
    Vetor vetor = new Vetor();
    private static final int t = 600; //tempo para mudar as linhas
    private static final int t2 = 20; //tempo para mudar os elementos entre si

    private Label labelI, labelJ;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception
    {
        vetor.gerarVetor();
        stage.setTitle("Pesquisa e Ordenação - Quick Sort sem Pivô");
        pane = new AnchorPane();

        // DEFINO O BOTÃO INÍCIO E TODAS AS SUAS FUNÇÕES
        botao_inicio = new Button();
        botao_inicio.setLayoutX(10);
        botao_inicio.setLayoutY(150);
        botao_inicio.setText("Iniciar");
        botao_inicio.setStyle("-fx-background-color: #3F51B5; -fx-text-fill: white;");
        botao_inicio.setOnAction(e -> {
            botao_inicio.setDisable(true);
            iniciarOrdenacao();
        });
        pane.getChildren().add(botao_inicio);


        configurarLabels();
        criarBotoes();
        criarAlgoritmo();
        criarTitulo();

        Scene scene = new Scene(pane, 1200, 800);
        stage.setScene(scene);
        stage.show();
    }

    public void criarTitulo() {
        titulo = new Text("QuickSort | Recursivo");

        // Fonte moderna, limpa e profissional
        titulo.setFont(Font.font("Verdana", FontWeight.BOLD, 34));
        titulo.setLayoutY(80);
        titulo.setLayoutX(100);

        // Efeito de sombra sutil (apenas para dar uma leve profundidade no branco)
        DropShadow sombraLeve = new DropShadow();
        sombraLeve.setRadius(3.0);
        sombraLeve.setOffsetX(2.0);
        sombraLeve.setOffsetY(2.0);
        sombraLeve.setColor(Color.color(0.1, 0.1, 0.1, 0.15)); // Cinza bem transparente
        titulo.setEffect(sombraLeve);

        // Gradiente Linear: Azul Marinho para um Azul mais vivo
        // Isso destaca o título sem parecer "carnaval" sobre o fundo branco
        LinearGradient gradiente = new LinearGradient(
                0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#1A237E")), // Indigo profundo
                new Stop(1, Color.web("#3F51B5"))  // Azul Royal suave
        );
        titulo.setFill(gradiente);

        //linha decorativa embaixo do título
        Line linhaDecorativa = new Line(100, 95, 550, 95);
        linhaDecorativa.setStroke(Color.web("#3F51B5"));
        linhaDecorativa.setStrokeWidth(2);
        linhaDecorativa.setOpacity(0.5);
        pane.getChildren().addAll(titulo, linhaDecorativa);
    }

    public void criarBotoes() {
        vet = new Button[10];
        for (int i = 0; i < vetor.getTL(); i++) {
            vet[i] = new Button(String.valueOf(vetor.getIndice(i)));
            vet[i].setLayoutX(100 + (i*50));
            vet[i].setLayoutY(150);
            vet[i].setMinHeight(40);
            vet[i].setMinWidth(40);
            vet[i].setFont(new Font("Arial",14));
            pane.getChildren().add(vet[i]);
        }
    }

    public void criarAlgoritmo() {
        programa = new Text[20];

        programa[0] = new Text("public void quickSP(int ini, int fim) {");
        programa[1] = new Text("|  int i = ini, j = fim, aux;");
        programa[2] = new Text("|  boolean flag = true;");
        programa[3] = new Text("|  while (i < j) {");
        programa[4] = new Text("|  |  if (flag)");
        programa[5] = new Text("|  |  |  while (i < j && vet[i] <= vet[j])");
        programa[6] = new Text("|  |  |  |  i++;");
        programa[7] = new Text("|  |  else");
        programa[8] = new Text("|  |  |  while (i < j && vet[j] >= vet[i])");
        programa[9] = new Text("|  |  |  |  j--;");
        programa[10] = new Text("|  |  aux = vet[i];");
        programa[11] = new Text("|  |  vet[i] = vet[j];");
        programa[12] = new Text("|  |  vet[j] = aux;");
        programa[13] = new Text("|  |  flag = !flag;");
        programa[14] = new Text("|  }");
        programa[15] = new Text("|  if(ini < i-1)");
        programa[16] = new Text("|  |  quickSP(ini, i - 1);");
        programa[17] = new Text("|  if(j+1 < fim)");
        programa[18] = new Text("|  |  quickSP(j + 1, fim);");
        programa[19] = new Text("}");

        for (int i = 0; i < programa.length; i++) {
            programa[i].setLayoutX(620); // Ajuste conforme sua tela
            programa[i].setLayoutY(150 + i * 20);
            programa[i].setStyle("-fx-fill: #000000;");
            programa[i].setFont(Font.font("Monospaced", 19));
            pane.getChildren().add(programa[i]);
        }

    }

    private void atualizarPonteiros(int i, int j) {
        Platform.runLater(() -> {
            labelI.setVisible(true);
            labelJ.setVisible(true);

            // Posiciona a label "i" acima do botão vet[i]
            labelI.setLayoutX(vet[i].getLayoutX() + 15);
            labelI.setLayoutY(vet[i].getLayoutY() - 25);

            // Posiciona a label "j" abaixo do botão vet[j]
            labelJ.setLayoutX(vet[j].getLayoutX() + 15);
            labelJ.setLayoutY(vet[j].getLayoutY() + 45);
        });
    }

    public void configurarLabels() {
        labelI = new Label("i");
        labelJ = new Label("j");
        labelI.setStyle("-fx-text-fill: #000000; -fx-font-weight: bold; -fx-font-size: 16;");
        labelJ.setStyle("-fx-text-fill: #000000; -fx-font-weight: bold; -fx-font-size: 16;");
        labelI.setVisible(false);
        labelJ.setVisible(false);
        pane.getChildren().addAll(labelI, labelJ);
    }

    public void iniciarOrdenacao() {
        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws InterruptedException {

                Platform.runLater(() -> {
                    // Remove apenas elementos da árvore antiga, PRESERVANDO o vetor principal
                    pane.getChildren().removeIf(node -> {
                        if (node instanceof Button && node != botao_inicio) {
                            // Se o botão faz parte do vetor principal, não removemos
                            for (Button b : vet) {
                                if (b == node)
                                    return false;
                            }
                            return true; // Remove os outros botões (da árvore)
                        }
                        return false;
                    });
                });

                // Chamada inicial (agora muito mais limpa, sem as larguras)
                quickSP(0, vetor.getTL() - 1, 0);

                setarBotoesVerde();
                botao_inicio.setDisable(false);

                return null;
            }

            public void setarBotoesVerde() throws InterruptedException {
                for(int i = 0; i < vetor.getTL(); i++){
                    setarCorBotao(vet[i], 2); //o dois é o código para a cor verde
                    sleep(100);
                }
            }

            private void quickSP(int ini, int fim, int nivel) throws InterruptedException {
                limparLinhas();
                setarCorTexto(programa[0], 3);
                sleep(t);

                limparLinhas();
                setarCorTexto(programa[1], 1);
                int i = ini, j = fim;
                atualizarPonteiros(i, j);
                sleep(t);

                limparLinhas();
                setarCorTexto(programa[2], 1);
                boolean flag = true;
                sleep(t);

                while (i < j) {
                    limparLinhas();
                    setarCorTexto(programa[3], 2);
                    sleep(t);

                    if (flag) {
                        setarCorTexto(programa[4], 1); sleep(t);
                        setarCorTexto(programa[5], 1); sleep(t);

                        // Pintar as caixas que serão comparadas
                        setarCorBotao(vet[i], 4); // Laranja/Amarelo
                        setarCorBotao(vet[j], 4); // Laranja/Amarelo
                        // linha condicao laranja
                        setarCorTexto(programa[5], 4);

                        while (i < j && valor(i) <= valor(j)) {
                            setarCorTexto(programa[6], 1);

                            // Resetar a cor do 'i' antigo antes de avançar
                            setarCorBotao(vet[i], 0);

                            i++;
                            atualizarPonteiros(i, j);

                            // Pintar o novo 'i' para a próxima comparação
                            if(i < vetor.getTL()) setarCorBotao(vet[i], 4);

                            sleep(t);
                            setarCorTexto(programa[6], 0);
                        }
                        // Limpar cores após sair do loop de busca
                        setarCorBotao(vet[i], 0);
                        setarCorBotao(vet[j], 0);

                        setarCorTexto(programa[5], 0);
                        setarCorTexto(programa[4], 0);
                    } else {
                        setarCorTexto(programa[7], 1); sleep(t);
                        setarCorTexto(programa[8], 1); sleep(t);

                        // Pintar as caixas que serão comparadas
                        setarCorBotao(vet[i], 4);
                        setarCorBotao(vet[j], 4);
                        setarCorTexto(programa[8], 4);

                        while (i < j && valor(j) >= valor(i)) {
                            setarCorTexto(programa[9], 1);

                            // Resetar a cor do 'j' antigo
                            setarCorBotao(vet[j], 0);

                            j--;
                            atualizarPonteiros(i, j);

                            // Pintar o novo 'j'
                            if(j >= 0)
                                setarCorBotao(vet[j], 4);

                            sleep(t);
                            setarCorTexto(programa[9], 0);
                        }
                        // Limpar cores
                        setarCorBotao(vet[i], 0);
                        setarCorBotao(vet[j], 0);

                        setarCorTexto(programa[8], 0);
                        setarCorTexto(programa[7], 0);
                    }


                    // Se entrou aqui, é porque encontrou elementos para trocar
                    setarCorBotao(vet[i], 1); // Vermelho para indicar a troca
                    setarCorBotao(vet[j], 1);

                    setarCorTexto(programa[10], 1);
                    setarCorTexto(programa[11], 1);
                    setarCorTexto(programa[12], 1);

                    move_botoes(i, j);
                    atualizarPonteiros(i, j);
                    sleep(t);

                    // Voltar para cor padrão após a animação
                    setarCorBotao(vet[i], 0);
                    setarCorBotao(vet[j], 0);

                    setarCorTexto(programa[10], 0);
                    setarCorTexto(programa[11], 0);
                    setarCorTexto(programa[12], 0);


                    setarCorTexto(programa[13], 1);
                    flag = !flag;
                    sleep(t);
                    setarCorTexto(programa[13], 0);
                }

                // Final do loop: i encontrou j
                setarCorTexto(programa[14], 1);
                setarCorTexto(programa[3], 0);
                setarCorBotao(vet[i], 2); // Verde: Elemento fixado
                sleep(t);
                setarCorTexto(programa[14], 0);

                // --- Parte Visual da Árvore ---
                desenharSubvetorNaArvore(ini, i - 1, nivel + 1, 1);
                desenharSubvetorNaArvore(i, i, nivel + 1, 0);
                desenharSubvetorNaArvore(i + 1, fim, nivel + 1, 2);

                // Recursão
                limparLinhas();
                setarCorTexto(programa[15], 1);
                sleep(t);
                if (ini < i - 1) {
                    setarCorTexto(programa[16], 3);
                    sleep(t);
                    quickSP(ini, i - 1, nivel + 1);
                }

                limparLinhas();
                setarCorTexto(programa[17], 1);
                sleep(t);
                if (j + 1 < fim) {
                    setarCorTexto(programa[18], 7);
                    sleep(t);
                    quickSP(j + 1, fim, nivel + 1);
                }

                limparLinhas();
            }

            private void desenharSubvetorNaArvore(int ini, int fim, int nivel, int tipo) {
                Platform.runLater(() -> {
                    double espacamentoY = 70; // Distância entre os níveis da árvore
                    double yBase = 230;       // Onde a árvore começa (abaixo do vetor principal)

                    for (int k = ini; k <= fim; k++) {
                        Button b = new Button(vet[k].getText());

                        // Mantém a mesma coluna X do vetor original
                        b.setLayoutX(100 + (k * 50));
                        b.setLayoutY(yBase + (nivel * espacamentoY));

                        b.setMinSize(40, 40);

                        // Estilização por tipo
                        if (tipo == 1)
                            b.setStyle("-fx-background-color: #2175f3; -fx-text-fill: white;"); // Esq
                        else if (tipo == 2)
                            b.setStyle("-fx-background-color: #5527b0; -fx-text-fill: white;"); // Dir
                        else
                            b.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;"); // Pivô/Ordenado

                        pane.getChildren().add(b);
                    }
                });
            }


            private int valor(int i) {
                return Integer.parseInt(vet[i].getText());
            }

            private void move_botoes(int x, int y) throws InterruptedException {
                CountDownLatch latch = new CountDownLatch(1);

                Platform.runLater(() -> {
                    Task<Void> mover = new Task<Void>() {
                        @Override
                        protected Void call() {
                            try {
                                //permutação na tela do vetor principal
                                // SUBIR O X e DESCER O Y
                                for (int i = 0; i < 10; i++) {
                                    Platform.runLater(() -> vet[x].setLayoutY(vet[x].getLayoutY() + 5));
                                    Platform.runLater(() -> vet[y].setLayoutY(vet[y].getLayoutY() - 5));
                                    sleep(t2);
                                }

                                int iteracoes = Math.abs((int)((vet[y].getLayoutX() - vet[x].getLayoutX()) / 5));
                                //ANDAR PARA DIREITA O X e ANDAR PARA A ESQUERDA O Y
                                for (int i = 0; i < iteracoes; i++) {
                                    Platform.runLater(() -> vet[x].setLayoutX(vet[x].getLayoutX() + 5));
                                    Platform.runLater(() -> vet[y].setLayoutX(vet[y].getLayoutX() - 5));
                                    sleep(t2);
                                }

                                //DESCER O X e SUBIR O Y
                                for (int i = 0; i < 10; i++) {
                                    Platform.runLater(() -> vet[x].setLayoutY(vet[x].getLayoutY() - 5));
                                    Platform.runLater(() -> vet[y].setLayoutY(vet[y].getLayoutY() + 5));
                                    sleep(t2);
                                }

                                Platform.runLater(() -> {
                                    Button aux = vet[x];
                                    vet[x] = vet[y];
                                    vet[y] = aux;

                                    latch.countDown(); //LIBERA
                                });

                            } catch (Exception e) {
                                e.printStackTrace();
                                latch.countDown();
                            }
                            return null;
                        }
                    };

                    Thread t = new Thread(mover);
                    t.setDaemon(true);
                    t.start();
                });

                // Aguarda a conclusão da animação antes de prosseguir
                latch.await();
            }


            public void setarCorBotao(Button botao, int codigo) {
                Platform.runLater(() -> {
                    // Remover estilos anteriores
                    botao.setStyle("");

                    switch (codigo) {
                        case 0: // Padrão
                            // Não é necessário adicionar estilo, apenas remover os anteriores
                            break;
                        case 1: // Vermelho
                            botao.setStyle("-fx-background-color: #ff4d4d; -fx-text-fill: white;");
                            break;
                        case 2: // Verde
                            botao.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
                            break;
                        case 3: // Azul
                            botao.setStyle("-fx-background-color: #2175f3; -fx-text-fill: white;");
                            break;
                        case 4: // Amarelo
                            botao.setStyle("-fx-background-color: #FFC107; -fx-text-fill: black;");
                            break;
                        case 5: // Roxo
                            botao.setStyle("-fx-background-color: #9C27B0; -fx-text-fill: white;");
                            break;
                        case 6: // Cinza
                            botao.setStyle("-fx-background-color: #4F4F4F; -fx-text-fill: white;");
                            break;
                        case 7: // Roxo
                            botao.setStyle("-fx-background-color: #5527b0; -fx-text-fill: white;");
                            break;
                        default: // Caso o código não seja reconhecido, use a cor padrão
                            break;
                    }
                });
            } /*definir cores para os botões*/


            private void limparLinhas() {
                for (Text t : programa) {
                    setarCorTexto(t, 0); // Volta todos para preto (código 0)
                }
            }


            public void setarCorTexto(Text texto, int codigo) {
                Platform.runLater(() -> {
                    // Remover estilos anteriores
                    texto.setStyle("");

                    switch (codigo) {
                        case 0: // Padrão
                            texto.setStyle("-fx-fill: #000000;");
                            break;
                        case 1: // Vermelho
                            texto.setStyle("-fx-background-color: #A9A9A9; -fx-fill: #ff4d4d;");
                            break;
                        case 2: // Verde
                            texto.setStyle("-fx-fill: #4CAF50;");
                            break;
                        case 3: // Azul
                            texto.setStyle("-fx-fill: #2175f3;");
                            break;
                        case 4: // Amarelo
                            texto.setStyle("-fx-fill: #FFC107; -fx-stroke-width: 0.7");
                            break;
                        case 5: // Roxo
                            texto.setStyle("-fx-fill: #9C27B0;");
                            break;
                        case 6: // Cinza
                            texto.setStyle("-fx-fill: #4F4F4F;");
                            break;
                        case 7: // Roxo
                            texto.setStyle("-fx-fill: #5527b0;");
                            break;
                        default: // Caso o código não seja reconhecido, use a cor padrão
                            break;
                    }
                });
            }

        };
        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }


}
