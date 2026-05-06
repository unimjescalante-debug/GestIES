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
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author mjescalante
 */
@Entity
@Table(name = "subgrupos")
@NamedQueries({
    @NamedQuery(name = "Subgrupos.findAll", query = "SELECT s FROM Subgrupos s"),
    @NamedQuery(name = "Subgrupos.findById", query = "SELECT s FROM Subgrupos s WHERE s.id = :id"),
    @NamedQuery(name = "Subgrupos.findByNombre", query = "SELECT s FROM Subgrupos s WHERE s.nombre = :nombre"),
    @NamedQuery(name = "Subgrupos.findByAbreviatura", query = "SELECT s FROM Subgrupos s WHERE s.abreviatura = :abreviatura")})
public class Subgrupos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 50)
    @Column(name = "nombre")
    private String nombre;
    @Size(max = 50)
    @Column(name = "abreviatura")
    private String abreviatura;
    @JoinColumn(name = "idGrupo", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Grupo idGrupo;
    @OneToMany(mappedBy = "idSubgrupo")
    private Collection<Horario> horarioCollection;
    @OneToMany(mappedBy = "idSubgrupo")
    private Collection<Alumno> alumnoCollection;

    public Subgrupos() {
    }

    public Subgrupos(Integer id) {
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

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public Grupo getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(Grupo idGrupo) {
        this.idGrupo = idGrupo;
    }

    public Collection<Horario> getHorarioCollection() {
        return horarioCollection;
    }

    public void setHorarioCollection(Collection<Horario> horarioCollection) {
        this.horarioCollection = horarioCollection;
    }

    public Collection<Alumno> getAlumnoCollection() {
        return alumnoCollection;
    }

    public void setAlumnoCollection(Collection<Alumno> alumnoCollection) {
        this.alumnoCollection = alumnoCollection;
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
        if (!(object instanceof Subgrupos)) {
            return false;
        }
        Subgrupos other = (Subgrupos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Subgrupos[ id=" + id + " ]";
    }
    
}
