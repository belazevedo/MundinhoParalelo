/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * @author bela_
 */


@Entity
@Table(name = "tipo")
public class TipoCategoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idTipo;
    private String nomeTipo;

    // getters e setters
    public int getIdTipo(){
        return idTipo;
    }
    
    public String getNomeTipo(){
        return nomeTipo;
    }
    
    public void setIdTipo(int idTipo){
        this.idTipo = idTipo;
    }
    
    public void setNomeTipo(String nomeTipo){
        this.nomeTipo = nomeTipo;
    }
    
    @Override
    public String toString() {
    return nomeTipo;
    }
     
}