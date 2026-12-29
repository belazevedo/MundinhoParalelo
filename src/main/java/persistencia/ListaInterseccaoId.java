/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

/**
 *
 * @author bela_
 */
import java.io.Serializable;
import java.util.Objects;

public class ListaInterseccaoId implements Serializable {

    private int idUsuario;
    private int idHistoria;

    public ListaInterseccaoId() {
    }

    public ListaInterseccaoId(int idUsuario, int idHistoria) {
        this.idUsuario = idUsuario;
        this.idHistoria = idHistoria;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        ListaInterseccaoId that = (ListaInterseccaoId) obj;

        return idUsuario == that.idUsuario
                && idHistoria == that.idHistoria;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario, idHistoria);
    }
}
