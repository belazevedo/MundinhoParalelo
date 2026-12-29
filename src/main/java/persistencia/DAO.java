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
        String jql = "SELECT u FROM Usuario u WHERE u.nomeDeUsuario = :nomeDeUsuario AND u.senha = :senha";
        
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
    
    public List<Object[]> atualizarTabelaPerfil(int idUsuario, String filtro) {

        EntityManager em = JPAUtil.getEntityManager();

        String select = "SELECT h, c.comentario FROM ListaInterseccao l "
                + "JOIN ListaHistoria h ON h.idHistoria = l.idHistoria "
                + "LEFT JOIN Comentarios c ON c.historia = h AND c.usuario.idUsuario = l.idUsuario "
                + "WHERE l.idUsuario = :idUsuario "
                + "AND h.nomeObra LIKE :nomeObra";

        List<Object[]> resultados = em.createQuery(select, Object[].class)
                .setParameter("idUsuario", idUsuario)
                .setParameter("nomeObra", "%" + filtro + "%")
                .getResultList();

        em.close();

        return resultados;
}
    
    public void adicionarHistoria(int idUsuario, int idHistoria, int idCategoria){
        
        EntityManager em = JPAUtil.getEntityManager();
           
        try {
            em.getTransaction().begin();

            ListaInterseccao lista = new ListaInterseccao();

            lista.setIdUsuario(idUsuario);
            lista.setIdHistoria(idHistoria);
            lista.setIdCategoria(idCategoria);

            em.persist(lista);

            em.getTransaction().commit();

        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;

        } finally {
            em.close();
           }  
    }
    
    public void adicionarComentario(int idUsuario, int idHistoria, String comentario) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();

            Comentarios novoComentario = new Comentarios();
            novoComentario.setComentario(comentario);

            Usuario usuario = em.find(Usuario.class, idUsuario);
            ListaHistoria historia = em.find(ListaHistoria.class, idHistoria);

            novoComentario.setUsuario(usuario);
            novoComentario.setHistoria(historia);

            em.persist(novoComentario);

            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
    
    public void novoUsuario(String nomeDeUsuario, String email, String senha, int idade, String origem, String tipoDeUsuario){
        
        EntityManager em = JPAUtil.getEntityManager();
           
        try {
            em.getTransaction().begin();

            Usuario novoUsuario = new Usuario();

            novoUsuario.setNomeDeUsuario(nomeDeUsuario);
            novoUsuario.setEmail(email);
            novoUsuario.setSenha(senha);
            novoUsuario.setIdade(idade);
            novoUsuario.setOrigem(origem);
            novoUsuario.setTipoDeUsuario(tipoDeUsuario);

            em.persist(novoUsuario);

            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;

        } finally {
            em.close();
           }  
    }
    
     public void cadastrarHistoria(String nomeObra, TipoCategoria tipo, String autor, String nacionalidade, String classificacaoIndicativa){
        
        EntityManager em = JPAUtil.getEntityManager();
           
        try {
            em.getTransaction().begin();

            ListaHistoria novaHistoria = new ListaHistoria();

            novaHistoria.setNomeObra(nomeObra);
            novaHistoria.setTipo(tipo);
            novaHistoria.setAutor(autor);
            novaHistoria.setNacionalidade(nacionalidade);
            novaHistoria.setClassificacaoIndicativa(classificacaoIndicativa);

            em.persist(novaHistoria);

            em.getTransaction().commit();

        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;

        } finally {
            em.close();
           }  
    }
     
     public List<TipoCategoria> listarTipos() {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            String select = "SELECT t FROM TipoCategoria t";

            return em.createQuery(select, TipoCategoria.class)
                    .getResultList();

        } finally {
            em.close();
        }
    }
     
    public TipoCategoria buscarTipoPorNome(String nomeTipo) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                "SELECT t FROM TipoCategoria t WHERE t.nomeTipo = :nome", TipoCategoria.class)
                .setParameter("nome", nomeTipo)
                .getSingleResult();
        } finally {
            em.close();
        }
    }
    
             
}