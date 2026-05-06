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
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

/**
 *
 * @author mjescalante
 */
@Entity
@Table(name = "horario")
@NamedQueries({
    @NamedQuery(name = "Horario.findAll", query = "SELECT h FROM Horario h"),
    @NamedQuery(name = "Horario.findById", query = "SELECT h FROM Horario h WHERE h.id = :id"),
    @NamedQuery(name = "Horario.findByAsignatura", query = "SELECT h FROM Horario h WHERE h.asignatura = :asignatura"),
    @NamedQuery(name = "Horario.findByDia", query = "SELECT h FROM Horario h WHERE h.dia = :dia")})
public class Horario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 50)
    @Column(name = "asignatura")
    private String asignatura;
    @Basic(optional = false)
    @NotNull
    @Column(name = "dia")
    private int dia;
    @JoinColumn(name = "idAula", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Aula idAula;
    @JoinColumn(name = "idGrupo", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Grupo idGrupo;
    @JoinColumn(name = "idProfe", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Profesor idProfe;
    @JoinColumn(name = "idSubgrupo", referencedColumnName = "id")
    @ManyToOne
    private Subgrupos idSubgrupo;
    @JoinColumn(name = "idTramo", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Tramohorario idTramo;

    public Horario() {
    }

    public Horario(Integer id) {
        this.id = id;
    }

    public Horario(Integer id, int dia) {
        this.id = id;
        this.dia = dia;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public Aula getIdAula() {
        return idAula;
    }

    public void setIdAula(Aula idAula) {
        this.idAula = idAula;
    }

    public Grupo getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(Grupo idGrupo) {
        this.idGrupo = idGrupo;
    }

    public Profesor getIdProfe() {
        return idProfe;
    }

    public void setIdProfe(Profesor idProfe) {
        this.idProfe = idProfe;
    }

    public Subgrupos getIdSubgrupo() {
        return idSubgrupo;
    }

    public void setIdSubgrupo(Subgrupos idSubgrupo) {
        this.idSubgrupo = idSubgrupo;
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
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Horario)) {
            return false;
        }
        Horario other = (Horario) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Horario[ id=" + id + " ]";
    }
    
}
