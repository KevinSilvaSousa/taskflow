 package com.taskflow.model;
 package com.taskflow.TaskService;


import com.taskflow.enums.PrioridadeEnum;

/*
- Setter: modifica um atributo.
- Getter: consulta e retorna o valor de um atributo.
*/

public class Task { // Aqui se faz a classe Task, ela vai ficar todos os atibutos que uma tarefa deve ter
    private int id;
    private String nome;
    private String descricao;
    private PrioridadeEnum prioridade;
    private String status;
    private String dataCriacao;
    
    
    public Task (int id, String nome, String descricao, String status, String dataCriacao, PrioridadeEnum prioridade){
        setId(id);
        setNome(nome);
        setDescricao(descricao);
        setStatus(status);
        setDataCriacao(dataCriacao);
        setPrioridade(prioridade);
        // Aqui tem uma Pubic de Task que de parametro recebe os atributos da task, e dentro dela criamos os Setters
    }


    // Logo abaixo os setters sao criados com sua propria logica 
    public void setNome(String nome){
        if (nome == null  || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser vazio ou conter apenas espaços");
        } else {
            this.nome = nome.trim();
        }
    }

    public void setDescricao(String descricao){
            this.descricao = descricao == null ? "" : descricao;
            // operador ternario. Ele e um if/else, porem mais  facil de compreender e mais facil de se manter
    }



    public void setStatus(String status){
        if (status == null) {
            throw new IllegalArgumentException("Inclua um status!");
        } else {
            this.status = status;
        }
    }


    
    public void setDataCriacao(String dataCriacao){
        if (dataCriacao == null) {
            throw new IllegalArgumentException("Inclua a data de criação");
        } else {
            this.dataCriacao = dataCriacao;
        }
    }

        
    public void setPrioridade(PrioridadeEnum prioridade){
        if (prioridade == null) {
            throw new IllegalArgumentException("Defina uma prioridade!");
        } else {
            this.prioridade = prioridade;
        }
    }

    public void setId(int id){
        this.id = id;
    }
    
    
    // os Getters para criar eles é so deixar public e como se fosse criar uma função nova.
    // Todos eles retornam e tem um 'this'
    public String getNome(){
        return this.nome;
    }
    
    
    public PrioridadeEnum getPrioridade(){
        return this.prioridade;
    }
    
    
    
    public String getDescricao(){
        return this.descricao;
    }
    
    
    public String getStatus(){
        return this.status;
    }
    
    
    public String getDataCriacao(){
        return this.dataCriacao;
    }


        public int getId(){
            return this.id;
        }

}