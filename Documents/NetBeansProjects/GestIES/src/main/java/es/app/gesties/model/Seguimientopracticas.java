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
import jakarta.persistence.ManyToOne;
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
@Table(name = "seguimientopracticas")
@NamedQueries({
    @NamedQuery(name = "Seguimientopracticas.findAll", query = "SELECT s FROM Seguimientopracticas s"),
    @NamedQuery(name = "Seguimientopracticas.findById", query = "SELECT s FROM Seguimientopracticas s WHERE s.id = :id"),
    @NamedQuery(name = "Seguimientopracticas.findByFecha", query = "SELECT s FROM Seguimientopracticas s WHERE s.fecha = :fecha"),
    @NamedQuery(name = "Seguimientopracticas.findByObservaciones", query = "SELECT s FROM Seguimientopracticas s WHERE s.observaciones = :observaciones")})
public class Seguimientopracticas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 250)
    @Column(name = "observaciones")
    private String observaciones;
    @Lob
    @Column(name = "documento")
    private byte[] documento;
    @JoinColumn(name = "IdConvenio", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Convenio idConvenio;
    @JoinColumn(name = "IdProfe", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Profesor idProfe;

    public Seguimientopracticas() {
    }

    public Seguimientopracticas(Integer id) {
        this.id = id;
    }

    public Seguimientopracticas(Integer id, Date fecha, String observaciones) {
        this.id = id;
        this.fecha = fecha;
        this.observaciones = observaciones;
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

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public byte[] getDocumento() {
        return documento;
    }

    public void setDocumento(byte[] documento) {
        this.documento = documento;
    }

    public Convenio getIdConvenio() {
        return idConvenio;
    }

    public void setIdConvenio(Convenio idConvenio) {
        this.idConvenio = idConvenio;
    }

    public Profesor getIdProfe() {
        return idProfe;
    }

    public void setIdProfe(Profesor idProfe) {
        this.idProfe = idProfe;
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
        if (!(object instanceof Seguimientopracticas)) {
            return false;
        }
        Seguimientopracticas other = (Seguimientopracticas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Seguimientopracticas[ id=" + id + " ]";
    }
    
}
