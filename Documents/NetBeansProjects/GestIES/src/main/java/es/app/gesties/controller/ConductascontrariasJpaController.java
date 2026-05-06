/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.controller;

import es.app.gesties.controller.exceptions.NonexistentEntityException;
import es.app.gesties.model.Conductascontrarias;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import es.app.gesties.model.Partedisciplina;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class ConductascontrariasJpaController implements Serializable {

    public ConductascontrariasJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Conductascontrarias conductascontrarias) {
        if (conductascontrarias.getPartedisciplinaCollection() == null) {
            conductascontrarias.setPartedisciplinaCollection(new ArrayList<Partedisciplina>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Collection<Partedisciplina> attachedPartedisciplinaCollection = new ArrayList<Partedisciplina>();
            for (Partedisciplina partedisciplinaCollectionPartedisciplinaToAttach : conductascontrarias.getPartedisciplinaCollection()) {
                partedisciplinaCollectionPartedisciplinaToAttach = em.getReference(partedisciplinaCollectionPartedisciplinaToAttach.getClass(), partedisciplinaCollectionPartedisciplinaToAttach.getId());
                attachedPartedisciplinaCollection.add(partedisciplinaCollectionPartedisciplinaToAttach);
            }
            conductascontrarias.setPartedisciplinaCollection(attachedPartedisciplinaCollection);
            em.persist(conductascontrarias);
            for (Partedisciplina partedisciplinaCollectionPartedisciplina : conductascontrarias.getPartedisciplinaCollection()) {
                partedisciplinaCollectionPartedisciplina.getConductascontrariasCollection().add(conductascontrarias);
                partedisciplinaCollectionPartedisciplina = em.merge(partedisciplinaCollectionPartedisciplina);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Conductascontrarias conductascontrarias) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Conductascontrarias persistentConductascontrarias = em.find(Conductascontrarias.class, conductascontrarias.getId());
            Collection<Partedisciplina> partedisciplinaCollectionOld = persistentConductascontrarias.getPartedisciplinaCollection();
            Collection<Partedisciplina> partedisciplinaCollectionNew = conductascontrarias.getPartedisciplinaCollection();
            Collection<Partedisciplina> attachedPartedisciplinaCollectionNew = new ArrayList<Partedisciplina>();
            for (Partedisciplina partedisciplinaCollectionNewPartedisciplinaToAttach : partedisciplinaCollectionNew) {
                partedisciplinaCollectionNewPartedisciplinaToAttach = em.getReference(partedisciplinaCollectionNewPartedisciplinaToAttach.getClass(), partedisciplinaCollectionNewPartedisciplinaToAttach.getId());
                attachedPartedisciplinaCollectionNew.add(partedisciplinaCollectionNewPartedisciplinaToAttach);
            }
            partedisciplinaCollectionNew = attachedPartedisciplinaCollectionNew;
            conductascontrarias.setPartedisciplinaCollection(partedisciplinaCollectionNew);
            conductascontrarias = em.merge(conductascontrarias);
            for (Partedisciplina partedisciplinaCollectionOldPartedisciplina : partedisciplinaCollectionOld) {
                if (!partedisciplinaCollectionNew.contains(partedisciplinaCollectionOldPartedisciplina)) {
                    partedisciplinaCollectionOldPartedisciplina.getConductascontrariasCollection().remove(conductascontrarias);
                    partedisciplinaCollectionOldPartedisciplina = em.merge(partedisciplinaCollectionOldPartedisciplina);
                }
            }
            for (Partedisciplina partedisciplinaCollectionNewPartedisciplina : partedisciplinaCollectionNew) {
                if (!partedisciplinaCollectionOld.contains(partedisciplinaCollectionNewPartedisciplina)) {
                    partedisciplinaCollectionNewPartedisciplina.getConductascontrariasCollection().add(conductascontrarias);
                    partedisciplinaCollectionNewPartedisciplina = em.merge(partedisciplinaCollectionNewPartedisciplina);
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = conductascontrarias.getId();
                if (findConductascontrarias(id) == null) {
                    throw new NonexistentEntityException("The conductascontrarias with id " + id + " no longer exists.");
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
            Conductascontrarias conductascontrarias;
            try {
                conductascontrarias = em.getReference(Conductascontrarias.class, id);
                conductascontrarias.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The conductascontrarias with id " + id + " no longer exists.", enfe);
            }
            Collection<Partedisciplina> partedisciplinaCollection = conductascontrarias.getPartedisciplinaCollection();
            for (Partedisciplina partedisciplinaCollectionPartedisciplina : partedisciplinaCollection) {
                partedisciplinaCollectionPartedisciplina.getConductascontrariasCollection().remove(conductascontrarias);
                partedisciplinaCollectionPartedisciplina = em.merge(partedisciplinaCollectionPartedisciplina);
            }
            em.remove(conductascontrarias);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Conductascontrarias> findConductascontrariasEntities() {
        return findConductascontrariasEntities(true, -1, -1);
    }

    public List<Conductascontrarias> findConductascontrariasEntities(int maxResults, int firstResult) {
        return findConductascontrariasEntities(false, maxResults, firstResult);
    }

    private List<Conductascontrarias> findConductascontrariasEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Conductascontrarias.class));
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

    public Conductascontrarias findConductascontrarias(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Conductascontrarias.class, id);
        } finally {
            em.close();
        }
    }

    public int getConductascontrariasCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Conductascontrarias> rt = cq.from(Conductascontrarias.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
