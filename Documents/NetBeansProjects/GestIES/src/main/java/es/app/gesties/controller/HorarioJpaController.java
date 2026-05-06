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
import es.app.gesties.model.Aula;
import es.app.gesties.model.Grupo;
import es.app.gesties.model.Horario;
import es.app.gesties.model.Profesor;
import es.app.gesties.model.Subgrupos;
import es.app.gesties.model.Tramohorario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class HorarioJpaController implements Serializable {

    public HorarioJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Horario horario) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Aula idAula = horario.getIdAula();
            if (idAula != null) {
                idAula = em.getReference(idAula.getClass(), idAula.getId());
                horario.setIdAula(idAula);
            }
            Grupo idGrupo = horario.getIdGrupo();
            if (idGrupo != null) {
                idGrupo = em.getReference(idGrupo.getClass(), idGrupo.getId());
                horario.setIdGrupo(idGrupo);
            }
            Profesor idProfe = horario.getIdProfe();
            if (idProfe != null) {
                idProfe = em.getReference(idProfe.getClass(), idProfe.getId());
                horario.setIdProfe(idProfe);
            }
            Subgrupos idSubgrupo = horario.getIdSubgrupo();
            if (idSubgrupo != null) {
                idSubgrupo = em.getReference(idSubgrupo.getClass(), idSubgrupo.getId());
                horario.setIdSubgrupo(idSubgrupo);
            }
            Tramohorario idTramo = horario.getIdTramo();
            if (idTramo != null) {
                idTramo = em.getReference(idTramo.getClass(), idTramo.getId());
                horario.setIdTramo(idTramo);
            }
            em.persist(horario);
            if (idAula != null) {
                idAula.getHorarioCollection().add(horario);
                idAula = em.merge(idAula);
            }
            if (idGrupo != null) {
                idGrupo.getHorarioCollection().add(horario);
                idGrupo = em.merge(idGrupo);
            }
            if (idProfe != null) {
                idProfe.getHorarioCollection().add(horario);
                idProfe = em.merge(idProfe);
            }
            if (idSubgrupo != null) {
                idSubgrupo.getHorarioCollection().add(horario);
                idSubgrupo = em.merge(idSubgrupo);
            }
            if (idTramo != null) {
                idTramo.getHorarioCollection().add(horario);
                idTramo = em.merge(idTramo);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Horario horario) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Horario persistentHorario = em.find(Horario.class, horario.getId());
            Aula idAulaOld = persistentHorario.getIdAula();
            Aula idAulaNew = horario.getIdAula();
            Grupo idGrupoOld = persistentHorario.getIdGrupo();
            Grupo idGrupoNew = horario.getIdGrupo();
            Profesor idProfeOld = persistentHorario.getIdProfe();
            Profesor idProfeNew = horario.getIdProfe();
            Subgrupos idSubgrupoOld = persistentHorario.getIdSubgrupo();
            Subgrupos idSubgrupoNew = horario.getIdSubgrupo();
            Tramohorario idTramoOld = persistentHorario.getIdTramo();
            Tramohorario idTramoNew = horario.getIdTramo();
            if (idAulaNew != null) {
                idAulaNew = em.getReference(idAulaNew.getClass(), idAulaNew.getId());
                horario.setIdAula(idAulaNew);
            }
            if (idGrupoNew != null) {
                idGrupoNew = em.getReference(idGrupoNew.getClass(), idGrupoNew.getId());
                horario.setIdGrupo(idGrupoNew);
            }
            if (idProfeNew != null) {
                idProfeNew = em.getReference(idProfeNew.getClass(), idProfeNew.getId());
                horario.setIdProfe(idProfeNew);
            }
            if (idSubgrupoNew != null) {
                idSubgrupoNew = em.getReference(idSubgrupoNew.getClass(), idSubgrupoNew.getId());
                horario.setIdSubgrupo(idSubgrupoNew);
            }
            if (idTramoNew != null) {
                idTramoNew = em.getReference(idTramoNew.getClass(), idTramoNew.getId());
                horario.setIdTramo(idTramoNew);
            }
            horario = em.merge(horario);
            if (idAulaOld != null && !idAulaOld.equals(idAulaNew)) {
                idAulaOld.getHorarioCollection().remove(horario);
                idAulaOld = em.merge(idAulaOld);
            }
            if (idAulaNew != null && !idAulaNew.equals(idAulaOld)) {
                idAulaNew.getHorarioCollection().add(horario);
                idAulaNew = em.merge(idAulaNew);
            }
            if (idGrupoOld != null && !idGrupoOld.equals(idGrupoNew)) {
                idGrupoOld.getHorarioCollection().remove(horario);
                idGrupoOld = em.merge(idGrupoOld);
            }
            if (idGrupoNew != null && !idGrupoNew.equals(idGrupoOld)) {
                idGrupoNew.getHorarioCollection().add(horario);
                idGrupoNew = em.merge(idGrupoNew);
            }
            if (idProfeOld != null && !idProfeOld.equals(idProfeNew)) {
                idProfeOld.getHorarioCollection().remove(horario);
                idProfeOld = em.merge(idProfeOld);
            }
            if (idProfeNew != null && !idProfeNew.equals(idProfeOld)) {
                idProfeNew.getHorarioCollection().add(horario);
                idProfeNew = em.merge(idProfeNew);
            }
            if (idSubgrupoOld != null && !idSubgrupoOld.equals(idSubgrupoNew)) {
                idSubgrupoOld.getHorarioCollection().remove(horario);
                idSubgrupoOld = em.merge(idSubgrupoOld);
            }
            if (idSubgrupoNew != null && !idSubgrupoNew.equals(idSubgrupoOld)) {
                idSubgrupoNew.getHorarioCollection().add(horario);
                idSubgrupoNew = em.merge(idSubgrupoNew);
            }
            if (idTramoOld != null && !idTramoOld.equals(idTramoNew)) {
                idTramoOld.getHorarioCollection().remove(horario);
                idTramoOld = em.merge(idTramoOld);
            }
            if (idTramoNew != null && !idTramoNew.equals(idTramoOld)) {
                idTramoNew.getHorarioCollection().add(horario);
                idTramoNew = em.merge(idTramoNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = horario.getId();
                if (findHorario(id) == null) {
                    throw new NonexistentEntityException("The horario with id " + id + " no longer exists.");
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
            Horario horario;
            try {
                horario = em.getReference(Horario.class, id);
                horario.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The horario with id " + id + " no longer exists.", enfe);
            }
            Aula idAula = horario.getIdAula();
            if (idAula != null) {
                idAula.getHorarioCollection().remove(horario);
                idAula = em.merge(idAula);
            }
            Grupo idGrupo = horario.getIdGrupo();
            if (idGrupo != null) {
                idGrupo.getHorarioCollection().remove(horario);
                idGrupo = em.merge(idGrupo);
            }
            Profesor idProfe = horario.getIdProfe();
            if (idProfe != null) {
                idProfe.getHorarioCollection().remove(horario);
                idProfe = em.merge(idProfe);
            }
            Subgrupos idSubgrupo = horario.getIdSubgrupo();
            if (idSubgrupo != null) {
                idSubgrupo.getHorarioCollection().remove(horario);
                idSubgrupo = em.merge(idSubgrupo);
            }
            Tramohorario idTramo = horario.getIdTramo();
            if (idTramo != null) {
                idTramo.getHorarioCollection().remove(horario);
                idTramo = em.merge(idTramo);
            }
            em.remove(horario);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Horario> findHorarioEntities() {
        return findHorarioEntities(true, -1, -1);
    }

    public List<Horario> findHorarioEntities(int maxResults, int firstResult) {
        return findHorarioEntities(false, maxResults, firstResult);
    }

    private List<Horario> findHorarioEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Horario.class));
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

    public Horario findHorario(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Horario.class, id);
        } finally {
            em.close();
        }
    }

    public int getHorarioCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Horario> rt = cq.from(Horario.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
