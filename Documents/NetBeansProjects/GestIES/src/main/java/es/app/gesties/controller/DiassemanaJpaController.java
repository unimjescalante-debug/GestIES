/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.controller;

import es.app.gesties.controller.exceptions.NonexistentEntityException;
import es.app.gesties.model.Diassemana;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class DiassemanaJpaController implements Serializable {

    public DiassemanaJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Diassemana diassemana) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(diassemana);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Diassemana diassemana) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            diassemana = em.merge(diassemana);
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = diassemana.getId();
                if (findDiassemana(id) == null) {
                    throw new NonexistentEntityException("The diassemana with id " + id + " no longer exists.");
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
            Diassemana diassemana;
            try {
                diassemana = em.getReference(Diassemana.class, id);
                diassemana.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The diassemana with id " + id + " no longer exists.", enfe);
            }
            em.remove(diassemana);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Diassemana> findDiassemanaEntities() {
        return findDiassemanaEntities(true, -1, -1);
    }

    public List<Diassemana> findDiassemanaEntities(int maxResults, int firstResult) {
        return findDiassemanaEntities(false, maxResults, firstResult);
    }

    private List<Diassemana> findDiassemanaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Diassemana.class));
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

    public Diassemana findDiassemana(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Diassemana.class, id);
        } finally {
            em.close();
        }
    }

    public int getDiassemanaCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Diassemana> rt = cq.from(Diassemana.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
