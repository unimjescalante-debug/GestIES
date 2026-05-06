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
import es.app.gesties.model.Convenio;
import es.app.gesties.model.Profesor;
import es.app.gesties.model.Seguimientopracticas;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class SeguimientopracticasJpaController implements Serializable {

    public SeguimientopracticasJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Seguimientopracticas seguimientopracticas) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Convenio idConvenio = seguimientopracticas.getIdConvenio();
            if (idConvenio != null) {
                idConvenio = em.getReference(idConvenio.getClass(), idConvenio.getId());
                seguimientopracticas.setIdConvenio(idConvenio);
            }
            Profesor idProfe = seguimientopracticas.getIdProfe();
            if (idProfe != null) {
                idProfe = em.getReference(idProfe.getClass(), idProfe.getId());
                seguimientopracticas.setIdProfe(idProfe);
            }
            em.persist(seguimientopracticas);
            if (idConvenio != null) {
                idConvenio.getSeguimientopracticasCollection().add(seguimientopracticas);
                idConvenio = em.merge(idConvenio);
            }
            if (idProfe != null) {
                idProfe.getSeguimientopracticasCollection().add(seguimientopracticas);
                idProfe = em.merge(idProfe);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Seguimientopracticas seguimientopracticas) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Seguimientopracticas persistentSeguimientopracticas = em.find(Seguimientopracticas.class, seguimientopracticas.getId());
            Convenio idConvenioOld = persistentSeguimientopracticas.getIdConvenio();
            Convenio idConvenioNew = seguimientopracticas.getIdConvenio();
            Profesor idProfeOld = persistentSeguimientopracticas.getIdProfe();
            Profesor idProfeNew = seguimientopracticas.getIdProfe();
            if (idConvenioNew != null) {
                idConvenioNew = em.getReference(idConvenioNew.getClass(), idConvenioNew.getId());
                seguimientopracticas.setIdConvenio(idConvenioNew);
            }
            if (idProfeNew != null) {
                idProfeNew = em.getReference(idProfeNew.getClass(), idProfeNew.getId());
                seguimientopracticas.setIdProfe(idProfeNew);
            }
            seguimientopracticas = em.merge(seguimientopracticas);
            if (idConvenioOld != null && !idConvenioOld.equals(idConvenioNew)) {
                idConvenioOld.getSeguimientopracticasCollection().remove(seguimientopracticas);
                idConvenioOld = em.merge(idConvenioOld);
            }
            if (idConvenioNew != null && !idConvenioNew.equals(idConvenioOld)) {
                idConvenioNew.getSeguimientopracticasCollection().add(seguimientopracticas);
                idConvenioNew = em.merge(idConvenioNew);
            }
            if (idProfeOld != null && !idProfeOld.equals(idProfeNew)) {
                idProfeOld.getSeguimientopracticasCollection().remove(seguimientopracticas);
                idProfeOld = em.merge(idProfeOld);
            }
            if (idProfeNew != null && !idProfeNew.equals(idProfeOld)) {
                idProfeNew.getSeguimientopracticasCollection().add(seguimientopracticas);
                idProfeNew = em.merge(idProfeNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = seguimientopracticas.getId();
                if (findSeguimientopracticas(id) == null) {
                    throw new NonexistentEntityException("The seguimientopracticas with id " + id + " no longer exists.");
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
            Seguimientopracticas seguimientopracticas;
            try {
                seguimientopracticas = em.getReference(Seguimientopracticas.class, id);
                seguimientopracticas.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The seguimientopracticas with id " + id + " no longer exists.", enfe);
            }
            Convenio idConvenio = seguimientopracticas.getIdConvenio();
            if (idConvenio != null) {
                idConvenio.getSeguimientopracticasCollection().remove(seguimientopracticas);
                idConvenio = em.merge(idConvenio);
            }
            Profesor idProfe = seguimientopracticas.getIdProfe();
            if (idProfe != null) {
                idProfe.getSeguimientopracticasCollection().remove(seguimientopracticas);
                idProfe = em.merge(idProfe);
            }
            em.remove(seguimientopracticas);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Seguimientopracticas> findSeguimientopracticasEntities() {
        return findSeguimientopracticasEntities(true, -1, -1);
    }

    public List<Seguimientopracticas> findSeguimientopracticasEntities(int maxResults, int firstResult) {
        return findSeguimientopracticasEntities(false, maxResults, firstResult);
    }

    private List<Seguimientopracticas> findSeguimientopracticasEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Seguimientopracticas.class));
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

    public Seguimientopracticas findSeguimientopracticas(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Seguimientopracticas.class, id);
        } finally {
            em.close();
        }
    }

    public int getSeguimientopracticasCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Seguimientopracticas> rt = cq.from(Seguimientopracticas.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
