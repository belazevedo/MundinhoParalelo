/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 *
 * @author bela_
 */
@Entity
@Table(name = "lista")
@IdClass(ListaInterseccaoId.class)
public class ListaInterseccao {
    
    @Id
    private int idUsuario;
    
    @Id
    private int idHistoria;
    
    private int idCategoria;
    

    // getters e setters
    public int getIdUsuario(){
        return idUsuario;
    }
    
    public int getIdHistoria(){
        return idHistoria;
    }
    
    public int getIdCategoria(){
        return idCategoria;
    }
    
    
    public void setIdUsuario(int idUsuario){
        this.idUsuario = idUsuario;
    }
    
    public void setIdHistoria(int idHistoria){
        this.idHistoria = idHistoria;
    }
    
    public void setIdCategoria(int idCategoria){
        this.idCategoria = idCategoria;
    }
    
}
