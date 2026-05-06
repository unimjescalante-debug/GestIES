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
public class ReservaaulaPK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Column(name = "idAula")
    private int idAula;
    @Basic(optional = false)
    @NotNull
    @Column(name = "idProfe")
    private int idProfe;

    public ReservaaulaPK() {
    }

    public ReservaaulaPK(int idAula, int idProfe) {
        this.idAula = idAula;
        this.idProfe = idProfe;
    }

    public int getIdAula() {
        return idAula;
    }

    public void setIdAula(int idAula) {
        this.idAula = idAula;
    }

    public int getIdProfe() {
        return idProfe;
    }

    public void setIdProfe(int idProfe) {
        this.idProfe = idProfe;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) idAula;
        hash += (int) idProfe;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ReservaaulaPK)) {
            return false;
        }
        ReservaaulaPK other = (ReservaaulaPK) object;
        if (this.idAula != other.idAula) {
            return false;
        }
        if (this.idProfe != other.idProfe) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.ReservaaulaPK[ idAula=" + idAula + ", idProfe=" + idProfe + " ]";
    }
    
}
