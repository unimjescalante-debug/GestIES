/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.controller;

import es.app.gesties.controller.exceptions.NonexistentEntityException;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import es.app.gesties.model.Profesor;
import es.app.gesties.model.Reservacarrosportatiles;
import es.app.gesties.model.Tramohorario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class ReservacarrosportatilesJpaController implements Serializable {

    public ReservacarrosportatilesJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Reservacarrosportatiles reservacarrosportatiles) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Profesor idProfe = reservacarrosportatiles.getIdProfe();
            if (idProfe != null) {
                idProfe = em.getReference(idProfe.getClass(), idProfe.getId());
                reservacarrosportatiles.setIdProfe(idProfe);
            }
            Tramohorario idTramo = reservacarrosportatiles.getIdTramo();
            if (idTramo != null) {
                idTramo = em.getReference(idTramo.getClass(), idTramo.getId());
                reservacarrosportatiles.setIdTramo(idTramo);
            }
            em.persist(reservacarrosportatiles);
            if (idProfe != null) {
                idProfe.getReservacarrosportatilesCollection().add(reservacarrosportatiles);
                idProfe = em.merge(idProfe);
            }
            if (idTramo != null) {
                idTramo.getReservacarrosportatilesCollection().add(reservacarrosportatiles);
                idTramo = em.merge(idTramo);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Reservacarrosportatiles reservacarrosportatiles) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Reservacarrosportatiles persistentReservacarrosportatiles = em.find(Reservacarrosportatiles.class, reservacarrosportatiles.getId());
            Profesor idProfeOld = persistentReservacarrosportatiles.getIdProfe();
            Profesor idProfeNew = reservacarrosportatiles.getIdProfe();
            Tramohorario idTramoOld = persistentReservacarrosportatiles.getIdTramo();
            Tramohorario idTramoNew = reservacarrosportatiles.getIdTramo();
            if (idProfeNew != null) {
                idProfeNew = em.getReference(idProfeNew.getClass(), idProfeNew.getId());
                reservacarrosportatiles.setIdProfe(idProfeNew);
            }
            if (idTramoNew != null) {
                idTramoNew = em.getReference(idTramoNew.getClass(), idTramoNew.getId());
                reservacarrosportatiles.setIdTramo(idTramoNew);
            }
            reservacarrosportatiles = em.merge(reservacarrosportatiles);
            if (idProfeOld != null && !idProfeOld.equals(idProfeNew)) {
                idProfeOld.getReservacarrosportatilesCollection().remove(reservacarrosportatiles);
                idProfeOld = em.merge(idProfeOld);
            }
            if (idProfeNew != null && !idProfeNew.equals(idProfeOld)) {
                idProfeNew.getReservacarrosportatilesCollection().add(reservacarrosportatiles);
                idProfeNew = em.merge(idProfeNew);
            }
            if (idTramoOld != null && !idTramoOld.equals(idTramoNew)) {
                idTramoOld.getReservacarrosportatilesCollection().remove(reservacarrosportatiles);
                idTramoOld = em.merge(idTramoOld);
            }
            if (idTramoNew != null && !idTramoNew.equals(idTramoOld)) {
                idTramoNew.getReservacarrosportatilesCollection().add(reservacarrosportatiles);
                idTramoNew = em.merge(idTramoNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = reservacarrosportatiles.getId();
                if (findReservacarrosportatiles(id) == null) {
                    throw new NonexistentEntityException("The reservacarrosportatiles with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Reservacarrosportatiles reservacarrosportatiles;
            try {
                reservacarrosportatiles = em.getReference(Reservacarrosportatiles.class, id);
                reservacarrosportatiles.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The reservacarrosportatiles with id " + id + " no longer exists.", enfe);
            }
            Profesor idProfe = reservacarrosportatiles.getIdProfe();
            if (idProfe != null) {
                idProfe.getReservacarrosportatilesCollection().remove(reservacarrosportatiles);
                idProfe = em.merge(idProfe);
            }
            Tramohorario idTramo = reservacarrosportatiles.getIdTramo();
            if (idTramo != null) {
                idTramo.getReservacarrosportatilesCollection().remove(reservacarrosportatiles);
                idTramo = em.merge(idTramo);
            }
            em.remove(reservacarrosportatiles);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Reservacarrosportatiles> findReservacarrosportatilesEntities() {
        return findReservacarrosportatilesEntities(true, -1, -1);
    }

    public List<Reservacarrosportatiles> findReservacarrosportatilesEntities(int maxResults, int firstResult) {
        return findReservacarrosportatilesEntities(false, maxResults, firstResult);
    }

    private List<Reservacarrosportatiles> findReservacarrosportatilesEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Reservacarrosportatiles.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Reservacarrosportatiles findReservacarrosportatiles(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Reservacarrosportatiles.class, id);
        } finally {
            em.close();
        }
    }

    public int getReservacarrosportatilesCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Reservacarrosportatiles> rt = cq.from(Reservacarrosportatiles.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
