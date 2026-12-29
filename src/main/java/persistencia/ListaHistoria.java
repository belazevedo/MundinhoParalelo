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
@Table(name = "historia")
public class ListaHistoria {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idHistoria;
    private String nomeObra, autor, nacionalidade, classificacaoIndicativa;

    @ManyToOne
    @JoinColumn(name = "idTipo")
    private TipoCategoria tipo;
        
    public int getIdHistoria(){
        return idHistoria;
    }  
    
    public String getClassificacaoIndicativa(){
        return classificacaoIndicativa;
    }
    
    public String getNomeObra(){
        return nomeObra;
    }
    
    public String getAutor(){
        return autor;
    }
    
    
    public String getNacionalidade(){
        return nacionalidade;
    }
    
    public TipoCategoria getTipo(){
        return tipo;
    }
    
    public void setIdHistoria(int idHistoria){
        this.idHistoria = idHistoria;
    }   
    
    public void setClassificacaoIndicativa(String classificacaoIndicativa){
        this.classificacaoIndicativa = classificacaoIndicativa;
    }
    
    public void setNomeObra(String nomeObra){
        this.nomeObra = nomeObra;
    }
    
    public void setNacionalidade(String nacionalidade){
        this.nacionalidade = nacionalidade;
    }
    
    public void setAutor(String autor){
        this.autor = autor;
    }
    
    public void setTipo(TipoCategoria tipo){
        this.tipo = tipo;
    }
}
