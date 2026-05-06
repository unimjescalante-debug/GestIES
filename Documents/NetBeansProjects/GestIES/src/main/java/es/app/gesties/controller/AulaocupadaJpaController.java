/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.controller;

import es.app.gesties.controller.exceptions.NonexistentEntityException;
import es.app.gesties.controller.exceptions.PreexistingEntityException;
import es.app.gesties.model.Aulaocupada;
import es.app.gesties.model.AulaocupadaPK;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import es.app.gesties.model.Grupo;
import es.app.gesties.model.Tramohorario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class AulaocupadaJpaController implements Serializable {

    public AulaocupadaJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Aulaocupada aulaocupada) throws PreexistingEntityException, Exception {
        if (aulaocupada.getAulaocupadaPK() == null) {
            aulaocupada.setAulaocupadaPK(new AulaocupadaPK());
        }
        aulaocupada.getAulaocupadaPK().setIdGrupo(aulaocupada.getGrupo().getId());
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Grupo grupo = aulaocupada.getGrupo();
            if (grupo != null) {
                grupo = em.getReference(grupo.getClass(), grupo.getId());
                aulaocupada.setGrupo(grupo);
            }
            Tramohorario idTramo = aulaocupada.getIdTramo();
            if (idTramo != null) {
                idTramo = em.getReference(idTramo.getClass(), idTramo.getId());
                aulaocupada.setIdTramo(idTramo);
            }
            em.persist(aulaocupada);
            if (grupo != null) {
                grupo.getAulaocupadaCollection().add(aulaocupada);
                grupo = em.merge(grupo);
            }
            if (idTramo != null) {
                idTramo.getAulaocupadaCollection().add(aulaocupada);
                idTramo = em.merge(idTramo);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findAulaocupada(aulaocupada.getAulaocupadaPK()) != null) {
                throw new PreexistingEntityException("Aulaocupada " + aulaocupada + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Aulaocupada aulaocupada) throws NonexistentEntityException, Exception {
        aulaocupada.getAulaocupadaPK().setIdGrupo(aulaocupada.getGrupo().getId());
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Aulaocupada persistentAulaocupada = em.find(Aulaocupada.class, aulaocupada.getAulaocupadaPK());
            Grupo grupoOld = persistentAulaocupada.getGrupo();
            Grupo grupoNew = aulaocupada.getGrupo();
            Tramohorario idTramoOld = persistentAulaocupada.getIdTramo();
            Tramohorario idTramoNew = aulaocupada.getIdTramo();
            if (grupoNew != null) {
                grupoNew = em.getReference(grupoNew.getClass(), grupoNew.getId());
                aulaocupada.setGrupo(grupoNew);
            }
            if (idTramoNew != null) {
                idTramoNew = em.getReference(idTramoNew.getClass(), idTramoNew.getId());
                aulaocupada.setIdTramo(idTramoNew);
            }
            aulaocupada = em.merge(aulaocupada);
            if (grupoOld != null && !grupoOld.equals(grupoNew)) {
                grupoOld.getAulaocupadaCollection().remove(aulaocupada);
                grupoOld = em.merge(grupoOld);
            }
            if (grupoNew != null && !grupoNew.equals(grupoOld)) {
                grupoNew.getAulaocupadaCollection().add(aulaocupada);
                grupoNew = em.merge(grupoNew);
            }
            if (idTramoOld != null && !idTramoOld.equals(idTramoNew)) {
                idTramoOld.getAulaocupadaCollection().remove(aulaocupada);
                idTramoOld = em.merge(idTramoOld);
            }
            if (idTramoNew != null && !idTramoNew.equals(idTramoOld)) {
                idTramoNew.getAulaocupadaCollection().add(aulaocupada);
                idTramoNew = em.merge(idTramoNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                AulaocupadaPK id = aulaocupada.getAulaocupadaPK();
                if (findAulaocupada(id) == null) {
                    throw new NonexistentEntityException("The aulaocupada with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(AulaocupadaPK id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Aulaocupada aulaocupada;
            try {
                aulaocupada = em.getReference(Aulaocupada.class, id);
                aulaocupada.getAulaocupadaPK();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The aulaocupada with id " + id + " no longer exists.", enfe);
            }
            Grupo grupo = aulaocupada.getGrupo();
            if (grupo != null) {
                grupo.getAulaocupadaCollection().remove(aulaocupada);
                grupo = em.merge(grupo);
            }
            Tramohorario idTramo = aulaocupada.getIdTramo();
            if (idTramo != null) {
                idTramo.getAulaocupadaCollection().remove(aulaocupada);
                idTramo = em.merge(idTramo);
            }
            em.remove(aulaocupada);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Aulaocupada> findAulaocupadaEntities() {
        return findAulaocupadaEntities(true, -1, -1);
    }

    public List<Aulaocupada> findAulaocupadaEntities(int maxResults, int firstResult) {
        return findAulaocupadaEntities(false, maxResults, firstResult);
    }

    private List<Aulaocupada> findAulaocupadaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Aulaocupada.class));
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

    public Aulaocupada findAulaocupada(AulaocupadaPK id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Aulaocupada.class, id);
        } finally {
            em.close();
        }
    }

    public int getAulaocupadaCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Aulaocupada> rt = cq.from(Aulaocupada.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
