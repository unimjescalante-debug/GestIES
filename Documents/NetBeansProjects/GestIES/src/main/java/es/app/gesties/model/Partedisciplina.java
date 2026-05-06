/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.model;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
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
@Table(name = "partedisciplina")
@NamedQueries({
    @NamedQuery(name = "Partedisciplina.findAll", query = "SELECT p FROM Partedisciplina p"),
    @NamedQuery(name = "Partedisciplina.findById", query = "SELECT p FROM Partedisciplina p WHERE p.id = :id"),
    @NamedQuery(name = "Partedisciplina.findByObservaciones", query = "SELECT p FROM Partedisciplina p WHERE p.observaciones = :observaciones"),
    @NamedQuery(name = "Partedisciplina.findByFecha", query = "SELECT p FROM Partedisciplina p WHERE p.fecha = :fecha"),
    @NamedQuery(name = "Partedisciplina.findByHora", query = "SELECT p FROM Partedisciplina p WHERE p.hora = :hora"),
    @NamedQuery(name = "Partedisciplina.findByEnviadoEmail", query = "SELECT p FROM Partedisciplina p WHERE p.enviadoEmail = :enviadoEmail")})
public class Partedisciplina implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1000)
    @Column(name = "observaciones")
    private String observaciones;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Basic(optional = false)
    @NotNull
    @Column(name = "hora")
    @Temporal(TemporalType.TIME)
    private Date hora;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Column(name = "documento")
    private byte[] documento;
    @Column(name = "enviadoEmail")
    private Integer enviadoEmail;
    @ManyToMany(mappedBy = "partedisciplinaCollection")
    private Collection<Conductascontrarias> conductascontrariasCollection;
    @JoinColumn(name = "idAlumno", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Alumno idAlumno;
    @JoinColumn(name = "idGrupo", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Grupo idGrupo;
    @JoinColumn(name = "idProfesor", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Profesor idProfesor;

    public Partedisciplina() {
    }

    public Partedisciplina(Integer id) {
        this.id = id;
    }

    public Partedisciplina(Integer id, String observaciones, Date fecha, Date hora, byte[] documento) {
        this.id = id;
        this.observaciones = observaciones;
        this.fecha = fecha;
        this.hora = hora;
        this.documento = documento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getHora() {
        return hora;
    }

    public void setHora(Date hora) {
        this.hora = hora;
    }

    public byte[] getDocumento() {
        return documento;
    }

    public void setDocumento(byte[] documento) {
        this.documento = documento;
    }

    public Integer getEnviadoEmail() {
        return enviadoEmail;
    }

    public void setEnviadoEmail(Integer enviadoEmail) {
        this.enviadoEmail = enviadoEmail;
    }

    public Collection<Conductascontrarias> getConductascontrariasCollection() {
        return conductascontrariasCollection;
    }

    public void setConductascontrariasCollection(Collection<Conductascontrarias> conductascontrariasCollection) {
        this.conductascontrariasCollection = conductascontrariasCollection;
    }

    public Alumno getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(Alumno idAlumno) {
        this.idAlumno = idAlumno;
    }

    public Grupo getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(Grupo idGrupo) {
        this.idGrupo = idGrupo;
    }

    public Profesor getIdProfesor() {
        return idProfesor;
    }

    public void setIdProfesor(Profesor idProfesor) {
        this.idProfesor = idProfesor;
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
        if (!(object instanceof Partedisciplina)) {
            return false;
        }
        Partedisciplina other = (Partedisciplina) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Partedisciplina[ id=" + id + " ]";
    }
    
}
