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
import es.app.gesties.model.Horario;
import java.util.ArrayList;
import java.util.Collection;
import es.app.gesties.model.Reservaaula;
import es.app.gesties.model.Reservacarrosportatiles;
import es.app.gesties.model.Aulaocupada;
import es.app.gesties.model.Llamadasrealizadascasa;
import es.app.gesties.model.Tramohorario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class TramohorarioJpaController implements Serializable {

    public TramohorarioJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Tramohorario tramohorario) {
        if (tramohorario.getHorarioCollection() == null) {
            tramohorario.setHorarioCollection(new ArrayList<Horario>());
        }
        if (tramohorario.getReservaaulaCollection() == null) {
            tramohorario.setReservaaulaCollection(new ArrayList<Reservaaula>());
        }
        if (tramohorario.getReservacarrosportatilesCollection() == null) {
            tramohorario.setReservacarrosportatilesCollection(new ArrayList<Reservacarrosportatiles>());
        }
        if (tramohorario.getAulaocupadaCollection() == null) {
            tramohorario.setAulaocupadaCollection(new ArrayList<Aulaocupada>());
        }
        if (tramohorario.getLlamadasrealizadascasaCollection() == null) {
            tramohorario.setLlamadasrealizadascasaCollection(new ArrayList<Llamadasrealizadascasa>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Collection<Horario> attachedHorarioCollection = new ArrayList<Horario>();
            for (Horario horarioCollectionHorarioToAttach : tramohorario.getHorarioCollection()) {
                horarioCollectionHorarioToAttach = em.getReference(horarioCollectionHorarioToAttach.getClass(), horarioCollectionHorarioToAttach.getId());
                attachedHorarioCollection.add(horarioCollectionHorarioToAttach);
            }
            tramohorario.setHorarioCollection(attachedHorarioCollection);
            Collection<Reservaaula> attachedReservaaulaCollection = new ArrayList<Reservaaula>();
            for (Reservaaula reservaaulaCollectionReservaaulaToAttach : tramohorario.getReservaaulaCollection()) {
                reservaaulaCollectionReservaaulaToAttach = em.getReference(reservaaulaCollectionReservaaulaToAttach.getClass(), reservaaulaCollectionReservaaulaToAttach.getReservaaulaPK());
                attachedReservaaulaCollection.add(reservaaulaCollectionReservaaulaToAttach);
            }
            tramohorario.setReservaaulaCollection(attachedReservaaulaCollection);
            Collection<Reservacarrosportatiles> attachedReservacarrosportatilesCollection = new ArrayList<Reservacarrosportatiles>();
            for (Reservacarrosportatiles reservacarrosportatilesCollectionReservacarrosportatilesToAttach : tramohorario.getReservacarrosportatilesCollection()) {
                reservacarrosportatilesCollectionReservacarrosportatilesToAttach = em.getReference(reservacarrosportatilesCollectionReservacarrosportatilesToAttach.getClass(), reservacarrosportatilesCollectionReservacarrosportatilesToAttach.getId());
                attachedReservacarrosportatilesCollection.add(reservacarrosportatilesCollectionReservacarrosportatilesToAttach);
            }
            tramohorario.setReservacarrosportatilesCollection(attachedReservacarrosportatilesCollection);
            Collection<Aulaocupada> attachedAulaocupadaCollection = new ArrayList<Aulaocupada>();
            for (Aulaocupada aulaocupadaCollectionAulaocupadaToAttach : tramohorario.getAulaocupadaCollection()) {
                aulaocupadaCollectionAulaocupadaToAttach = em.getReference(aulaocupadaCollectionAulaocupadaToAttach.getClass(), aulaocupadaCollectionAulaocupadaToAttach.getAulaocupadaPK());
                attachedAulaocupadaCollection.add(aulaocupadaCollectionAulaocupadaToAttach);
            }
            tramohorario.setAulaocupadaCollection(attachedAulaocupadaCollection);
            Collection<Llamadasrealizadascasa> attachedLlamadasrealizadascasaCollection = new ArrayList<Llamadasrealizadascasa>();
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach : tramohorario.getLlamadasrealizadascasaCollection()) {
                llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach = em.getReference(llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach.getClass(), llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach.getId());
                attachedLlamadasrealizadascasaCollection.add(llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach);
            }
            tramohorario.setLlamadasrealizadascasaCollection(attachedLlamadasrealizadascasaCollection);
            em.persist(tramohorario);
            for (Horario horarioCollectionHorario : tramohorario.getHorarioCollection()) {
                Tramohorario oldIdTramoOfHorarioCollectionHorario = horarioCollectionHorario.getIdTramo();
                horarioCollectionHorario.setIdTramo(tramohorario);
                horarioCollectionHorario = em.merge(horarioCollectionHorario);
                if (oldIdTramoOfHorarioCollectionHorario != null) {
                    oldIdTramoOfHorarioCollectionHorario.getHorarioCollection().remove(horarioCollectionHorario);
                    oldIdTramoOfHorarioCollectionHorario = em.merge(oldIdTramoOfHorarioCollectionHorario);
                }
            }
            for (Reservaaula reservaaulaCollectionReservaaula : tramohorario.getReservaaulaCollection()) {
                Tramohorario oldIdTramoOfReservaaulaCollectionReservaaula = reservaaulaCollectionReservaaula.getIdTramo();
                reservaaulaCollectionReservaaula.setIdTramo(tramohorario);
                reservaaulaCollectionReservaaula = em.merge(reservaaulaCollectionReservaaula);
                if (oldIdTramoOfReservaaulaCollectionReservaaula != null) {
                    oldIdTramoOfReservaaulaCollectionReservaaula.getReservaaulaCollection().remove(reservaaulaCollectionReservaaula);
                    oldIdTramoOfReservaaulaCollectionReservaaula = em.merge(oldIdTramoOfReservaaulaCollectionReservaaula);
                }
            }
            for (Reservacarrosportatiles reservacarrosportatilesCollectionReservacarrosportatiles : tramohorario.getReservacarrosportatilesCollection()) {
                Tramohorario oldIdTramoOfReservacarrosportatilesCollectionReservacarrosportatiles = reservacarrosportatilesCollectionReservacarrosportatiles.getIdTramo();
                reservacarrosportatilesCollectionReservacarrosportatiles.setIdTramo(tramohorario);
                reservacarrosportatilesCollectionReservacarrosportatiles = em.merge(reservacarrosportatilesCollectionReservacarrosportatiles);
                if (oldIdTramoOfReservacarrosportatilesCollectionReservacarrosportatiles != null) {
                    oldIdTramoOfReservacarrosportatilesCollectionReservacarrosportatiles.getReservacarrosportatilesCollection().remove(reservacarrosportatilesCollectionReservacarrosportatiles);
                    oldIdTramoOfReservacarrosportatilesCollectionReservacarrosportatiles = em.merge(oldIdTramoOfReservacarrosportatilesCollectionReservacarrosportatiles);
                }
            }
            for (Aulaocupada aulaocupadaCollectionAulaocupada : tramohorario.getAulaocupadaCollection()) {
                Tramohorario oldIdTramoOfAulaocupadaCollectionAulaocupada = aulaocupadaCollectionAulaocupada.getIdTramo();
                aulaocupadaCollectionAulaocupada.setIdTramo(tramohorario);
                aulaocupadaCollectionAulaocupada = em.merge(aulaocupadaCollectionAulaocupada);
                if (oldIdTramoOfAulaocupadaCollectionAulaocupada != null) {
                    oldIdTramoOfAulaocupadaCollectionAulaocupada.getAulaocupadaCollection().remove(aulaocupadaCollectionAulaocupada);
                    oldIdTramoOfAulaocupadaCollectionAulaocupada = em.merge(oldIdTramoOfAulaocupadaCollectionAulaocupada);
                }
            }
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionLlamadasrealizadascasa : tramohorario.getLlamadasrealizadascasaCollection()) {
                Tramohorario oldIdtramoOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa = llamadasrealizadascasaCollectionLlamadasrealizadascasa.getIdtramo();
                llamadasrealizadascasaCollectionLlamadasrealizadascasa.setIdtramo(tramohorario);
                llamadasrealizadascasaCollectionLlamadasrealizadascasa = em.merge(llamadasrealizadascasaCollectionLlamadasrealizadascasa);
                if (oldIdtramoOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa != null) {
                    oldIdtramoOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa.getLlamadasrealizadascasaCollection().remove(llamadasrealizadascasaCollectionLlamadasrealizadascasa);
                    oldIdtramoOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa = em.merge(oldIdtramoOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Tramohorario tramohorario) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Tramohorario persistentTramohorario = em.find(Tramohorario.class, tramohorario.getId());
            Collection<Horario> horarioCollectionOld = persistentTramohorario.getHorarioCollection();
            Collection<Horario> horarioCollectionNew = tramohorario.getHorarioCollection();
            Collection<Reservaaula> reservaaulaCollectionOld = persistentTramohorario.getReservaaulaCollection();
            Collection<Reservaaula> reservaaulaCollectionNew = tramohorario.getReservaaulaCollection();
            Collection<Reservacarrosportatiles> reservacarrosportatilesCollectionOld = persistentTramohorario.getReservacarrosportatilesCollection();
            Collection<Reservacarrosportatiles> reservacarrosportatilesCollectionNew = tramohorario.getReservacarrosportatilesCollection();
            Collection<Aulaocupada> aulaocupadaCollectionOld = persistentTramohorario.getAulaocupadaCollection();
            Collection<Aulaocupada> aulaocupadaCollectionNew = tramohorario.getAulaocupadaCollection();
            Collection<Llamadasrealizadascasa> llamadasrealizadascasaCollectionOld = persistentTramohorario.getLlamadasrealizadascasaCollection();
            Collection<Llamadasrealizadascasa> llamadasrealizadascasaCollectionNew = tramohorario.getLlamadasrealizadascasaCollection();
            List<String> illegalOrphanMessages = null;
            for (Horario horarioCollectionOldHorario : horarioCollectionOld) {
                if (!horarioCollectionNew.contains(horarioCollectionOldHorario)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Horario " + horarioCollectionOldHorario + " since its idTramo field is not nullable.");
                }
            }
            for (Reservacarrosportatiles reservacarrosportatilesCollectionOldReservacarrosportatiles : reservacarrosportatilesCollectionOld) {
                if (!reservacarrosportatilesCollectionNew.contains(reservacarrosportatilesCollectionOldReservacarrosportatiles)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Reservacarrosportatiles " + reservacarrosportatilesCollectionOldReservacarrosportatiles + " since its idTramo field is not nullable.");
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
            tramohorario.setHorarioCollection(horarioCollectionNew);
            Collection<Reservaaula> attachedReservaaulaCollectionNew = new ArrayList<Reservaaula>();
            for (Reservaaula reservaaulaCollectionNewReservaaulaToAttach : reservaaulaCollectionNew) {
                reservaaulaCollectionNewReservaaulaToAttach = em.getReference(reservaaulaCollectionNewReservaaulaToAttach.getClass(), reservaaulaCollectionNewReservaaulaToAttach.getReservaaulaPK());
                attachedReservaaulaCollectionNew.add(reservaaulaCollectionNewReservaaulaToAttach);
            }
            reservaaulaCollectionNew = attachedReservaaulaCollectionNew;
            tramohorario.setReservaaulaCollection(reservaaulaCollectionNew);
            Collection<Reservacarrosportatiles> attachedReservacarrosportatilesCollectionNew = new ArrayList<Reservacarrosportatiles>();
            for (Reservacarrosportatiles reservacarrosportatilesCollectionNewReservacarrosportatilesToAttach : reservacarrosportatilesCollectionNew) {
                reservacarrosportatilesCollectionNewReservacarrosportatilesToAttach = em.getReference(reservacarrosportatilesCollectionNewReservacarrosportatilesToAttach.getClass(), reservacarrosportatilesCollectionNewReservacarrosportatilesToAttach.getId());
                attachedReservacarrosportatilesCollectionNew.add(reservacarrosportatilesCollectionNewReservacarrosportatilesToAttach);
            }
            reservacarrosportatilesCollectionNew = attachedReservacarrosportatilesCollectionNew;
            tramohorario.setReservacarrosportatilesCollection(reservacarrosportatilesCollectionNew);
            Collection<Aulaocupada> attachedAulaocupadaCollectionNew = new ArrayList<Aulaocupada>();
            for (Aulaocupada aulaocupadaCollectionNewAulaocupadaToAttach : aulaocupadaCollectionNew) {
                aulaocupadaCollectionNewAulaocupadaToAttach = em.getReference(aulaocupadaCollectionNewAulaocupadaToAttach.getClass(), aulaocupadaCollectionNewAulaocupadaToAttach.getAulaocupadaPK());
                attachedAulaocupadaCollectionNew.add(aulaocupadaCollectionNewAulaocupadaToAttach);
            }
            aulaocupadaCollectionNew = attachedAulaocupadaCollectionNew;
            tramohorario.setAulaocupadaCollection(aulaocupadaCollectionNew);
            Collection<Llamadasrealizadascasa> attachedLlamadasrealizadascasaCollectionNew = new ArrayList<Llamadasrealizadascasa>();
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach : llamadasrealizadascasaCollectionNew) {
                llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach = em.getReference(llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach.getClass(), llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach.getId());
                attachedLlamadasrealizadascasaCollectionNew.add(llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach);
            }
            llamadasrealizadascasaCollectionNew = attachedLlamadasrealizadascasaCollectionNew;
            tramohorario.setLlamadasrealizadascasaCollection(llamadasrealizadascasaCollectionNew);
            tramohorario = em.merge(tramohorario);
            for (Horario horarioCollectionNewHorario : horarioCollectionNew) {
                if (!horarioCollectionOld.contains(horarioCollectionNewHorario)) {
                    Tramohorario oldIdTramoOfHorarioCollectionNewHorario = horarioCollectionNewHorario.getIdTramo();
                    horarioCollectionNewHorario.setIdTramo(tramohorario);
                    horarioCollectionNewHorario = em.merge(horarioCollectionNewHorario);
                    if (oldIdTramoOfHorarioCollectionNewHorario != null && !oldIdTramoOfHorarioCollectionNewHorario.equals(tramohorario)) {
                        oldIdTramoOfHorarioCollectionNewHorario.getHorarioCollection().remove(horarioCollectionNewHorario);
                        oldIdTramoOfHorarioCollectionNewHorario = em.merge(oldIdTramoOfHorarioCollectionNewHorario);
                    }
                }
            }
            for (Reservaaula reservaaulaCollectionOldReservaaula : reservaaulaCollectionOld) {
                if (!reservaaulaCollectionNew.contains(reservaaulaCollectionOldReservaaula)) {
                    reservaaulaCollectionOldReservaaula.setIdTramo(null);
                    reservaaulaCollectionOldReservaaula = em.merge(reservaaulaCollectionOldReservaaula);
                }
            }
            for (Reservaaula reservaaulaCollectionNewReservaaula : reservaaulaCollectionNew) {
                if (!reservaaulaCollectionOld.contains(reservaaulaCollectionNewReservaaula)) {
                    Tramohorario oldIdTramoOfReservaaulaCollectionNewReservaaula = reservaaulaCollectionNewReservaaula.getIdTramo();
                    reservaaulaCollectionNewReservaaula.setIdTramo(tramohorario);
                    reservaaulaCollectionNewReservaaula = em.merge(reservaaulaCollectionNewReservaaula);
                    if (oldIdTramoOfReservaaulaCollectionNewReservaaula != null && !oldIdTramoOfReservaaulaCollectionNewReservaaula.equals(tramohorario)) {
                        oldIdTramoOfReservaaulaCollectionNewReservaaula.getReservaaulaCollection().remove(reservaaulaCollectionNewReservaaula);
                        oldIdTramoOfReservaaulaCollectionNewReservaaula = em.merge(oldIdTramoOfReservaaulaCollectionNewReservaaula);
                    }
                }
            }
            for (Reservacarrosportatiles reservacarrosportatilesCollectionNewReservacarrosportatiles : reservacarrosportatilesCollectionNew) {
                if (!reservacarrosportatilesCollectionOld.contains(reservacarrosportatilesCollectionNewReservacarrosportatiles)) {
                    Tramohorario oldIdTramoOfReservacarrosportatilesCollectionNewReservacarrosportatiles = reservacarrosportatilesCollectionNewReservacarrosportatiles.getIdTramo();
                    reservacarrosportatilesCollectionNewReservacarrosportatiles.setIdTramo(tramohorario);
                    reservacarrosportatilesCollectionNewReservacarrosportatiles = em.merge(reservacarrosportatilesCollectionNewReservacarrosportatiles);
                    if (oldIdTramoOfReservacarrosportatilesCollectionNewReservacarrosportatiles != null && !oldIdTramoOfReservacarrosportatilesCollectionNewReservacarrosportatiles.equals(tramohorario)) {
                        oldIdTramoOfReservacarrosportatilesCollectionNewReservacarrosportatiles.getReservacarrosportatilesCollection().remove(reservacarrosportatilesCollectionNewReservacarrosportatiles);
                        oldIdTramoOfReservacarrosportatilesCollectionNewReservacarrosportatiles = em.merge(oldIdTramoOfReservacarrosportatilesCollectionNewReservacarrosportatiles);
                    }
                }
            }
            for (Aulaocupada aulaocupadaCollectionOldAulaocupada : aulaocupadaCollectionOld) {
                if (!aulaocupadaCollectionNew.contains(aulaocupadaCollectionOldAulaocupada)) {
                    aulaocupadaCollectionOldAulaocupada.setIdTramo(null);
                    aulaocupadaCollectionOldAulaocupada = em.merge(aulaocupadaCollectionOldAulaocupada);
                }
            }
            for (Aulaocupada aulaocupadaCollectionNewAulaocupada : aulaocupadaCollectionNew) {
                if (!aulaocupadaCollectionOld.contains(aulaocupadaCollectionNewAulaocupada)) {
                    Tramohorario oldIdTramoOfAulaocupadaCollectionNewAulaocupada = aulaocupadaCollectionNewAulaocupada.getIdTramo();
                    aulaocupadaCollectionNewAulaocupada.setIdTramo(tramohorario);
                    aulaocupadaCollectionNewAulaocupada = em.merge(aulaocupadaCollectionNewAulaocupada);
                    if (oldIdTramoOfAulaocupadaCollectionNewAulaocupada != null && !oldIdTramoOfAulaocupadaCollectionNewAulaocupada.equals(tramohorario)) {
                        oldIdTramoOfAulaocupadaCollectionNewAulaocupada.getAulaocupadaCollection().remove(aulaocupadaCollectionNewAulaocupada);
                        oldIdTramoOfAulaocupadaCollectionNewAulaocupada = em.merge(oldIdTramoOfAulaocupadaCollectionNewAulaocupada);
                    }
                }
            }
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionOldLlamadasrealizadascasa : llamadasrealizadascasaCollectionOld) {
                if (!llamadasrealizadascasaCollectionNew.contains(llamadasrealizadascasaCollectionOldLlamadasrealizadascasa)) {
                    llamadasrealizadascasaCollectionOldLlamadasrealizadascasa.setIdtramo(null);
                    llamadasrealizadascasaCollectionOldLlamadasrealizadascasa = em.merge(llamadasrealizadascasaCollectionOldLlamadasrealizadascasa);
                }
            }
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionNewLlamadasrealizadascasa : llamadasrealizadascasaCollectionNew) {
                if (!llamadasrealizadascasaCollectionOld.contains(llamadasrealizadascasaCollectionNewLlamadasrealizadascasa)) {
                    Tramohorario oldIdtramoOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa = llamadasrealizadascasaCollectionNewLlamadasrealizadascasa.getIdtramo();
                    llamadasrealizadascasaCollectionNewLlamadasrealizadascasa.setIdtramo(tramohorario);
                    llamadasrealizadascasaCollectionNewLlamadasrealizadascasa = em.merge(llamadasrealizadascasaCollectionNewLlamadasrealizadascasa);
                    if (oldIdtramoOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa != null && !oldIdtramoOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa.equals(tramohorario)) {
                        oldIdtramoOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa.getLlamadasrealizadascasaCollection().remove(llamadasrealizadascasaCollectionNewLlamadasrealizadascasa);
                        oldIdtramoOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa = em.merge(oldIdtramoOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = tramohorario.getId();
                if (findTramohorario(id) == null) {
                    throw new NonexistentEntityException("The tramohorario with id " + id + " no longer exists.");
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
            Tramohorario tramohorario;
            try {
                tramohorario = em.getReference(Tramohorario.class, id);
                tramohorario.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The tramohorario with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Horario> horarioCollectionOrphanCheck = tramohorario.getHorarioCollection();
            for (Horario horarioCollectionOrphanCheckHorario : horarioCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Tramohorario (" + tramohorario + ") cannot be destroyed since the Horario " + horarioCollectionOrphanCheckHorario + " in its horarioCollection field has a non-nullable idTramo field.");
            }
            Collection<Reservacarrosportatiles> reservacarrosportatilesCollectionOrphanCheck = tramohorario.getReservacarrosportatilesCollection();
            for (Reservacarrosportatiles reservacarrosportatilesCollectionOrphanCheckReservacarrosportatiles : reservacarrosportatilesCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Tramohorario (" + tramohorario + ") cannot be destroyed since the Reservacarrosportatiles " + reservacarrosportatilesCollectionOrphanCheckReservacarrosportatiles + " in its reservacarrosportatilesCollection field has a non-nullable idTramo field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Collection<Reservaaula> reservaaulaCollection = tramohorario.getReservaaulaCollection();
            for (Reservaaula reservaaulaCollectionReservaaula : reservaaulaCollection) {
                reservaaulaCollectionReservaaula.setIdTramo(null);
                reservaaulaCollectionReservaaula = em.merge(reservaaulaCollectionReservaaula);
            }
            Collection<Aulaocupada> aulaocupadaCollection = tramohorario.getAulaocupadaCollection();
            for (Aulaocupada aulaocupadaCollectionAulaocupada : aulaocupadaCollection) {
                aulaocupadaCollectionAulaocupada.setIdTramo(null);
                aulaocupadaCollectionAulaocupada = em.merge(aulaocupadaCollectionAulaocupada);
            }
            Collection<Llamadasrealizadascasa> llamadasrealizadascasaCollection = tramohorario.getLlamadasrealizadascasaCollection();
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionLlamadasrealizadascasa : llamadasrealizadascasaCollection) {
                llamadasrealizadascasaCollectionLlamadasrealizadascasa.setIdtramo(null);
                llamadasrealizadascasaCollectionLlamadasrealizadascasa = em.merge(llamadasrealizadascasaCollectionLlamadasrealizadascasa);
            }
            em.remove(tramohorario);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Tramohorario> findTramohorarioEntities() {
        return findTramohorarioEntities(true, -1, -1);
    }

    public List<Tramohorario> findTramohorarioEntities(int maxResults, int firstResult) {
        return findTramohorarioEntities(false, maxResults, firstResult);
    }

    private List<Tramohorario> findTramohorarioEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Tramohorario.class));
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

    public Tramohorario findTramohorario(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Tramohorario.class, id);
        } finally {
            em.close();
        }
    }

    public int getTramohorarioCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Tramohorario> rt = cq.from(Tramohorario.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
