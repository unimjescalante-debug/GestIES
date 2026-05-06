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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author mjescalante
 */
@Entity
@Table(name = "grupo")
@NamedQueries({
    @NamedQuery(name = "Grupo.findAll", query = "SELECT g FROM Grupo g"),
    @NamedQuery(name = "Grupo.findById", query = "SELECT g FROM Grupo g WHERE g.id = :id"),
    @NamedQuery(name = "Grupo.findByNombre", query = "SELECT g FROM Grupo g WHERE g.nombre = :nombre"),
    @NamedQuery(name = "Grupo.findByAbreviatura", query = "SELECT g FROM Grupo g WHERE g.abreviatura = :abreviatura")})
public class Grupo implements Serializable {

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
    @Size(max = 50)
    @Column(name = "abreviatura")
    private String abreviatura;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGrupo")
    private Collection<Subgrupos> subgruposCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGrupo")
    private Collection<Horario> horarioCollection;
    @JoinColumn(name = "idTutor", referencedColumnName = "id")
    @ManyToOne
    private Profesor idTutor;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGrupo")
    private Collection<Alumno> alumnoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idGrupo")
    private Collection<Partedisciplina> partedisciplinaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "grupo")
    private Collection<Aulaocupada> aulaocupadaCollection;

    public Grupo() {
    }

    public Grupo(Integer id) {
        this.id = id;
    }

    public Grupo(Integer id, String nombre) {
        this.id = id;
        this.nombre = nombre;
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

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public Collection<Subgrupos> getSubgruposCollection() {
        return subgruposCollection;
    }

    public void setSubgruposCollection(Collection<Subgrupos> subgruposCollection) {
        this.subgruposCollection = subgruposCollection;
    }

    public Collection<Horario> getHorarioCollection() {
        return horarioCollection;
    }

    public void setHorarioCollection(Collection<Horario> horarioCollection) {
        this.horarioCollection = horarioCollection;
    }

    public Profesor getIdTutor() {
        return idTutor;
    }

    public void setIdTutor(Profesor idTutor) {
        this.idTutor = idTutor;
    }

    public Collection<Alumno> getAlumnoCollection() {
        return alumnoCollection;
    }

    public void setAlumnoCollection(Collection<Alumno> alumnoCollection) {
        this.alumnoCollection = alumnoCollection;
    }

    public Collection<Partedisciplina> getPartedisciplinaCollection() {
        return partedisciplinaCollection;
    }

    public void setPartedisciplinaCollection(Collection<Partedisciplina> partedisciplinaCollection) {
        this.partedisciplinaCollection = partedisciplinaCollection;
    }

    public Collection<Aulaocupada> getAulaocupadaCollection() {
        return aulaocupadaCollection;
    }

    public void setAulaocupadaCollection(Collection<Aulaocupada> aulaocupadaCollection) {
        this.aulaocupadaCollection = aulaocupadaCollection;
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
        if (!(object instanceof Grupo)) {
            return false;
        }
        Grupo other = (Grupo) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Grupo[ id=" + id + " ]";
    }
    
}
