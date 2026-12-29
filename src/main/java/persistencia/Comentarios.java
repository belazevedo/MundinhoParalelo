/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 *
 * @author bela_
 */
@Entity
@Table(name = "comentarios")
public class Comentarios {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idComentario;
    
    private String comentario;
    
    @ManyToOne
    @JoinColumn(name = "idHistoria")
    private ListaHistoria historia;
    
    @ManyToOne
    @JoinColumn(name = "idUsuario")
    private Usuario usuario;

    // getters e setters
    public int getIdComentario(){
        return idComentario;
    }
    
    public String getComentario(){
        return comentario;
    }
    
    public ListaHistoria getHistoria(){
        return historia;
    }
    
    public Usuario getUsuario(){
        return usuario;
    }
    
    
    public void setComentario(String comentario){
        this.comentario = comentario;
    }
    
    public void setIdComentario(int idComentario){
        this.idComentario = idComentario;
    }
    
    public void setHistoria(ListaHistoria historia){
        this.historia = historia;
    }
    
    public void setUsuario(Usuario usuario){
        this.usuario = usuario;
    }
        
}

