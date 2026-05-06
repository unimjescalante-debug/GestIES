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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author mjescalante
 */
@Entity
@Table(name = "convenio")
@NamedQueries({
    @NamedQuery(name = "Convenio.findAll", query = "SELECT c FROM Convenio c"),
    @NamedQuery(name = "Convenio.findById", query = "SELECT c FROM Convenio c WHERE c.id = :id"),
    @NamedQuery(name = "Convenio.findByNombre", query = "SELECT c FROM Convenio c WHERE c.nombre = :nombre"),
    @NamedQuery(name = "Convenio.findByFechaInicio", query = "SELECT c FROM Convenio c WHERE c.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "Convenio.findByFechaFin", query = "SELECT c FROM Convenio c WHERE c.fechaFin = :fechaFin"),
    @NamedQuery(name = "Convenio.findByTareas", query = "SELECT c FROM Convenio c WHERE c.tareas = :tareas"),
    @NamedQuery(name = "Convenio.findByObservaciones", query = "SELECT c FROM Convenio c WHERE c.observaciones = :observaciones")})
public class Convenio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fechaInicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fechaFin")
    @Temporal(TemporalType.DATE)
    private Date fechaFin;
    @Size(max = 250)
    @Column(name = "tareas")
    private String tareas;
    @Size(max = 250)
    @Column(name = "observaciones")
    private String observaciones;
    @JoinColumn(name = "idAlumno", referencedColumnName = "id")
    @ManyToOne
    private Alumno idAlumno;
    @JoinColumn(name = "idProfe", referencedColumnName = "id")
    @ManyToOne
    private Profesor idProfe;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idConvenio")
    private Collection<Seguimientopracticas> seguimientopracticasCollection;

    public Convenio() {
    }

    public Convenio(Integer id) {
        this.id = id;
    }

    public Convenio(Integer id, String nombre, Date fechaInicio, Date fechaFin) {
        this.id = id;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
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

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getTareas() {
        return tareas;
    }

    public void setTareas(String tareas) {
        this.tareas = tareas;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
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

    public Collection<Seguimientopracticas> getSeguimientopracticasCollection() {
        return seguimientopracticasCollection;
    }

    public void setSeguimientopracticasCollection(Collection<Seguimientopracticas> seguimientopracticasCollection) {
        this.seguimientopracticasCollection = seguimientopracticasCollection;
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
        if (!(object instanceof Convenio)) {
            return false;
        }
        Convenio other = (Convenio) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Convenio[ id=" + id + " ]";
    }
    
}
