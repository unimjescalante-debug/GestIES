/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.model;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author mjescalante
 */
@Entity
@Table(name = "llamadasrealizadascasa")
@NamedQueries({
    @NamedQuery(name = "Llamadasrealizadascasa.findAll", query = "SELECT l FROM Llamadasrealizadascasa l"),
    @NamedQuery(name = "Llamadasrealizadascasa.findById", query = "SELECT l FROM Llamadasrealizadascasa l WHERE l.id = :id"),
    @NamedQuery(name = "Llamadasrealizadascasa.findByFecha", query = "SELECT l FROM Llamadasrealizadascasa l WHERE l.fecha = :fecha")})
public class Llamadasrealizadascasa implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @JoinColumn(name = "idAlumno", referencedColumnName = "id")
    @ManyToOne
    private Alumno idAlumno;
    @JoinColumn(name = "idProfe", referencedColumnName = "id")
    @ManyToOne
    private Profesor idProfe;
    @JoinColumn(name = "idtramo", referencedColumnName = "id")
    @ManyToOne
    private Tramohorario idtramo;

    public Llamadasrealizadascasa() {
    }

    public Llamadasrealizadascasa(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Alumno getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(Alumno idAlumno) {
        this.idAlumno = idAlumno;
    }

    public Profesor getIdProfe() {
        return idProfe;
    }

    public void setIdProfe(Profesor idProfe) {
        this.idProfe = idProfe;
    }

    public Tramohorario getIdtramo() {
        return idtramo;
    }

    public void setIdtramo(Tramohorario idtramo) {
        this.idtramo = idtramo;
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
        if (!(object instanceof Llamadasrealizadascasa)) {
            return false;
        }
        Llamadasrealizadascasa other = (Llamadasrealizadascasa) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Llamadasrealizadascasa[ id=" + id + " ]";
    }
    
}
