
package com.taskflow;

import com.taskflow.model.Task;
import com.taskflow.enums.PrioridadeEnum;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<Task> tarefas = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        boolean resultadoValidacao = false;

        PrioridadeEnum prioridadeEnum;

        do {
            System.out.println("=========================================================================");
            System.out.println("BEM VINDO AO TASKFLOW");
            System.out.println("O gerenciador de Tarefas desenvolvido totalmente em Java!");
            System.out.println("==========================================================================");

            System.out.println("Escolha o que fazer no gerenciador de tarefas!");

            System.out.println("1 - Cadastrar Tarefa");
            System.out.println("2 - Listar Tarefas");
            System.out.println("3 - Sair Tarefa");

            opcao = scanner.nextInt();
            scanner.nextLine();

                if (opcao == 1) {
                        System.out.println("Digite o nome da tarefa: ");
                        String nome = scanner.nextLine();

                        System.out.println("Escreva uma descrição para sua tarefa: ");
                        String descricao = scanner.nextLine();

                        System.out.println("Qual é o status dessa tarefa: ");
                        String status = scanner.nextLine();

                        System.out.println("DATA DE CRIAÇÃO: ");
                        String data = scanner.nextLine();

                        do{
                            System.out.println("Qual a prioridade da tarefa: ");
                            String entrada = scanner.nextLine();

                            try {
                                prioridadeEnum = PrioridadeEnum.valueOf(entrada);
                                resultadoValidacao = true;

                        } catch (IllegalArgumentException e) {
                            System.out.println("Prioridade inválida! Tente novamente.");
                        }

                    } while (!resultadoValidacao);
        

                Task task = new Task(nome, descricao, status, data, prioridadeEnum);

                String mainTaskNome = task.getNome();
                String mainTaskDescricao = task.getDescricao();
                String mainTaskStatus = task.getStatus();
                String mainTaskData = task.getDataCriacao();
                PrioridadeEnum mainTaskPrioridade = task.getPrioridade();

                System.out.println("Nome: " + mainTaskNome +
                        "Descrição: " + mainTaskDescricao +
                        "Status: " + mainTaskStatus +
                        "Data: " + mainTaskData +
                        "Prioridade: " + mainTaskPrioridade);

                tarefas.add(task);

            } else if (opcao == 2) {
                for (int i = 0; i < tarefas.size(); i++) {
                    System.out.println("[ ] - " + tarefas.get(i));

                    String mainTaskNome = tarefas.get(i).getNome();
                    String mainTaskDescricao = tarefas.get(i).getDescricao();
                    String mainTaskStatus = tarefas.get(i).getStatus();
                    String mainTaskData = tarefas.get(i).getDataCriacao();

                    System.out.println("Nome: " + mainTaskNome +
                            "Descrição: " + mainTaskDescricao +
                            "Status: " + mainTaskStatus +
                            "Data: " + mainTaskData);
                }

            } else if (opcao == 3) {
                System.out.println("Encerrando");
                break;

            } else {
                System.out.println("Numero digitado invalido");
            }

        } while (opcao != 3);

        scanner.close();
    }
}
