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
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author mjescalante
 */
@Entity
@Table(name = "profesor")
@NamedQueries({
    @NamedQuery(name = "Profesor.findAll", query = "SELECT p FROM Profesor p"),
    @NamedQuery(name = "Profesor.findById", query = "SELECT p FROM Profesor p WHERE p.id = :id"),
    @NamedQuery(name = "Profesor.findByNombre", query = "SELECT p FROM Profesor p WHERE p.nombre = :nombre"),
    @NamedQuery(name = "Profesor.findByApellidos", query = "SELECT p FROM Profesor p WHERE p.apellidos = :apellidos"),
    @NamedQuery(name = "Profesor.findByDireccion", query = "SELECT p FROM Profesor p WHERE p.direccion = :direccion"),
    @NamedQuery(name = "Profesor.findByEmail", query = "SELECT p FROM Profesor p WHERE p.email = :email"),
    @NamedQuery(name = "Profesor.findByPassword", query = "SELECT p FROM Profesor p WHERE p.password = :password"),
    @NamedQuery(name = "Profesor.findByAbreviatura", query = "SELECT p FROM Profesor p WHERE p.abreviatura = :abreviatura")})
public class Profesor implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 50)
    @Column(name = "nombre")
    private String nombre;
    @Size(max = 150)
    @Column(name = "apellidos")
    private String apellidos;
    @Size(max = 150)
    @Column(name = "direccion")
    private String direccion;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 50)
    @Column(name = "email")
    private String email;
    @Size(max = 50)
    @Column(name = "password")
    private String password;
    @Size(max = 50)
    @Column(name = "abreviatura")
    private String abreviatura;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idProfe")
    private Collection<Horario> horarioCollection;
    @OneToMany(mappedBy = "idProfe")
    private Collection<Convenio> convenioCollection;
    @OneToMany(mappedBy = "idTutor")
    private Collection<Grupo> grupoCollection;
    @OneToMany(mappedBy = "idSustituto")
    private Collection<Profesor> profesorCollection;
    @JoinColumn(name = "idSustituto", referencedColumnName = "id")
    @ManyToOne
    private Profesor idSustituto;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idProfesor")
    private Collection<Partedisciplina> partedisciplinaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "profesor")
    private Collection<Reservaaula> reservaaulaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idProfe")
    private Collection<Reservacarrosportatiles> reservacarrosportatilesCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idProfe")
    private Collection<Seguimientopracticas> seguimientopracticasCollection;
    @OneToMany(mappedBy = "idProfe")
    private Collection<Llamadasrealizadascasa> llamadasrealizadascasaCollection;

    public Profesor() {
    }

    public Profesor(Integer id) {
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

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public Collection<Horario> getHorarioCollection() {
        return horarioCollection;
    }

    public void setHorarioCollection(Collection<Horario> horarioCollection) {
        this.horarioCollection = horarioCollection;
    }

    public Collection<Convenio> getConvenioCollection() {
        return convenioCollection;
    }

    public void setConvenioCollection(Collection<Convenio> convenioCollection) {
        this.convenioCollection = convenioCollection;
    }

    public Collection<Grupo> getGrupoCollection() {
        return grupoCollection;
    }

    public void setGrupoCollection(Collection<Grupo> grupoCollection) {
        this.grupoCollection = grupoCollection;
    }

    public Collection<Profesor> getProfesorCollection() {
        return profesorCollection;
    }

    public void setProfesorCollection(Collection<Profesor> profesorCollection) {
        this.profesorCollection = profesorCollection;
    }

    public Profesor getIdSustituto() {
        return idSustituto;
    }

    public void setIdSustituto(Profesor idSustituto) {
        this.idSustituto = idSustituto;
    }

    public Collection<Partedisciplina> getPartedisciplinaCollection() {
        return partedisciplinaCollection;
    }

    public void setPartedisciplinaCollection(Collection<Partedisciplina> partedisciplinaCollection) {
        this.partedisciplinaCollection = partedisciplinaCollection;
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

    public Collection<Seguimientopracticas> getSeguimientopracticasCollection() {
        return seguimientopracticasCollection;
    }

    public void setSeguimientopracticasCollection(Collection<Seguimientopracticas> seguimientopracticasCollection) {
        this.seguimientopracticasCollection = seguimientopracticasCollection;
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
        if (!(object instanceof Profesor)) {
            return false;
        }
        Profesor other = (Profesor) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Profesor[ id=" + id + " ]";
    }
    
}
