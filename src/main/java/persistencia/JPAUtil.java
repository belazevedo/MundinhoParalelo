/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

/**
 *
 * @author bela_
 */

 import jakarta.persistence.EntityManager;
 import jakarta.persistence.EntityManagerFactory;
 import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;
  
/**
 * Classe para configuração do EntityManager e EntityManagerFactory para uso em outras classes.
 */
  public class JPAUtil {
    //constante para centralizar o nome da unidade de persistência
    // se o nome mudar, precisaremos alterar em um só lugar
    private static final String PERSISTENCE_UNIT = "MUNDO-PU";
    
    private static EntityManager em;
    private static EntityManagerFactory fabrica;
    
    //cria a entidade se estiver nula e a retorna
    public static EntityManager getEntityManager(){
        if(fabrica == null || !fabrica.isOpen()){
            Map<String, String> propriedades = new HashMap<>();
            propriedades.put("jakarta.persistence.jdbc.user", System.getenv("DB_USER"));
            propriedades.put("jakarta.persistence.jdbc.password", System.getenv("DB_PASSWORD"));
            
            fabrica = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT, propriedades);
        }
        
        if(em == null || !em.isOpen()) //cria se em nulo ou se o entity manager foi fechado
            em = fabrica.createEntityManager();

        return em;
    }
    
    //fecha o EntityManager e o factory
    public static void closeEntityManager(){
        if(em != null && em.isOpen()){
            em.close();
            
        if(fabrica != null && fabrica.isOpen())
            fabrica.close();
        }
    }
}