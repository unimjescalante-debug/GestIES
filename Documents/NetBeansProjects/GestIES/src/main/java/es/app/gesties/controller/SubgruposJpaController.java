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
import es.app.gesties.model.Grupo;
import es.app.gesties.model.Horario;
import java.util.ArrayList;
import java.util.Collection;
import es.app.gesties.model.Alumno;
import es.app.gesties.model.Subgrupos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class SubgruposJpaController implements Serializable {

    public SubgruposJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Subgrupos subgrupos) {
        if (subgrupos.getHorarioCollection() == null) {
            subgrupos.setHorarioCollection(new ArrayList<Horario>());
        }
        if (subgrupos.getAlumnoCollection() == null) {
            subgrupos.setAlumnoCollection(new ArrayList<Alumno>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Grupo idGrupo = subgrupos.getIdGrupo();
            if (idGrupo != null) {
                idGrupo = em.getReference(idGrupo.getClass(), idGrupo.getId());
                subgrupos.setIdGrupo(idGrupo);
            }
            Collection<Horario> attachedHorarioCollection = new ArrayList<Horario>();
            for (Horario horarioCollectionHorarioToAttach : subgrupos.getHorarioCollection()) {
                horarioCollectionHorarioToAttach = em.getReference(horarioCollectionHorarioToAttach.getClass(), horarioCollectionHorarioToAttach.getId());
                attachedHorarioCollection.add(horarioCollectionHorarioToAttach);
            }
            subgrupos.setHorarioCollection(attachedHorarioCollection);
            Collection<Alumno> attachedAlumnoCollection = new ArrayList<Alumno>();
            for (Alumno alumnoCollectionAlumnoToAttach : subgrupos.getAlumnoCollection()) {
                alumnoCollectionAlumnoToAttach = em.getReference(alumnoCollectionAlumnoToAttach.getClass(), alumnoCollectionAlumnoToAttach.getId());
                attachedAlumnoCollection.add(alumnoCollectionAlumnoToAttach);
            }
            subgrupos.setAlumnoCollection(attachedAlumnoCollection);
            em.persist(subgrupos);
            if (idGrupo != null) {
                idGrupo.getSubgruposCollection().add(subgrupos);
                idGrupo = em.merge(idGrupo);
            }
            for (Horario horarioCollectionHorario : subgrupos.getHorarioCollection()) {
                Subgrupos oldIdSubgrupoOfHorarioCollectionHorario = horarioCollectionHorario.getIdSubgrupo();
                horarioCollectionHorario.setIdSubgrupo(subgrupos);
                horarioCollectionHorario = em.merge(horarioCollectionHorario);
                if (oldIdSubgrupoOfHorarioCollectionHorario != null) {
                    oldIdSubgrupoOfHorarioCollectionHorario.getHorarioCollection().remove(horarioCollectionHorario);
                    oldIdSubgrupoOfHorarioCollectionHorario = em.merge(oldIdSubgrupoOfHorarioCollectionHorario);
                }
            }
            for (Alumno alumnoCollectionAlumno : subgrupos.getAlumnoCollection()) {
                Subgrupos oldIdSubgrupoOfAlumnoCollectionAlumno = alumnoCollectionAlumno.getIdSubgrupo();
                alumnoCollectionAlumno.setIdSubgrupo(subgrupos);
                alumnoCollectionAlumno = em.merge(alumnoCollectionAlumno);
                if (oldIdSubgrupoOfAlumnoCollectionAlumno != null) {
                    oldIdSubgrupoOfAlumnoCollectionAlumno.getAlumnoCollection().remove(alumnoCollectionAlumno);
                    oldIdSubgrupoOfAlumnoCollectionAlumno = em.merge(oldIdSubgrupoOfAlumnoCollectionAlumno);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Subgrupos subgrupos) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Subgrupos persistentSubgrupos = em.find(Subgrupos.class, subgrupos.getId());
            Grupo idGrupoOld = persistentSubgrupos.getIdGrupo();
            Grupo idGrupoNew = subgrupos.getIdGrupo();
            Collection<Horario> horarioCollectionOld = persistentSubgrupos.getHorarioCollection();
            Collection<Horario> horarioCollectionNew = subgrupos.getHorarioCollection();
            Collection<Alumno> alumnoCollectionOld = persistentSubgrupos.getAlumnoCollection();
            Collection<Alumno> alumnoCollectionNew = subgrupos.getAlumnoCollection();
            if (idGrupoNew != null) {
                idGrupoNew = em.getReference(idGrupoNew.getClass(), idGrupoNew.getId());
                subgrupos.setIdGrupo(idGrupoNew);
            }
            Collection<Horario> attachedHorarioCollectionNew = new ArrayList<Horario>();
            for (Horario horarioCollectionNewHorarioToAttach : horarioCollectionNew) {
                horarioCollectionNewHorarioToAttach = em.getReference(horarioCollectionNewHorarioToAttach.getClass(), horarioCollectionNewHorarioToAttach.getId());
                attachedHorarioCollectionNew.add(horarioCollectionNewHorarioToAttach);
            }
            horarioCollectionNew = attachedHorarioCollectionNew;
            subgrupos.setHorarioCollection(horarioCollectionNew);
            Collection<Alumno> attachedAlumnoCollectionNew = new ArrayList<Alumno>();
            for (Alumno alumnoCollectionNewAlumnoToAttach : alumnoCollectionNew) {
                alumnoCollectionNewAlumnoToAttach = em.getReference(alumnoCollectionNewAlumnoToAttach.getClass(), alumnoCollectionNewAlumnoToAttach.getId());
                attachedAlumnoCollectionNew.add(alumnoCollectionNewAlumnoToAttach);
            }
            alumnoCollectionNew = attachedAlumnoCollectionNew;
            subgrupos.setAlumnoCollection(alumnoCollectionNew);
            subgrupos = em.merge(subgrupos);
            if (idGrupoOld != null && !idGrupoOld.equals(idGrupoNew)) {
                idGrupoOld.getSubgruposCollection().remove(subgrupos);
                idGrupoOld = em.merge(idGrupoOld);
            }
            if (idGrupoNew != null && !idGrupoNew.equals(idGrupoOld)) {
                idGrupoNew.getSubgruposCollection().add(subgrupos);
                idGrupoNew = em.merge(idGrupoNew);
            }
            for (Horario horarioCollectionOldHorario : horarioCollectionOld) {
                if (!horarioCollectionNew.contains(horarioCollectionOldHorario)) {
                    horarioCollectionOldHorario.setIdSubgrupo(null);
                    horarioCollectionOldHorario = em.merge(horarioCollectionOldHorario);
                }
            }
            for (Horario horarioCollectionNewHorario : horarioCollectionNew) {
                if (!horarioCollectionOld.contains(horarioCollectionNewHorario)) {
                    Subgrupos oldIdSubgrupoOfHorarioCollectionNewHorario = horarioCollectionNewHorario.getIdSubgrupo();
                    horarioCollectionNewHorario.setIdSubgrupo(subgrupos);
                    horarioCollectionNewHorario = em.merge(horarioCollectionNewHorario);
                    if (oldIdSubgrupoOfHorarioCollectionNewHorario != null && !oldIdSubgrupoOfHorarioCollectionNewHorario.equals(subgrupos)) {
                        oldIdSubgrupoOfHorarioCollectionNewHorario.getHorarioCollection().remove(horarioCollectionNewHorario);
                        oldIdSubgrupoOfHorarioCollectionNewHorario = em.merge(oldIdSubgrupoOfHorarioCollectionNewHorario);
                    }
                }
            }
            for (Alumno alumnoCollectionOldAlumno : alumnoCollectionOld) {
                if (!alumnoCollectionNew.contains(alumnoCollectionOldAlumno)) {
                    alumnoCollectionOldAlumno.setIdSubgrupo(null);
                    alumnoCollectionOldAlumno = em.merge(alumnoCollectionOldAlumno);
                }
            }
            for (Alumno alumnoCollectionNewAlumno : alumnoCollectionNew) {
                if (!alumnoCollectionOld.contains(alumnoCollectionNewAlumno)) {
                    Subgrupos oldIdSubgrupoOfAlumnoCollectionNewAlumno = alumnoCollectionNewAlumno.getIdSubgrupo();
                    alumnoCollectionNewAlumno.setIdSubgrupo(subgrupos);
                    alumnoCollectionNewAlumno = em.merge(alumnoCollectionNewAlumno);
                    if (oldIdSubgrupoOfAlumnoCollectionNewAlumno != null && !oldIdSubgrupoOfAlumnoCollectionNewAlumno.equals(subgrupos)) {
                        oldIdSubgrupoOfAlumnoCollectionNewAlumno.getAlumnoCollection().remove(alumnoCollectionNewAlumno);
                        oldIdSubgrupoOfAlumnoCollectionNewAlumno = em.merge(oldIdSubgrupoOfAlumnoCollectionNewAlumno);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = subgrupos.getId();
                if (findSubgrupos(id) == null) {
                    throw new NonexistentEntityException("The subgrupos with id " + id + " no longer exists.");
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
            Subgrupos subgrupos;
            try {
                subgrupos = em.getReference(Subgrupos.class, id);
                subgrupos.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The subgrupos with id " + id + " no longer exists.", enfe);
            }
            Grupo idGrupo = subgrupos.getIdGrupo();
            if (idGrupo != null) {
                idGrupo.getSubgruposCollection().remove(subgrupos);
                idGrupo = em.merge(idGrupo);
            }
            Collection<Horario> horarioCollection = subgrupos.getHorarioCollection();
            for (Horario horarioCollectionHorario : horarioCollection) {
                horarioCollectionHorario.setIdSubgrupo(null);
                horarioCollectionHorario = em.merge(horarioCollectionHorario);
            }
            Collection<Alumno> alumnoCollection = subgrupos.getAlumnoCollection();
            for (Alumno alumnoCollectionAlumno : alumnoCollection) {
                alumnoCollectionAlumno.setIdSubgrupo(null);
                alumnoCollectionAlumno = em.merge(alumnoCollectionAlumno);
            }
            em.remove(subgrupos);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Subgrupos> findSubgruposEntities() {
        return findSubgruposEntities(true, -1, -1);
    }

    public List<Subgrupos> findSubgruposEntities(int maxResults, int firstResult) {
        return findSubgruposEntities(false, maxResults, firstResult);
    }

    private List<Subgrupos> findSubgruposEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Subgrupos.class));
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

    public Subgrupos findSubgrupos(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Subgrupos.class, id);
        } finally {
            em.close();
        }
    }

    public int getSubgruposCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Subgrupos> rt = cq.from(Subgrupos.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
