/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.model;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author mjescalante
 */
@Entity
@Table(name = "tramohorario")
@NamedQueries({
    @NamedQuery(name = "Tramohorario.findAll", query = "SELECT t FROM Tramohorario t"),
    @NamedQuery(name = "Tramohorario.findById", query = "SELECT t FROM Tramohorario t WHERE t.id = :id"),
    @NamedQuery(name = "Tramohorario.findByNombre", query = "SELECT t FROM Tramohorario t WHERE t.nombre = :nombre"),
    @NamedQuery(name = "Tramohorario.findByHoraIni", query = "SELECT t FROM Tramohorario t WHERE t.horaIni = :horaIni"),
    @NamedQuery(name = "Tramohorario.findByHoraFin", query = "SELECT t FROM Tramohorario t WHERE t.horaFin = :horaFin")})
public class Tramohorario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 50)
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "horaIni")
    @Temporal(TemporalType.TIME)
    private Date horaIni;
    @Column(name = "horaFin")
    @Temporal(TemporalType.TIME)
    private Date horaFin;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idTramo")
    private Collection<Horario> horarioCollection;
    @OneToMany(mappedBy = "idTramo")
    private Collection<Reservaaula> reservaaulaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idTramo")
    private Collection<Reservacarrosportatiles> reservacarrosportatilesCollection;
    @OneToMany(mappedBy = "idTramo")
    private Collection<Aulaocupada> aulaocupadaCollection;
    @OneToMany(mappedBy = "idtramo")
    private Collection<Llamadasrealizadascasa> llamadasrealizadascasaCollection;

    public Tramohorario() {
    }

    public Tramohorario(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getHoraIni() {
        return horaIni;
    }

    public void setHoraIni(Date horaIni) {
        this.horaIni = horaIni;
    }

    public Date getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Date horaFin) {
        this.horaFin = horaFin;
    }

    public Collection<Horario> getHorarioCollection() {
        return horarioCollection;
    }

    public void setHorarioCollection(Collection<Horario> horarioCollection) {
        this.horarioCollection = horarioCollection;
    }

    public Collection<Reservaaula> getReservaaulaCollection() {
        return reservaaulaCollection;
    }

    public void setReservaaulaCollection(Collection<Reservaaula> reservaaulaCollection) {
        this.reservaaulaCollection = reservaaulaCollection;
    }

    public Collection<Reservacarrosportatiles> getReservacarrosportatilesCollection() {
        return reservacarrosportatilesCollection;
    }

    public void setReservacarrosportatilesCollection(Collection<Reservacarrosportatiles> reservacarrosportatilesCollection) {
        this.reservacarrosportatilesCollection = reservacarrosportatilesCollection;
    }

    public Collection<Aulaocupada> getAulaocupadaCollection() {
        return aulaocupadaCollection;
    }

    public void setAulaocupadaCollection(Collection<Aulaocupada> aulaocupadaCollection) {
        this.aulaocupadaCollection = aulaocupadaCollection;
    }

    public Collection<Llamadasrealizadascasa> getLlamadasrealizadascasaCollection() {
        return llamadasrealizadascasaCollection;
    }

    public void setLlamadasrealizadascasaCollection(Collection<Llamadasrealizadascasa> llamadasrealizadascasaCollection) {
        this.llamadasrealizadascasaCollection = llamadasrealizadascasaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Tramohorario)) {
            return false;
        }
        Tramohorario other = (Tramohorario) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Tramohorario[ id=" + id + " ]";
    }
    
}
