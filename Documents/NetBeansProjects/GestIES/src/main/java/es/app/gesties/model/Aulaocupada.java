/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 *
 * @author mjescalante
 */
@Entity
@Table(name = "aulaocupada")
@NamedQueries({
    @NamedQuery(name = "Aulaocupada.findAll", query = "SELECT a FROM Aulaocupada a"),
    @NamedQuery(name = "Aulaocupada.findByIdGrupo", query = "SELECT a FROM Aulaocupada a WHERE a.aulaocupadaPK.idGrupo = :idGrupo"),
    @NamedQuery(name = "Aulaocupada.findByIdAula", query = "SELECT a FROM Aulaocupada a WHERE a.aulaocupadaPK.idAula = :idAula")})
public class Aulaocupada implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected AulaocupadaPK aulaocupadaPK;
    @JoinColumn(name = "idGrupo", referencedColumnName = "id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Grupo grupo;
    @JoinColumn(name = "idTramo", referencedColumnName = "id")
    @ManyToOne
    private Tramohorario idTramo;

    public Aulaocupada() {
    }

    public Aulaocupada(AulaocupadaPK aulaocupadaPK) {
        this.aulaocupadaPK = aulaocupadaPK;
    }

    public Aulaocupada(int idGrupo, int idAula) {
        this.aulaocupadaPK = new AulaocupadaPK(idGrupo, idAula);
    }

    public AulaocupadaPK getAulaocupadaPK() {
        return aulaocupadaPK;
    }

    public void setAulaocupadaPK(AulaocupadaPK aulaocupadaPK) {
        this.aulaocupadaPK = aulaocupadaPK;
    }

    public Grupo getGrupo() {
        return grupo;
    }

    public void setGrupo(Grupo grupo) {
        this.grupo = grupo;
    }

    public Tramohorario getIdTramo() {
        return idTramo;
    }

    public void setIdTramo(Tramohorario idTramo) {
        this.idTramo = idTramo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (aulaocupadaPK != null ? aulaocupadaPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Aulaocupada)) {
            return false;
        }
        Aulaocupada other = (Aulaocupada) object;
        if ((this.aulaocupadaPK == null && other.aulaocupadaPK != null) || (this.aulaocupadaPK != null && !this.aulaocupadaPK.equals(other.aulaocupadaPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Aulaocupada[ aulaocupadaPK=" + aulaocupadaPK + " ]";
    }
    
}
