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
@Table(name = "reservacarrosportatiles")
@NamedQueries({
    @NamedQuery(name = "Reservacarrosportatiles.findAll", query = "SELECT r FROM Reservacarrosportatiles r"),
    @NamedQuery(name = "Reservacarrosportatiles.findById", query = "SELECT r FROM Reservacarrosportatiles r WHERE r.id = :id"),
    @NamedQuery(name = "Reservacarrosportatiles.findByFecha", query = "SELECT r FROM Reservacarrosportatiles r WHERE r.fecha = :fecha"),
    @NamedQuery(name = "Reservacarrosportatiles.findByUbicacion", query = "SELECT r FROM Reservacarrosportatiles r WHERE r.ubicacion = :ubicacion"),
    @NamedQuery(name = "Reservacarrosportatiles.findByTipoCarro", query = "SELECT r FROM Reservacarrosportatiles r WHERE r.tipoCarro = :tipoCarro"),
    @NamedQuery(name = "Reservacarrosportatiles.findByObservaciones", query = "SELECT r FROM Reservacarrosportatiles r WHERE r.observaciones = :observaciones"),
    @NamedQuery(name = "Reservacarrosportatiles.findByLiberaReserva", query = "SELECT r FROM Reservacarrosportatiles r WHERE r.liberaReserva = :liberaReserva"),
    @NamedQuery(name = "Reservacarrosportatiles.findByEnviadaComunicacion", query = "SELECT r FROM Reservacarrosportatiles r WHERE r.enviadaComunicacion = :enviadaComunicacion")})
public class Reservacarrosportatiles implements Serializable {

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
    @Size(min = 1, max = 50)
    @Column(name = "ubicacion")
    private String ubicacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "tipoCarro")
    private String tipoCarro;
    @Size(max = 50)
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "liberaReserva")
    private Integer liberaReserva;
    @Column(name = "enviadaComunicacion")
    private Integer enviadaComunicacion;
    @JoinColumn(name = "idProfe", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Profesor idProfe;
    @JoinColumn(name = "idTramo", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Tramohorario idTramo;

    public Reservacarrosportatiles() {
    }

    public Reservacarrosportatiles(Integer id) {
        this.id = id;
    }

    public Reservacarrosportatiles(Integer id, Date fecha, String ubicacion, String tipoCarro) {
        this.id = id;
        this.fecha = fecha;
        this.ubicacion = ubicacion;
        this.tipoCarro = tipoCarro;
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

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getTipoCarro() {
        return tipoCarro;
    }

    public void setTipoCarro(String tipoCarro) {
        this.tipoCarro = tipoCarro;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Integer getLiberaReserva() {
        return liberaReserva;
    }

    public void setLiberaReserva(Integer liberaReserva) {
        this.liberaReserva = liberaReserva;
    }

    public Integer getEnviadaComunicacion() {
        return enviadaComunicacion;
    }

    public void setEnviadaComunicacion(Integer enviadaComunicacion) {
        this.enviadaComunicacion = enviadaComunicacion;
    }

    public Profesor getIdProfe() {
        return idProfe;
    }

    public void setIdProfe(Profesor idProfe) {
        this.idProfe = idProfe;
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
        if (!(object instanceof Reservacarrosportatiles)) {
            return false;
        }
        Reservacarrosportatiles other = (Reservacarrosportatiles) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "es.app.gesties.model.Reservacarrosportatiles[ id=" + id + " ]";
    }
    
}
