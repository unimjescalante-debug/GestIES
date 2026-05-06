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
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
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
@Table(name = "conductascontrarias")
@NamedQueries({
    @NamedQuery(name = "Conductascontrarias.findAll", query = "SELECT c FROM Conductascontrarias c"),
    @NamedQuery(name = "Conductascontrarias.findById", query = "SELECT c FROM Conductascontrarias c WHERE c.id = :id"),
    @NamedQuery(name = "Conductascontrarias.findByDescripcion", query = "SELECT c FROM Conductascontrarias c WHERE c.descripcion = :descripcion"),
    @NamedQuery(name = "Conductascontrarias.findByLeve", query = "SELECT c FROM Conductascontrarias c WHERE c.leve = :leve")})
public class Conductascontrarias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "leve")
    private int leve;
    @JoinTable(name = "conductasparte", joinColumns = {
        @JoinColumn(name = "idConducta", referencedColumnName = "Id")}, inverseJoinColumns = {
        @JoinColumn(name = "idParte", referencedColumnName = "id")})
    @ManyToMany
    private Collection<Partedisciplina> partedisciplinaCollection;

    public Conductascontrarias() {
    }

    public Conductascontrarias(Integer id) {
        this.id = id;
    }

    public Conductascontrarias(Integer id, String descripcion, int leve) {
        this.id = id;
        this.descripcion = descripcion;
        this.leve = leve;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getLeve() {
        return leve;
    }

    public void setLeve(int leve) {
        this.leve = leve;
    }

    public Collection<Partedisciplina> getPartedisciplinaCollection() {
        return partedisciplinaCollection;
    }

    public void setPartedisciplinaCollection(Collection<Partedisciplina> partedisciplinaCollection) {
        this.partedisciplinaCollection = partedisciplinaCollection;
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
        if (!(object instanceof Conductascontrarias)) {
            return false;
        }
        Conductascontrarias other = (Conductascontrarias) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Conductascontrarias[ id=" + id + " ]";
    }
    
}
