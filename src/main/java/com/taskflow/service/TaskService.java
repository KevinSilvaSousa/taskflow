package com.taskflow.service;

import java.util.ArrayList;

import com.taskflow.model.Task;

// A classe TaskService.java será responsável por gerenciar as tarefas e executar as regras de negócio do TaskFlow.



public class TaskService {
    private int nextId = 1;
    private ArrayList<Task> tasks = new ArrayList<>();


    public TaskService (){
        /*
        - public: permite que outras classes criem objetos dessa classe.
        - TaskService: possui exatamente o mesmo nome da classe.
        - (): indica que não estamos recebendo parâmetros.
        - {}: corpo do construtor.
        */

    }

    public Task addTask(Task task){
        task.setId(nextId);
        tasks.add(task);
        nextId++;
        return task;
    }
    
}