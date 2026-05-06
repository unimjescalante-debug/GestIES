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
import es.app.gesties.model.Alumno;
import es.app.gesties.model.Grupo;
import es.app.gesties.model.Profesor;
import es.app.gesties.model.Conductascontrarias;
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
public class PartedisciplinaJpaController implements Serializable {

    public PartedisciplinaJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Partedisciplina partedisciplina) {
        if (partedisciplina.getConductascontrariasCollection() == null) {
            partedisciplina.setConductascontrariasCollection(new ArrayList<Conductascontrarias>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Alumno idAlumno = partedisciplina.getIdAlumno();
            if (idAlumno != null) {
                idAlumno = em.getReference(idAlumno.getClass(), idAlumno.getId());
                partedisciplina.setIdAlumno(idAlumno);
            }
            Grupo idGrupo = partedisciplina.getIdGrupo();
            if (idGrupo != null) {
                idGrupo = em.getReference(idGrupo.getClass(), idGrupo.getId());
                partedisciplina.setIdGrupo(idGrupo);
            }
            Profesor idProfesor = partedisciplina.getIdProfesor();
            if (idProfesor != null) {
                idProfesor = em.getReference(idProfesor.getClass(), idProfesor.getId());
                partedisciplina.setIdProfesor(idProfesor);
            }
            Collection<Conductascontrarias> attachedConductascontrariasCollection = new ArrayList<Conductascontrarias>();
            for (Conductascontrarias conductascontrariasCollectionConductascontrariasToAttach : partedisciplina.getConductascontrariasCollection()) {
                conductascontrariasCollectionConductascontrariasToAttach = em.getReference(conductascontrariasCollectionConductascontrariasToAttach.getClass(), conductascontrariasCollectionConductascontrariasToAttach.getId());
                attachedConductascontrariasCollection.add(conductascontrariasCollectionConductascontrariasToAttach);
            }
            partedisciplina.setConductascontrariasCollection(attachedConductascontrariasCollection);
            em.persist(partedisciplina);
            if (idAlumno != null) {
                idAlumno.getPartedisciplinaCollection().add(partedisciplina);
                idAlumno = em.merge(idAlumno);
            }
            if (idGrupo != null) {
                idGrupo.getPartedisciplinaCollection().add(partedisciplina);
                idGrupo = em.merge(idGrupo);
            }
            if (idProfesor != null) {
                idProfesor.getPartedisciplinaCollection().add(partedisciplina);
                idProfesor = em.merge(idProfesor);
            }
            for (Conductascontrarias conductascontrariasCollectionConductascontrarias : partedisciplina.getConductascontrariasCollection()) {
                conductascontrariasCollectionConductascontrarias.getPartedisciplinaCollection().add(partedisciplina);
                conductascontrariasCollectionConductascontrarias = em.merge(conductascontrariasCollectionConductascontrarias);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Partedisciplina partedisciplina) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Partedisciplina persistentPartedisciplina = em.find(Partedisciplina.class, partedisciplina.getId());
            Alumno idAlumnoOld = persistentPartedisciplina.getIdAlumno();
            Alumno idAlumnoNew = partedisciplina.getIdAlumno();
            Grupo idGrupoOld = persistentPartedisciplina.getIdGrupo();
            Grupo idGrupoNew = partedisciplina.getIdGrupo();
            Profesor idProfesorOld = persistentPartedisciplina.getIdProfesor();
            Profesor idProfesorNew = partedisciplina.getIdProfesor();
            Collection<Conductascontrarias> conductascontrariasCollectionOld = persistentPartedisciplina.getConductascontrariasCollection();
            Collection<Conductascontrarias> conductascontrariasCollectionNew = partedisciplina.getConductascontrariasCollection();
            if (idAlumnoNew != null) {
                idAlumnoNew = em.getReference(idAlumnoNew.getClass(), idAlumnoNew.getId());
                partedisciplina.setIdAlumno(idAlumnoNew);
            }
            if (idGrupoNew != null) {
                idGrupoNew = em.getReference(idGrupoNew.getClass(), idGrupoNew.getId());
                partedisciplina.setIdGrupo(idGrupoNew);
            }
            if (idProfesorNew != null) {
                idProfesorNew = em.getReference(idProfesorNew.getClass(), idProfesorNew.getId());
                partedisciplina.setIdProfesor(idProfesorNew);
            }
            Collection<Conductascontrarias> attachedConductascontrariasCollectionNew = new ArrayList<Conductascontrarias>();
            for (Conductascontrarias conductascontrariasCollectionNewConductascontrariasToAttach : conductascontrariasCollectionNew) {
                conductascontrariasCollectionNewConductascontrariasToAttach = em.getReference(conductascontrariasCollectionNewConductascontrariasToAttach.getClass(), conductascontrariasCollectionNewConductascontrariasToAttach.getId());
                attachedConductascontrariasCollectionNew.add(conductascontrariasCollectionNewConductascontrariasToAttach);
            }
            conductascontrariasCollectionNew = attachedConductascontrariasCollectionNew;
            partedisciplina.setConductascontrariasCollection(conductascontrariasCollectionNew);
            partedisciplina = em.merge(partedisciplina);
            if (idAlumnoOld != null && !idAlumnoOld.equals(idAlumnoNew)) {
                idAlumnoOld.getPartedisciplinaCollection().remove(partedisciplina);
                idAlumnoOld = em.merge(idAlumnoOld);
            }
            if (idAlumnoNew != null && !idAlumnoNew.equals(idAlumnoOld)) {
                idAlumnoNew.getPartedisciplinaCollection().add(partedisciplina);
                idAlumnoNew = em.merge(idAlumnoNew);
            }
            if (idGrupoOld != null && !idGrupoOld.equals(idGrupoNew)) {
                idGrupoOld.getPartedisciplinaCollection().remove(partedisciplina);
                idGrupoOld = em.merge(idGrupoOld);
            }
            if (idGrupoNew != null && !idGrupoNew.equals(idGrupoOld)) {
                idGrupoNew.getPartedisciplinaCollection().add(partedisciplina);
                idGrupoNew = em.merge(idGrupoNew);
            }
            if (idProfesorOld != null && !idProfesorOld.equals(idProfesorNew)) {
                idProfesorOld.getPartedisciplinaCollection().remove(partedisciplina);
                idProfesorOld = em.merge(idProfesorOld);
            }
            if (idProfesorNew != null && !idProfesorNew.equals(idProfesorOld)) {
                idProfesorNew.getPartedisciplinaCollection().add(partedisciplina);
                idProfesorNew = em.merge(idProfesorNew);
            }
            for (Conductascontrarias conductascontrariasCollectionOldConductascontrarias : conductascontrariasCollectionOld) {
                if (!conductascontrariasCollectionNew.contains(conductascontrariasCollectionOldConductascontrarias)) {
                    conductascontrariasCollectionOldConductascontrarias.getPartedisciplinaCollection().remove(partedisciplina);
                    conductascontrariasCollectionOldConductascontrarias = em.merge(conductascontrariasCollectionOldConductascontrarias);
                }
            }
            for (Conductascontrarias conductascontrariasCollectionNewConductascontrarias : conductascontrariasCollectionNew) {
                if (!conductascontrariasCollectionOld.contains(conductascontrariasCollectionNewConductascontrarias)) {
                    conductascontrariasCollectionNewConductascontrarias.getPartedisciplinaCollection().add(partedisciplina);
                    conductascontrariasCollectionNewConductascontrarias = em.merge(conductascontrariasCollectionNewConductascontrarias);
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = partedisciplina.getId();
                if (findPartedisciplina(id) == null) {
                    throw new NonexistentEntityException("The partedisciplina with id " + id + " no longer exists.");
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
            Partedisciplina partedisciplina;
            try {
                partedisciplina = em.getReference(Partedisciplina.class, id);
                partedisciplina.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The partedisciplina with id " + id + " no longer exists.", enfe);
            }
            Alumno idAlumno = partedisciplina.getIdAlumno();
            if (idAlumno != null) {
                idAlumno.getPartedisciplinaCollection().remove(partedisciplina);
                idAlumno = em.merge(idAlumno);
            }
            Grupo idGrupo = partedisciplina.getIdGrupo();
            if (idGrupo != null) {
                idGrupo.getPartedisciplinaCollection().remove(partedisciplina);
                idGrupo = em.merge(idGrupo);
            }
            Profesor idProfesor = partedisciplina.getIdProfesor();
            if (idProfesor != null) {
                idProfesor.getPartedisciplinaCollection().remove(partedisciplina);
                idProfesor = em.merge(idProfesor);
            }
            Collection<Conductascontrarias> conductascontrariasCollection = partedisciplina.getConductascontrariasCollection();
            for (Conductascontrarias conductascontrariasCollectionConductascontrarias : conductascontrariasCollection) {
                conductascontrariasCollectionConductascontrarias.getPartedisciplinaCollection().remove(partedisciplina);
                conductascontrariasCollectionConductascontrarias = em.merge(conductascontrariasCollectionConductascontrarias);
            }
            em.remove(partedisciplina);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Partedisciplina> findPartedisciplinaEntities() {
        return findPartedisciplinaEntities(true, -1, -1);
    }

    public List<Partedisciplina> findPartedisciplinaEntities(int maxResults, int firstResult) {
        return findPartedisciplinaEntities(false, maxResults, firstResult);
    }

    private List<Partedisciplina> findPartedisciplinaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Partedisciplina.class));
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

    public Partedisciplina findPartedisciplina(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Partedisciplina.class, id);
        } finally {
            em.close();
        }
    }

    public int getPartedisciplinaCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Partedisciplina> rt = cq.from(Partedisciplina.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
