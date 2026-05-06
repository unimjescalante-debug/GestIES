/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.model;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

/**
 *
 * @author mjescalante
 */
@Embeddable
public class AulaocupadaPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Column(name = "idGrupo")
    private int idGrupo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "idAula")
    private int idAula;

    public AulaocupadaPK() {
    }

    public AulaocupadaPK(int idGrupo, int idAula) {
        this.idGrupo = idGrupo;
        this.idAula = idAula;
    }

    public int getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(int idGrupo) {
        this.idGrupo = idGrupo;
    }

    public int getIdAula() {
        return idAula;
    }

    public void setIdAula(int idAula) {
        this.idAula = idAula;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idGrupo;
        hash += (int) idAula;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AulaocupadaPK)) {
            return false;
        }
        AulaocupadaPK other = (AulaocupadaPK) object;
        if (this.idGrupo != other.idGrupo) {
            return false;
        }
        if (this.idAula != other.idAula) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.AulaocupadaPK[ idGrupo=" + idGrupo + ", idAula=" + idAula + " ]";
    }
    
}
