
package com.taskflow;

import com.taskflow.model.Task;
import com.taskflow.enums.PrioridadeEnum;
import com.taskflow.service.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<Task> tarefas = new ArrayList<>(); //cria uma lista dinâmica capaz de armazenar objetos da classe Task
        // primeiro fazemos a estrutura 'ArrayList' e o tipo dela que é <Task>, por fim criamos a variavel task
        // o new solicita a criação de um novo objeto
        // E na frente colocamos o ArrayList que e uma instancia de uma nova lista
        // O operador diamante <> serve para evitar que você precise escrever o tipo de dado duas vezes. Senao eu teria que escrever Task novamente

        Scanner scanner = new Scanner(System.in);
        int opcao = -1; // Aqui começa com esse valor, pois as opções sao positivas e precisa atualizar por conta do For

        // o do-while no projeto porque precisava garantir que o user tivesse pelo menos uma oportunidade de informar a prioridade da tarefa, 
        // repetindo a solicitação caso digite um valor inválido.
        do {
            // Painel
            System.out.println("=========================================================================");
            System.out.println("BEM VINDO AO TASKFLOW");
            System.out.println("O gerenciador de Tarefas desenvolvido totalmente em Java!");
            System.out.println("==========================================================================");

            System.out.println("Escolha o que fazer no gerenciador de tarefas!");
            
            System.out.println("1 - Cadastrar Tarefa");
            System.out.println("2 - Listar Tarefas");
            System.out.println("3 - Excluir tarefa");
            System.out.println("4 - Sair");
            
            opcao = scanner.nextInt(); // Usa isso para que o usuario digite a opção do painel
            scanner.nextLine(); //Aqui ele le, e joga na condicional
            
            
            if (opcao == 1) { 

                    // Declara duas variaveis que se usa dentro da condicional, pois so vai ser utilizada aqui.
                    boolean resultadoValidacao = false; // existe para controlar se a prioridade informada pelo usuário foi validada corretamente.
                    // Começa com false porque, naquele momento, o user ainda não informou uma prioridade válida. 
                    PrioridadeEnum prioridadeEnum = null; // Essa e uma variavel que recebe o Enum


                        System.out.println("Digite o nome da tarefa: ");
                        String nome = scanner.nextLine();

                        System.out.println("Escreva uma descrição para sua tarefa: ");
                        String descricao = scanner.nextLine();

                        System.out.println("Qual é o status dessa tarefa: ");
                        String status = scanner.nextLine();

                        System.out.println("DATA DE CRIAÇÃO: ");
                        String data = scanner.nextLine();

                        resultadoValidacao = false; // toda vez que a validação for invalida, ele repete ate ser valida
 
                        do{ // o bloco do ele vai ser sempre executado mesmo se o resultado independente da condição
                            System.out.println("Qual a prioridade da tarefa: ");
                            String entrada = scanner.nextLine();

                            try {
                                prioridadeEnum = PrioridadeEnum.valueOf(entrada.toUpperCase());
                                resultadoValidacao = true; //Aqui informamos ao programa a validação bem sucedida
                           

                        } catch (IllegalArgumentException e) {//IllegalArgumentException é uma exceção lançada quando um argumento recebido por um método é inválido. 
                            System.out.println("Prioridade inválida! Tente novamente.");
                            //Catch permite ver como o programa vai reagir
                        }

                    } while (!resultadoValidacao); // A exclamação indica o inverso de cada validação, ou seja, true = false(vice e versa)
        
                    
                    Task task = new Task(nome, descricao, status, data, prioridadeEnum);
                    
                    tarefas.add(task);
                
                // recupera os atributos de um objeto Task e armazena seus valores em variáveis locais dentro do Main.java
                // Esses gets sao imports do Model
                String mainTaskNome = task.getNome();
                String mainTaskDescricao = task.getDescricao();
                String mainTaskStatus = task.getStatus();
                String mainTaskData = task.getDataCriacao();
                PrioridadeEnum mainTaskPrioridade = task.getPrioridade();

                    System.out.println(
                        "Nome: " + mainTaskNome +
                        "\nDescrição: " + mainTaskDescricao +
                        "\nStatus: " + mainTaskStatus +
                        "\nData: " + mainTaskData +
                        "\nPrioridade: " + mainTaskPrioridade
                    );


            } else if (opcao == 2) {

                /*
                0. Verifica se existe tarefas na lista
                1. Verificar se existem tarefas cadastradas.
                2. Percorrer o ArrayList<Task>.
                3. Recuperar os dados de cada objeto.
                4. Exibir as informações de cada tarefa.
                */

                if (tarefas.isEmpty()) {
                    System.out.println("Nenhuma tarefa encontrada!!");
                }else {
                    // O nome desse tipo de for é: for-each
                    // Sua finalidade é percorrer uma coleção de elementos, acessando cada elemento individualmente

                    /*
                    - for: inicia uma estrutura de repetição.
                    - Task: informa o tipo de elemento que será percorrido.
                    - tarefa: variável que recebe cada elemento da lista durante a repetição.
                    - :: significa, nesse contexto, "em".
                    - tarefas: é a coleção que queremos percorrer.
                    */
                    for (Task tarefa: tarefas) {

                        String mainTaskNome = tarefa.getNome();
                        String mainTaskDescricao = tarefa.getDescricao();
                        String mainTaskStatus = tarefa.getStatus();
                        String mainTaskData = tarefa.getDataCriacao();
                        PrioridadeEnum mainTaskPrioridade = tarefa.getPrioridade(); 

                        System.out.println(
                            "Nome: " + mainTaskNome +
                            "\nDescrição: " + mainTaskDescricao +
                            "\nStatus: " + mainTaskStatus +
                            "\nData: " + mainTaskData +
                            "\nPrioridade: " + mainTaskPrioridade
                        );
                        System.out.println("======================================================================");
                    }
                }

            } else if (opcao == 3) {


            } else {
                System.out.println("Numero digitado invalido");
            }

        } while (opcao != 3);

        scanner.close(); // Aqui fecha o Scanner
    }
}
