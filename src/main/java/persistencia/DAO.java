/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import jakarta.persistence.EntityManager;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import persistencia.ListaHistoria;

/**
 *
 * @author bela_
 */
public class DAO {
    
    public Usuario validarUsuario(Usuario perfilUsuario){
          
        EntityManager em = JPAUtil.getEntityManager();
        String jql = "SELECT u FROM Usuarios u WHERE u.usuario = :usuario AND u.senha = :senha";
        
        List<Usuario> resultado = em.createQuery(jql, Usuario.class)
                .setParameter("nomeDeUsuario", perfilUsuario.getNomeDeUsuario())
                .setParameter("senha", perfilUsuario.getSenha())
                .getResultList();
        
        if (resultado.isEmpty()){
            return null;
        }
        
        return resultado.get(0);
        
      }
    
    
    public List<ListaHistoria> atualizarTabela(String filtro){
        
        EntityManager em = JPAUtil.getEntityManager();
          
        String select = "SELECT l FROM ListaHistoria l WHERE l.nomeObra LIKE :nomeObra";

        List<ListaHistoria> historias = em.createQuery(select, ListaHistoria.class)
                .setParameter("nomeObra", "%" + filtro + "%")
                .getResultList();
        
        return historias;
    }
             
}