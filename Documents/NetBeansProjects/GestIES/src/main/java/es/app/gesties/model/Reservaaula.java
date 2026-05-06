/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author mjescalante
 */
@Entity
@Table(name = "reservaaula")
@NamedQueries({
    @NamedQuery(name = "Reservaaula.findAll", query = "SELECT r FROM Reservaaula r"),
    @NamedQuery(name = "Reservaaula.findByIdAula", query = "SELECT r FROM Reservaaula r WHERE r.reservaaulaPK.idAula = :idAula"),
    @NamedQuery(name = "Reservaaula.findByIdProfe", query = "SELECT r FROM Reservaaula r WHERE r.reservaaulaPK.idProfe = :idProfe"),
    @NamedQuery(name = "Reservaaula.findByFecha", query = "SELECT r FROM Reservaaula r WHERE r.fecha = :fecha")})
public class Reservaaula implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected ReservaaulaPK reservaaulaPK;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @JoinColumn(name = "idAula", referencedColumnName = "id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Aula aula;
    @JoinColumn(name = "idProfe", referencedColumnName = "id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Profesor profesor;
    @JoinColumn(name = "idTramo", referencedColumnName = "id")
    @ManyToOne
    private Tramohorario idTramo;

    public Reservaaula() {
    }

    public Reservaaula(ReservaaulaPK reservaaulaPK) {
        this.reservaaulaPK = reservaaulaPK;
    }

    public Reservaaula(int idAula, int idProfe) {
        this.reservaaulaPK = new ReservaaulaPK(idAula, idProfe);
    }

    public ReservaaulaPK getReservaaulaPK() {
        return reservaaulaPK;
    }

    public void setReservaaulaPK(ReservaaulaPK reservaaulaPK) {
        this.reservaaulaPK = reservaaulaPK;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Aula getAula() {
        return aula;
    }

    public void setAula(Aula aula) {
        this.aula = aula;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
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
        hash += (reservaaulaPK != null ? reservaaulaPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Reservaaula)) {
            return false;
        }
        Reservaaula other = (Reservaaula) object;
        if ((this.reservaaulaPK == null && other.reservaaulaPK != null) || (this.reservaaulaPK != null && !this.reservaaulaPK.equals(other.reservaaulaPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Reservaaula[ reservaaulaPK=" + reservaaulaPK + " ]";
    }
    
}
