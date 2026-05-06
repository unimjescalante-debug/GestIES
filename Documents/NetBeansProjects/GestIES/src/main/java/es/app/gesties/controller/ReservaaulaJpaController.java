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
import es.app.gesties.model.Aula;
import es.app.gesties.model.Profesor;
import es.app.gesties.model.Reservaaula;
import es.app.gesties.model.ReservaaulaPK;
import es.app.gesties.model.Tramohorario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class ReservaaulaJpaController implements Serializable {

    public ReservaaulaJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Reservaaula reservaaula) throws PreexistingEntityException, Exception {
        if (reservaaula.getReservaaulaPK() == null) {
            reservaaula.setReservaaulaPK(new ReservaaulaPK());
        }
        reservaaula.getReservaaulaPK().setIdAula(reservaaula.getAula().getId());
        reservaaula.getReservaaulaPK().setIdProfe(reservaaula.getProfesor().getId());
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Aula aula = reservaaula.getAula();
            if (aula != null) {
                aula = em.getReference(aula.getClass(), aula.getId());
                reservaaula.setAula(aula);
            }
            Profesor profesor = reservaaula.getProfesor();
            if (profesor != null) {
                profesor = em.getReference(profesor.getClass(), profesor.getId());
                reservaaula.setProfesor(profesor);
            }
            Tramohorario idTramo = reservaaula.getIdTramo();
            if (idTramo != null) {
                idTramo = em.getReference(idTramo.getClass(), idTramo.getId());
                reservaaula.setIdTramo(idTramo);
            }
            em.persist(reservaaula);
            if (aula != null) {
                aula.getReservaaulaCollection().add(reservaaula);
                aula = em.merge(aula);
            }
            if (profesor != null) {
                profesor.getReservaaulaCollection().add(reservaaula);
                profesor = em.merge(profesor);
            }
            if (idTramo != null) {
                idTramo.getReservaaulaCollection().add(reservaaula);
                idTramo = em.merge(idTramo);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findReservaaula(reservaaula.getReservaaulaPK()) != null) {
                throw new PreexistingEntityException("Reservaaula " + reservaaula + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Reservaaula reservaaula) throws NonexistentEntityException, Exception {
        reservaaula.getReservaaulaPK().setIdAula(reservaaula.getAula().getId());
        reservaaula.getReservaaulaPK().setIdProfe(reservaaula.getProfesor().getId());
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Reservaaula persistentReservaaula = em.find(Reservaaula.class, reservaaula.getReservaaulaPK());
            Aula aulaOld = persistentReservaaula.getAula();
            Aula aulaNew = reservaaula.getAula();
            Profesor profesorOld = persistentReservaaula.getProfesor();
            Profesor profesorNew = reservaaula.getProfesor();
            Tramohorario idTramoOld = persistentReservaaula.getIdTramo();
            Tramohorario idTramoNew = reservaaula.getIdTramo();
            if (aulaNew != null) {
                aulaNew = em.getReference(aulaNew.getClass(), aulaNew.getId());
                reservaaula.setAula(aulaNew);
            }
            if (profesorNew != null) {
                profesorNew = em.getReference(profesorNew.getClass(), profesorNew.getId());
                reservaaula.setProfesor(profesorNew);
            }
            if (idTramoNew != null) {
                idTramoNew = em.getReference(idTramoNew.getClass(), idTramoNew.getId());
                reservaaula.setIdTramo(idTramoNew);
            }
            reservaaula = em.merge(reservaaula);
            if (aulaOld != null && !aulaOld.equals(aulaNew)) {
                aulaOld.getReservaaulaCollection().remove(reservaaula);
                aulaOld = em.merge(aulaOld);
            }
            if (aulaNew != null && !aulaNew.equals(aulaOld)) {
                aulaNew.getReservaaulaCollection().add(reservaaula);
                aulaNew = em.merge(aulaNew);
            }
            if (profesorOld != null && !profesorOld.equals(profesorNew)) {
                profesorOld.getReservaaulaCollection().remove(reservaaula);
                profesorOld = em.merge(profesorOld);
            }
            if (profesorNew != null && !profesorNew.equals(profesorOld)) {
                profesorNew.getReservaaulaCollection().add(reservaaula);
                profesorNew = em.merge(profesorNew);
            }
            if (idTramoOld != null && !idTramoOld.equals(idTramoNew)) {
                idTramoOld.getReservaaulaCollection().remove(reservaaula);
                idTramoOld = em.merge(idTramoOld);
            }
            if (idTramoNew != null && !idTramoNew.equals(idTramoOld)) {
                idTramoNew.getReservaaulaCollection().add(reservaaula);
                idTramoNew = em.merge(idTramoNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                ReservaaulaPK id = reservaaula.getReservaaulaPK();
                if (findReservaaula(id) == null) {
                    throw new NonexistentEntityException("The reservaaula with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(ReservaaulaPK id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Reservaaula reservaaula;
            try {
                reservaaula = em.getReference(Reservaaula.class, id);
                reservaaula.getReservaaulaPK();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The reservaaula with id " + id + " no longer exists.", enfe);
            }
            Aula aula = reservaaula.getAula();
            if (aula != null) {
                aula.getReservaaulaCollection().remove(reservaaula);
                aula = em.merge(aula);
            }
            Profesor profesor = reservaaula.getProfesor();
            if (profesor != null) {
                profesor.getReservaaulaCollection().remove(reservaaula);
                profesor = em.merge(profesor);
            }
            Tramohorario idTramo = reservaaula.getIdTramo();
            if (idTramo != null) {
                idTramo.getReservaaulaCollection().remove(reservaaula);
                idTramo = em.merge(idTramo);
            }
            em.remove(reservaaula);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Reservaaula> findReservaaulaEntities() {
        return findReservaaulaEntities(true, -1, -1);
    }

    public List<Reservaaula> findReservaaulaEntities(int maxResults, int firstResult) {
        return findReservaaulaEntities(false, maxResults, firstResult);
    }

    private List<Reservaaula> findReservaaulaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Reservaaula.class));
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

    public Reservaaula findReservaaula(ReservaaulaPK id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Reservaaula.class, id);
        } finally {
            em.close();
        }
    }

    public int getReservaaulaCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Reservaaula> rt = cq.from(Reservaaula.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
