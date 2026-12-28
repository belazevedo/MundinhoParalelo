/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

/**
 *
 * @author bela_
 */


public class Usuario {
    
    private int idUsuario, idade;
    private String nomeDeUsuario, senha, tipoDeUsuario, origem, email;
    
    /**
     * Getters e Setters
     * @return 
     */
    
    public int getId(){
        return idUsuario;
    }
    
    public int getIdade(){
        return idade;
    }
    
    public String getNomeDeUsuario(){
        return nomeDeUsuario;
    }
    
    public String getSenha(){
        return senha;
    }
    
    public String getTipoDeUsuario(){
        return tipoDeUsuario;
    }
    
    public String getOrigem(){
        return origem;
    }
    
    public String getEmail(){
        return email;
    }
    
    
    public void setId(int idUsuario){
        this.idUsuario = idUsuario;
    }
    
    public void setIdade(int idade){
        this.idade = idade;
    }
    
    public void setUsuario(String nomeDeUsuario){
        this.nomeDeUsuario = nomeDeUsuario;
    }
    
    public void setSenha(String senha){
        this.senha = senha;
    }
    
    public void setTipoDeUsuario(String tipoDeUsuario){
        this.tipoDeUsuario = tipoDeUsuario;
    }
    
    public void setOrigem(String origem){
        this.origem = origem;
    }
            
    public void setEmail(String email){
        this.email = email;
    }
}

