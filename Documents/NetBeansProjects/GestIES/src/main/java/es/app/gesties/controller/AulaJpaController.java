/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.controller;

import es.app.gesties.controller.exceptions.IllegalOrphanException;
import es.app.gesties.controller.exceptions.NonexistentEntityException;
import es.app.gesties.model.Aula;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import es.app.gesties.model.Horario;
import java.util.ArrayList;
import java.util.Collection;
import es.app.gesties.model.Reservaaula;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class AulaJpaController implements Serializable {

    public AulaJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Aula aula) {
        if (aula.getHorarioCollection() == null) {
            aula.setHorarioCollection(new ArrayList<Horario>());
        }
        if (aula.getReservaaulaCollection() == null) {
            aula.setReservaaulaCollection(new ArrayList<Reservaaula>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Collection<Horario> attachedHorarioCollection = new ArrayList<Horario>();
            for (Horario horarioCollectionHorarioToAttach : aula.getHorarioCollection()) {
                horarioCollectionHorarioToAttach = em.getReference(horarioCollectionHorarioToAttach.getClass(), horarioCollectionHorarioToAttach.getId());
                attachedHorarioCollection.add(horarioCollectionHorarioToAttach);
            }
            aula.setHorarioCollection(attachedHorarioCollection);
            Collection<Reservaaula> attachedReservaaulaCollection = new ArrayList<Reservaaula>();
            for (Reservaaula reservaaulaCollectionReservaaulaToAttach : aula.getReservaaulaCollection()) {
                reservaaulaCollectionReservaaulaToAttach = em.getReference(reservaaulaCollectionReservaaulaToAttach.getClass(), reservaaulaCollectionReservaaulaToAttach.getReservaaulaPK());
                attachedReservaaulaCollection.add(reservaaulaCollectionReservaaulaToAttach);
            }
            aula.setReservaaulaCollection(attachedReservaaulaCollection);
            em.persist(aula);
            for (Horario horarioCollectionHorario : aula.getHorarioCollection()) {
                Aula oldIdAulaOfHorarioCollectionHorario = horarioCollectionHorario.getIdAula();
                horarioCollectionHorario.setIdAula(aula);
                horarioCollectionHorario = em.merge(horarioCollectionHorario);
                if (oldIdAulaOfHorarioCollectionHorario != null) {
                    oldIdAulaOfHorarioCollectionHorario.getHorarioCollection().remove(horarioCollectionHorario);
                    oldIdAulaOfHorarioCollectionHorario = em.merge(oldIdAulaOfHorarioCollectionHorario);
                }
            }
            for (Reservaaula reservaaulaCollectionReservaaula : aula.getReservaaulaCollection()) {
                Aula oldAulaOfReservaaulaCollectionReservaaula = reservaaulaCollectionReservaaula.getAula();
                reservaaulaCollectionReservaaula.setAula(aula);
                reservaaulaCollectionReservaaula = em.merge(reservaaulaCollectionReservaaula);
                if (oldAulaOfReservaaulaCollectionReservaaula != null) {
                    oldAulaOfReservaaulaCollectionReservaaula.getReservaaulaCollection().remove(reservaaulaCollectionReservaaula);
                    oldAulaOfReservaaulaCollectionReservaaula = em.merge(oldAulaOfReservaaulaCollectionReservaaula);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Aula aula) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Aula persistentAula = em.find(Aula.class, aula.getId());
            Collection<Horario> horarioCollectionOld = persistentAula.getHorarioCollection();
            Collection<Horario> horarioCollectionNew = aula.getHorarioCollection();
            Collection<Reservaaula> reservaaulaCollectionOld = persistentAula.getReservaaulaCollection();
            Collection<Reservaaula> reservaaulaCollectionNew = aula.getReservaaulaCollection();
            List<String> illegalOrphanMessages = null;
            for (Horario horarioCollectionOldHorario : horarioCollectionOld) {
                if (!horarioCollectionNew.contains(horarioCollectionOldHorario)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Horario " + horarioCollectionOldHorario + " since its idAula field is not nullable.");
                }
            }
            for (Reservaaula reservaaulaCollectionOldReservaaula : reservaaulaCollectionOld) {
                if (!reservaaulaCollectionNew.contains(reservaaulaCollectionOldReservaaula)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Reservaaula " + reservaaulaCollectionOldReservaaula + " since its aula field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Collection<Horario> attachedHorarioCollectionNew = new ArrayList<Horario>();
            for (Horario horarioCollectionNewHorarioToAttach : horarioCollectionNew) {
                horarioCollectionNewHorarioToAttach = em.getReference(horarioCollectionNewHorarioToAttach.getClass(), horarioCollectionNewHorarioToAttach.getId());
                attachedHorarioCollectionNew.add(horarioCollectionNewHorarioToAttach);
            }
            horarioCollectionNew = attachedHorarioCollectionNew;
            aula.setHorarioCollection(horarioCollectionNew);
            Collection<Reservaaula> attachedReservaaulaCollectionNew = new ArrayList<Reservaaula>();
            for (Reservaaula reservaaulaCollectionNewReservaaulaToAttach : reservaaulaCollectionNew) {
                reservaaulaCollectionNewReservaaulaToAttach = em.getReference(reservaaulaCollectionNewReservaaulaToAttach.getClass(), reservaaulaCollectionNewReservaaulaToAttach.getReservaaulaPK());
                attachedReservaaulaCollectionNew.add(reservaaulaCollectionNewReservaaulaToAttach);
            }
            reservaaulaCollectionNew = attachedReservaaulaCollectionNew;
            aula.setReservaaulaCollection(reservaaulaCollectionNew);
            aula = em.merge(aula);
            for (Horario horarioCollectionNewHorario : horarioCollectionNew) {
                if (!horarioCollectionOld.contains(horarioCollectionNewHorario)) {
                    Aula oldIdAulaOfHorarioCollectionNewHorario = horarioCollectionNewHorario.getIdAula();
                    horarioCollectionNewHorario.setIdAula(aula);
                    horarioCollectionNewHorario = em.merge(horarioCollectionNewHorario);
                    if (oldIdAulaOfHorarioCollectionNewHorario != null && !oldIdAulaOfHorarioCollectionNewHorario.equals(aula)) {
                        oldIdAulaOfHorarioCollectionNewHorario.getHorarioCollection().remove(horarioCollectionNewHorario);
                        oldIdAulaOfHorarioCollectionNewHorario = em.merge(oldIdAulaOfHorarioCollectionNewHorario);
                    }
                }
            }
            for (Reservaaula reservaaulaCollectionNewReservaaula : reservaaulaCollectionNew) {
                if (!reservaaulaCollectionOld.contains(reservaaulaCollectionNewReservaaula)) {
                    Aula oldAulaOfReservaaulaCollectionNewReservaaula = reservaaulaCollectionNewReservaaula.getAula();
                    reservaaulaCollectionNewReservaaula.setAula(aula);
                    reservaaulaCollectionNewReservaaula = em.merge(reservaaulaCollectionNewReservaaula);
                    if (oldAulaOfReservaaulaCollectionNewReservaaula != null && !oldAulaOfReservaaulaCollectionNewReservaaula.equals(aula)) {
                        oldAulaOfReservaaulaCollectionNewReservaaula.getReservaaulaCollection().remove(reservaaulaCollectionNewReservaaula);
                        oldAulaOfReservaaulaCollectionNewReservaaula = em.merge(oldAulaOfReservaaulaCollectionNewReservaaula);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = aula.getId();
                if (findAula(id) == null) {
                    throw new NonexistentEntityException("The aula with id " + id + " no longer exists.");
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
            Aula aula;
            try {
                aula = em.getReference(Aula.class, id);
                aula.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The aula with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Horario> horarioCollectionOrphanCheck = aula.getHorarioCollection();
            for (Horario horarioCollectionOrphanCheckHorario : horarioCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Aula (" + aula + ") cannot be destroyed since the Horario " + horarioCollectionOrphanCheckHorario + " in its horarioCollection field has a non-nullable idAula field.");
            }
            Collection<Reservaaula> reservaaulaCollectionOrphanCheck = aula.getReservaaulaCollection();
            for (Reservaaula reservaaulaCollectionOrphanCheckReservaaula : reservaaulaCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Aula (" + aula + ") cannot be destroyed since the Reservaaula " + reservaaulaCollectionOrphanCheckReservaaula + " in its reservaaulaCollection field has a non-nullable aula field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            em.remove(aula);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Aula> findAulaEntities() {
        return findAulaEntities(true, -1, -1);
    }

    public List<Aula> findAulaEntities(int maxResults, int firstResult) {
        return findAulaEntities(false, maxResults, firstResult);
    }

    private List<Aula> findAulaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Aula.class));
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

    public Aula findAula(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Aula.class, id);
        } finally {
            em.close();
        }
    }

    public int getAulaCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Aula> rt = cq.from(Aula.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
