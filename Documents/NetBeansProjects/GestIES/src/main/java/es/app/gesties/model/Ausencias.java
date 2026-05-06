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
import jakarta.persistence.Lob;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author mjescalante
 */
@Entity
@Table(name = "ausencias")
@NamedQueries({
    @NamedQuery(name = "Ausencias.findAll", query = "SELECT a FROM Ausencias a"),
    @NamedQuery(name = "Ausencias.findById", query = "SELECT a FROM Ausencias a WHERE a.id = :id"),
    @NamedQuery(name = "Ausencias.findByFecha", query = "SELECT a FROM Ausencias a WHERE a.fecha = :fecha"),
    @NamedQuery(name = "Ausencias.findByInicioAusencia", query = "SELECT a FROM Ausencias a WHERE a.inicioAusencia = :inicioAusencia"),
    @NamedQuery(name = "Ausencias.findByFinAusencia", query = "SELECT a FROM Ausencias a WHERE a.finAusencia = :finAusencia"),
    @NamedQuery(name = "Ausencias.findByIdTramo", query = "SELECT a FROM Ausencias a WHERE a.idTramo = :idTramo"),
    @NamedQuery(name = "Ausencias.findByIdProfe", query = "SELECT a FROM Ausencias a WHERE a.idProfe = :idProfe"),
    @NamedQuery(name = "Ausencias.findByMotivo", query = "SELECT a FROM Ausencias a WHERE a.motivo = :motivo")})
public class Ausencias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Basic(optional = false)
    @NotNull
    @Column(name = "inicioAusencia")
    @Temporal(TemporalType.DATE)
    private Date inicioAusencia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "finAusencia")
    @Temporal(TemporalType.DATE)
    private Date finAusencia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "idTramo")
    private int idTramo;
    @Column(name = "idProfe")
    private Integer idProfe;
    @Size(max = 1000)
    @Column(name = "motivo")
    private String motivo;
    @Lob
    @Column(name = "tareas")
    private byte[] tareas;

    public Ausencias() {
    }

    public Ausencias(Integer id) {
        this.id = id;
    }

    public Ausencias(Integer id, Date fecha, Date inicioAusencia, Date finAusencia, int idTramo) {
        this.id = id;
        this.fecha = fecha;
        this.inicioAusencia = inicioAusencia;
        this.finAusencia = finAusencia;
        this.idTramo = idTramo;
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

    public Date getInicioAusencia() {
        return inicioAusencia;
    }

    public void setInicioAusencia(Date inicioAusencia) {
        this.inicioAusencia = inicioAusencia;
    }

    public Date getFinAusencia() {
        return finAusencia;
    }

    public void setFinAusencia(Date finAusencia) {
        this.finAusencia = finAusencia;
    }

    public int getIdTramo() {
        return idTramo;
    }

    public void setIdTramo(int idTramo) {
        this.idTramo = idTramo;
    }

    public Integer getIdProfe() {
        return idProfe;
    }

    public void setIdProfe(Integer idProfe) {
        this.idProfe = idProfe;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public byte[] getTareas() {
        return tareas;
    }

    public void setTareas(byte[] tareas) {
        this.tareas = tareas;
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
        if (!(object instanceof Ausencias)) {
            return false;
        }
        Ausencias other = (Ausencias) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Ausencias[ id=" + id + " ]";
    }
    
}
