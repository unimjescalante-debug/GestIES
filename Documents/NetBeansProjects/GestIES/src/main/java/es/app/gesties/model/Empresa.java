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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

/**
 *
 * @author mjescalante
 */
@Entity
@Table(name = "empresa")
@NamedQueries({
    @NamedQuery(name = "Empresa.findAll", query = "SELECT e FROM Empresa e"),
    @NamedQuery(name = "Empresa.findById", query = "SELECT e FROM Empresa e WHERE e.id = :id"),
    @NamedQuery(name = "Empresa.findByRazonSocial", query = "SELECT e FROM Empresa e WHERE e.razonSocial = :razonSocial"),
    @NamedQuery(name = "Empresa.findByDireccion", query = "SELECT e FROM Empresa e WHERE e.direccion = :direccion"),
    @NamedQuery(name = "Empresa.findByCif", query = "SELECT e FROM Empresa e WHERE e.cif = :cif"),
    @NamedQuery(name = "Empresa.findByNombreResp", query = "SELECT e FROM Empresa e WHERE e.nombreResp = :nombreResp"),
    @NamedQuery(name = "Empresa.findByDniResp", query = "SELECT e FROM Empresa e WHERE e.dniResp = :dniResp"),
    @NamedQuery(name = "Empresa.findByNombreTutorL", query = "SELECT e FROM Empresa e WHERE e.nombreTutorL = :nombreTutorL"),
    @NamedQuery(name = "Empresa.findByDniTutorL", query = "SELECT e FROM Empresa e WHERE e.dniTutorL = :dniTutorL"),
    @NamedQuery(name = "Empresa.findByHorario", query = "SELECT e FROM Empresa e WHERE e.horario = :horario"),
    @NamedQuery(name = "Empresa.findByEmail", query = "SELECT e FROM Empresa e WHERE e.email = :email"),
    @NamedQuery(name = "Empresa.findByTelefono", query = "SELECT e FROM Empresa e WHERE e.telefono = :telefono")})
public class Empresa implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 50)
    @Column(name = "razonSocial")
    private String razonSocial;
    @Size(max = 50)
    @Column(name = "direccion")
    private String direccion;
    @Size(max = 9)
    @Column(name = "cif")
    private String cif;
    @Size(max = 50)
    @Column(name = "nombreResp")
    private String nombreResp;
    @Size(max = 9)
    @Column(name = "dniResp")
    private String dniResp;
    @Size(max = 50)
    @Column(name = "nombreTutorL")
    private String nombreTutorL;
    @Size(max = 9)
    @Column(name = "dniTutorL")
    private String dniTutorL;
    @Size(max = 50)
    @Column(name = "horario")
    private String horario;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 50)
    @Column(name = "email")
    private String email;
    @Size(max = 50)
    @Column(name = "telefono")
    private String telefono;

    public Empresa() {
    }

    public Empresa(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCif() {
        return cif;
    }

    public void setCif(String cif) {
        this.cif = cif;
    }

    public String getNombreResp() {
        return nombreResp;
    }

    public void setNombreResp(String nombreResp) {
        this.nombreResp = nombreResp;
    }

    public String getDniResp() {
        return dniResp;
    }

    public void setDniResp(String dniResp) {
        this.dniResp = dniResp;
    }

    public String getNombreTutorL() {
        return nombreTutorL;
    }

    public void setNombreTutorL(String nombreTutorL) {
        this.nombreTutorL = nombreTutorL;
    }

    public String getDniTutorL() {
        return dniTutorL;
    }

    public void setDniTutorL(String dniTutorL) {
        this.dniTutorL = dniTutorL;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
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
        if (!(object instanceof Empresa)) {
            return false;
        }
        Empresa other = (Empresa) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Empresa[ id=" + id + " ]";
    }
    
}
