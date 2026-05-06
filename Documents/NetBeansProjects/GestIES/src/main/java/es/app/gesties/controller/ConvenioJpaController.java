/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.controller;

import es.app.gesties.controller.exceptions.IllegalOrphanException;
import es.app.gesties.controller.exceptions.NonexistentEntityException;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import es.app.gesties.model.Alumno;
import es.app.gesties.model.Convenio;
import es.app.gesties.model.Profesor;
import es.app.gesties.model.Seguimientopracticas;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class ConvenioJpaController implements Serializable {

    public ConvenioJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Convenio convenio) {
        if (convenio.getSeguimientopracticasCollection() == null) {
            convenio.setSeguimientopracticasCollection(new ArrayList<Seguimientopracticas>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Alumno idAlumno = convenio.getIdAlumno();
            if (idAlumno != null) {
                idAlumno = em.getReference(idAlumno.getClass(), idAlumno.getId());
                convenio.setIdAlumno(idAlumno);
            }
            Profesor idProfe = convenio.getIdProfe();
            if (idProfe != null) {
                idProfe = em.getReference(idProfe.getClass(), idProfe.getId());
                convenio.setIdProfe(idProfe);
            }
            Collection<Seguimientopracticas> attachedSeguimientopracticasCollection = new ArrayList<Seguimientopracticas>();
            for (Seguimientopracticas seguimientopracticasCollectionSeguimientopracticasToAttach : convenio.getSeguimientopracticasCollection()) {
                seguimientopracticasCollectionSeguimientopracticasToAttach = em.getReference(seguimientopracticasCollectionSeguimientopracticasToAttach.getClass(), seguimientopracticasCollectionSeguimientopracticasToAttach.getId());
                attachedSeguimientopracticasCollection.add(seguimientopracticasCollectionSeguimientopracticasToAttach);
            }
            convenio.setSeguimientopracticasCollection(attachedSeguimientopracticasCollection);
            em.persist(convenio);
            if (idAlumno != null) {
                idAlumno.getConvenioCollection().add(convenio);
                idAlumno = em.merge(idAlumno);
            }
            if (idProfe != null) {
                idProfe.getConvenioCollection().add(convenio);
                idProfe = em.merge(idProfe);
            }
            for (Seguimientopracticas seguimientopracticasCollectionSeguimientopracticas : convenio.getSeguimientopracticasCollection()) {
                Convenio oldIdConvenioOfSeguimientopracticasCollectionSeguimientopracticas = seguimientopracticasCollectionSeguimientopracticas.getIdConvenio();
                seguimientopracticasCollectionSeguimientopracticas.setIdConvenio(convenio);
                seguimientopracticasCollectionSeguimientopracticas = em.merge(seguimientopracticasCollectionSeguimientopracticas);
                if (oldIdConvenioOfSeguimientopracticasCollectionSeguimientopracticas != null) {
                    oldIdConvenioOfSeguimientopracticasCollectionSeguimientopracticas.getSeguimientopracticasCollection().remove(seguimientopracticasCollectionSeguimientopracticas);
                    oldIdConvenioOfSeguimientopracticasCollectionSeguimientopracticas = em.merge(oldIdConvenioOfSeguimientopracticasCollectionSeguimientopracticas);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Convenio convenio) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Convenio persistentConvenio = em.find(Convenio.class, convenio.getId());
            Alumno idAlumnoOld = persistentConvenio.getIdAlumno();
            Alumno idAlumnoNew = convenio.getIdAlumno();
            Profesor idProfeOld = persistentConvenio.getIdProfe();
            Profesor idProfeNew = convenio.getIdProfe();
            Collection<Seguimientopracticas> seguimientopracticasCollectionOld = persistentConvenio.getSeguimientopracticasCollection();
            Collection<Seguimientopracticas> seguimientopracticasCollectionNew = convenio.getSeguimientopracticasCollection();
            List<String> illegalOrphanMessages = null;
            for (Seguimientopracticas seguimientopracticasCollectionOldSeguimientopracticas : seguimientopracticasCollectionOld) {
                if (!seguimientopracticasCollectionNew.contains(seguimientopracticasCollectionOldSeguimientopracticas)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Seguimientopracticas " + seguimientopracticasCollectionOldSeguimientopracticas + " since its idConvenio field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idAlumnoNew != null) {
                idAlumnoNew = em.getReference(idAlumnoNew.getClass(), idAlumnoNew.getId());
                convenio.setIdAlumno(idAlumnoNew);
            }
            if (idProfeNew != null) {
                idProfeNew = em.getReference(idProfeNew.getClass(), idProfeNew.getId());
                convenio.setIdProfe(idProfeNew);
            }
            Collection<Seguimientopracticas> attachedSeguimientopracticasCollectionNew = new ArrayList<Seguimientopracticas>();
            for (Seguimientopracticas seguimientopracticasCollectionNewSeguimientopracticasToAttach : seguimientopracticasCollectionNew) {
                seguimientopracticasCollectionNewSeguimientopracticasToAttach = em.getReference(seguimientopracticasCollectionNewSeguimientopracticasToAttach.getClass(), seguimientopracticasCollectionNewSeguimientopracticasToAttach.getId());
                attachedSeguimientopracticasCollectionNew.add(seguimientopracticasCollectionNewSeguimientopracticasToAttach);
            }
            seguimientopracticasCollectionNew = attachedSeguimientopracticasCollectionNew;
            convenio.setSeguimientopracticasCollection(seguimientopracticasCollectionNew);
            convenio = em.merge(convenio);
            if (idAlumnoOld != null && !idAlumnoOld.equals(idAlumnoNew)) {
                idAlumnoOld.getConvenioCollection().remove(convenio);
                idAlumnoOld = em.merge(idAlumnoOld);
            }
            if (idAlumnoNew != null && !idAlumnoNew.equals(idAlumnoOld)) {
                idAlumnoNew.getConvenioCollection().add(convenio);
                idAlumnoNew = em.merge(idAlumnoNew);
            }
            if (idProfeOld != null && !idProfeOld.equals(idProfeNew)) {
                idProfeOld.getConvenioCollection().remove(convenio);
                idProfeOld = em.merge(idProfeOld);
            }
            if (idProfeNew != null && !idProfeNew.equals(idProfeOld)) {
                idProfeNew.getConvenioCollection().add(convenio);
                idProfeNew = em.merge(idProfeNew);
            }
            for (Seguimientopracticas seguimientopracticasCollectionNewSeguimientopracticas : seguimientopracticasCollectionNew) {
                if (!seguimientopracticasCollectionOld.contains(seguimientopracticasCollectionNewSeguimientopracticas)) {
                    Convenio oldIdConvenioOfSeguimientopracticasCollectionNewSeguimientopracticas = seguimientopracticasCollectionNewSeguimientopracticas.getIdConvenio();
                    seguimientopracticasCollectionNewSeguimientopracticas.setIdConvenio(convenio);
                    seguimientopracticasCollectionNewSeguimientopracticas = em.merge(seguimientopracticasCollectionNewSeguimientopracticas);
                    if (oldIdConvenioOfSeguimientopracticasCollectionNewSeguimientopracticas != null && !oldIdConvenioOfSeguimientopracticasCollectionNewSeguimientopracticas.equals(convenio)) {
                        oldIdConvenioOfSeguimientopracticasCollectionNewSeguimientopracticas.getSeguimientopracticasCollection().remove(seguimientopracticasCollectionNewSeguimientopracticas);
                        oldIdConvenioOfSeguimientopracticasCollectionNewSeguimientopracticas = em.merge(oldIdConvenioOfSeguimientopracticasCollectionNewSeguimientopracticas);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = convenio.getId();
                if (findConvenio(id) == null) {
                    throw new NonexistentEntityException("The convenio with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws IllegalOrphanException, NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Convenio convenio;
            try {
                convenio = em.getReference(Convenio.class, id);
                convenio.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The convenio with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Seguimientopracticas> seguimientopracticasCollectionOrphanCheck = convenio.getSeguimientopracticasCollection();
            for (Seguimientopracticas seguimientopracticasCollectionOrphanCheckSeguimientopracticas : seguimientopracticasCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Convenio (" + convenio + ") cannot be destroyed since the Seguimientopracticas " + seguimientopracticasCollectionOrphanCheckSeguimientopracticas + " in its seguimientopracticasCollection field has a non-nullable idConvenio field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Alumno idAlumno = convenio.getIdAlumno();
            if (idAlumno != null) {
                idAlumno.getConvenioCollection().remove(convenio);
                idAlumno = em.merge(idAlumno);
            }
            Profesor idProfe = convenio.getIdProfe();
            if (idProfe != null) {
                idProfe.getConvenioCollection().remove(convenio);
                idProfe = em.merge(idProfe);
            }
            em.remove(convenio);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Convenio> findConvenioEntities() {
        return findConvenioEntities(true, -1, -1);
    }

    public List<Convenio> findConvenioEntities(int maxResults, int firstResult) {
        return findConvenioEntities(false, maxResults, firstResult);
    }

    private List<Convenio> findConvenioEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Convenio.class));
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

    public Convenio findConvenio(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Convenio.class, id);
        } finally {
            em.close();
        }
    }

    public int getConvenioCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Convenio> rt = cq.from(Convenio.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
