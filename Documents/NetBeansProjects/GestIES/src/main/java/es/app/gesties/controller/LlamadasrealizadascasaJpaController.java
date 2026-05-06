/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.controller;

import es.app.gesties.controller.exceptions.NonexistentEntityException;
import es.app.gesties.controller.exceptions.PreexistingEntityException;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import es.app.gesties.model.Alumno;
import es.app.gesties.model.Llamadasrealizadascasa;
import es.app.gesties.model.Profesor;
import es.app.gesties.model.Tramohorario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class LlamadasrealizadascasaJpaController implements Serializable {

    public LlamadasrealizadascasaJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Llamadasrealizadascasa llamadasrealizadascasa) throws PreexistingEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Alumno idAlumno = llamadasrealizadascasa.getIdAlumno();
            if (idAlumno != null) {
                idAlumno = em.getReference(idAlumno.getClass(), idAlumno.getId());
                llamadasrealizadascasa.setIdAlumno(idAlumno);
            }
            Profesor idProfe = llamadasrealizadascasa.getIdProfe();
            if (idProfe != null) {
                idProfe = em.getReference(idProfe.getClass(), idProfe.getId());
                llamadasrealizadascasa.setIdProfe(idProfe);
            }
            Tramohorario idtramo = llamadasrealizadascasa.getIdtramo();
            if (idtramo != null) {
                idtramo = em.getReference(idtramo.getClass(), idtramo.getId());
                llamadasrealizadascasa.setIdtramo(idtramo);
            }
            em.persist(llamadasrealizadascasa);
            if (idAlumno != null) {
                idAlumno.getLlamadasrealizadascasaCollection().add(llamadasrealizadascasa);
                idAlumno = em.merge(idAlumno);
            }
            if (idProfe != null) {
                idProfe.getLlamadasrealizadascasaCollection().add(llamadasrealizadascasa);
                idProfe = em.merge(idProfe);
            }
            if (idtramo != null) {
                idtramo.getLlamadasrealizadascasaCollection().add(llamadasrealizadascasa);
                idtramo = em.merge(idtramo);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findLlamadasrealizadascasa(llamadasrealizadascasa.getId()) != null) {
                throw new PreexistingEntityException("Llamadasrealizadascasa " + llamadasrealizadascasa + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Llamadasrealizadascasa llamadasrealizadascasa) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Llamadasrealizadascasa persistentLlamadasrealizadascasa = em.find(Llamadasrealizadascasa.class, llamadasrealizadascasa.getId());
            Alumno idAlumnoOld = persistentLlamadasrealizadascasa.getIdAlumno();
            Alumno idAlumnoNew = llamadasrealizadascasa.getIdAlumno();
            Profesor idProfeOld = persistentLlamadasrealizadascasa.getIdProfe();
            Profesor idProfeNew = llamadasrealizadascasa.getIdProfe();
            Tramohorario idtramoOld = persistentLlamadasrealizadascasa.getIdtramo();
            Tramohorario idtramoNew = llamadasrealizadascasa.getIdtramo();
            if (idAlumnoNew != null) {
                idAlumnoNew = em.getReference(idAlumnoNew.getClass(), idAlumnoNew.getId());
                llamadasrealizadascasa.setIdAlumno(idAlumnoNew);
            }
            if (idProfeNew != null) {
                idProfeNew = em.getReference(idProfeNew.getClass(), idProfeNew.getId());
                llamadasrealizadascasa.setIdProfe(idProfeNew);
            }
            if (idtramoNew != null) {
                idtramoNew = em.getReference(idtramoNew.getClass(), idtramoNew.getId());
                llamadasrealizadascasa.setIdtramo(idtramoNew);
            }
            llamadasrealizadascasa = em.merge(llamadasrealizadascasa);
            if (idAlumnoOld != null && !idAlumnoOld.equals(idAlumnoNew)) {
                idAlumnoOld.getLlamadasrealizadascasaCollection().remove(llamadasrealizadascasa);
                idAlumnoOld = em.merge(idAlumnoOld);
            }
            if (idAlumnoNew != null && !idAlumnoNew.equals(idAlumnoOld)) {
                idAlumnoNew.getLlamadasrealizadascasaCollection().add(llamadasrealizadascasa);
                idAlumnoNew = em.merge(idAlumnoNew);
            }
            if (idProfeOld != null && !idProfeOld.equals(idProfeNew)) {
                idProfeOld.getLlamadasrealizadascasaCollection().remove(llamadasrealizadascasa);
                idProfeOld = em.merge(idProfeOld);
            }
            if (idProfeNew != null && !idProfeNew.equals(idProfeOld)) {
                idProfeNew.getLlamadasrealizadascasaCollection().add(llamadasrealizadascasa);
                idProfeNew = em.merge(idProfeNew);
            }
            if (idtramoOld != null && !idtramoOld.equals(idtramoNew)) {
                idtramoOld.getLlamadasrealizadascasaCollection().remove(llamadasrealizadascasa);
                idtramoOld = em.merge(idtramoOld);
            }
            if (idtramoNew != null && !idtramoNew.equals(idtramoOld)) {
                idtramoNew.getLlamadasrealizadascasaCollection().add(llamadasrealizadascasa);
                idtramoNew = em.merge(idtramoNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = llamadasrealizadascasa.getId();
                if (findLlamadasrealizadascasa(id) == null) {
                    throw new NonexistentEntityException("The llamadasrealizadascasa with id " + id + " no longer exists.");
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
            Llamadasrealizadascasa llamadasrealizadascasa;
            try {
                llamadasrealizadascasa = em.getReference(Llamadasrealizadascasa.class, id);
                llamadasrealizadascasa.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The llamadasrealizadascasa with id " + id + " no longer exists.", enfe);
            }
            Alumno idAlumno = llamadasrealizadascasa.getIdAlumno();
            if (idAlumno != null) {
                idAlumno.getLlamadasrealizadascasaCollection().remove(llamadasrealizadascasa);
                idAlumno = em.merge(idAlumno);
            }
            Profesor idProfe = llamadasrealizadascasa.getIdProfe();
            if (idProfe != null) {
                idProfe.getLlamadasrealizadascasaCollection().remove(llamadasrealizadascasa);
                idProfe = em.merge(idProfe);
            }
            Tramohorario idtramo = llamadasrealizadascasa.getIdtramo();
            if (idtramo != null) {
                idtramo.getLlamadasrealizadascasaCollection().remove(llamadasrealizadascasa);
                idtramo = em.merge(idtramo);
            }
            em.remove(llamadasrealizadascasa);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Llamadasrealizadascasa> findLlamadasrealizadascasaEntities() {
        return findLlamadasrealizadascasaEntities(true, -1, -1);
    }

    public List<Llamadasrealizadascasa> findLlamadasrealizadascasaEntities(int maxResults, int firstResult) {
        return findLlamadasrealizadascasaEntities(false, maxResults, firstResult);
    }

    private List<Llamadasrealizadascasa> findLlamadasrealizadascasaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Llamadasrealizadascasa.class));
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

    public Llamadasrealizadascasa findLlamadasrealizadascasa(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Llamadasrealizadascasa.class, id);
        } finally {
            em.close();
        }
    }

    public int getLlamadasrealizadascasaCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Llamadasrealizadascasa> rt = cq.from(Llamadasrealizadascasa.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
