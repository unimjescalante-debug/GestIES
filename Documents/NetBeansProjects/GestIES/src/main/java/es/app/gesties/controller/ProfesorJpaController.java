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
import es.app.gesties.model.Profesor;
import es.app.gesties.model.Horario;
import java.util.ArrayList;
import java.util.Collection;
import es.app.gesties.model.Convenio;
import es.app.gesties.model.Grupo;
import es.app.gesties.model.Partedisciplina;
import es.app.gesties.model.Reservaaula;
import es.app.gesties.model.Reservacarrosportatiles;
import es.app.gesties.model.Seguimientopracticas;
import es.app.gesties.model.Llamadasrealizadascasa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class ProfesorJpaController implements Serializable {

    public ProfesorJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Profesor profesor) {
        if (profesor.getHorarioCollection() == null) {
            profesor.setHorarioCollection(new ArrayList<Horario>());
        }
        if (profesor.getConvenioCollection() == null) {
            profesor.setConvenioCollection(new ArrayList<Convenio>());
        }
        if (profesor.getGrupoCollection() == null) {
            profesor.setGrupoCollection(new ArrayList<Grupo>());
        }
        if (profesor.getProfesorCollection() == null) {
            profesor.setProfesorCollection(new ArrayList<Profesor>());
        }
        if (profesor.getPartedisciplinaCollection() == null) {
            profesor.setPartedisciplinaCollection(new ArrayList<Partedisciplina>());
        }
        if (profesor.getReservaaulaCollection() == null) {
            profesor.setReservaaulaCollection(new ArrayList<Reservaaula>());
        }
        if (profesor.getReservacarrosportatilesCollection() == null) {
            profesor.setReservacarrosportatilesCollection(new ArrayList<Reservacarrosportatiles>());
        }
        if (profesor.getSeguimientopracticasCollection() == null) {
            profesor.setSeguimientopracticasCollection(new ArrayList<Seguimientopracticas>());
        }
        if (profesor.getLlamadasrealizadascasaCollection() == null) {
            profesor.setLlamadasrealizadascasaCollection(new ArrayList<Llamadasrealizadascasa>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Profesor idSustituto = profesor.getIdSustituto();
            if (idSustituto != null) {
                idSustituto = em.getReference(idSustituto.getClass(), idSustituto.getId());
                profesor.setIdSustituto(idSustituto);
            }
            Collection<Horario> attachedHorarioCollection = new ArrayList<Horario>();
            for (Horario horarioCollectionHorarioToAttach : profesor.getHorarioCollection()) {
                horarioCollectionHorarioToAttach = em.getReference(horarioCollectionHorarioToAttach.getClass(), horarioCollectionHorarioToAttach.getId());
                attachedHorarioCollection.add(horarioCollectionHorarioToAttach);
            }
            profesor.setHorarioCollection(attachedHorarioCollection);
            Collection<Convenio> attachedConvenioCollection = new ArrayList<Convenio>();
            for (Convenio convenioCollectionConvenioToAttach : profesor.getConvenioCollection()) {
                convenioCollectionConvenioToAttach = em.getReference(convenioCollectionConvenioToAttach.getClass(), convenioCollectionConvenioToAttach.getId());
                attachedConvenioCollection.add(convenioCollectionConvenioToAttach);
            }
            profesor.setConvenioCollection(attachedConvenioCollection);
            Collection<Grupo> attachedGrupoCollection = new ArrayList<Grupo>();
            for (Grupo grupoCollectionGrupoToAttach : profesor.getGrupoCollection()) {
                grupoCollectionGrupoToAttach = em.getReference(grupoCollectionGrupoToAttach.getClass(), grupoCollectionGrupoToAttach.getId());
                attachedGrupoCollection.add(grupoCollectionGrupoToAttach);
            }
            profesor.setGrupoCollection(attachedGrupoCollection);
            Collection<Profesor> attachedProfesorCollection = new ArrayList<Profesor>();
            for (Profesor profesorCollectionProfesorToAttach : profesor.getProfesorCollection()) {
                profesorCollectionProfesorToAttach = em.getReference(profesorCollectionProfesorToAttach.getClass(), profesorCollectionProfesorToAttach.getId());
                attachedProfesorCollection.add(profesorCollectionProfesorToAttach);
            }
            profesor.setProfesorCollection(attachedProfesorCollection);
            Collection<Partedisciplina> attachedPartedisciplinaCollection = new ArrayList<Partedisciplina>();
            for (Partedisciplina partedisciplinaCollectionPartedisciplinaToAttach : profesor.getPartedisciplinaCollection()) {
                partedisciplinaCollectionPartedisciplinaToAttach = em.getReference(partedisciplinaCollectionPartedisciplinaToAttach.getClass(), partedisciplinaCollectionPartedisciplinaToAttach.getId());
                attachedPartedisciplinaCollection.add(partedisciplinaCollectionPartedisciplinaToAttach);
            }
            profesor.setPartedisciplinaCollection(attachedPartedisciplinaCollection);
            Collection<Reservaaula> attachedReservaaulaCollection = new ArrayList<Reservaaula>();
            for (Reservaaula reservaaulaCollectionReservaaulaToAttach : profesor.getReservaaulaCollection()) {
                reservaaulaCollectionReservaaulaToAttach = em.getReference(reservaaulaCollectionReservaaulaToAttach.getClass(), reservaaulaCollectionReservaaulaToAttach.getReservaaulaPK());
                attachedReservaaulaCollection.add(reservaaulaCollectionReservaaulaToAttach);
            }
            profesor.setReservaaulaCollection(attachedReservaaulaCollection);
            Collection<Reservacarrosportatiles> attachedReservacarrosportatilesCollection = new ArrayList<Reservacarrosportatiles>();
            for (Reservacarrosportatiles reservacarrosportatilesCollectionReservacarrosportatilesToAttach : profesor.getReservacarrosportatilesCollection()) {
                reservacarrosportatilesCollectionReservacarrosportatilesToAttach = em.getReference(reservacarrosportatilesCollectionReservacarrosportatilesToAttach.getClass(), reservacarrosportatilesCollectionReservacarrosportatilesToAttach.getId());
                attachedReservacarrosportatilesCollection.add(reservacarrosportatilesCollectionReservacarrosportatilesToAttach);
            }
            profesor.setReservacarrosportatilesCollection(attachedReservacarrosportatilesCollection);
            Collection<Seguimientopracticas> attachedSeguimientopracticasCollection = new ArrayList<Seguimientopracticas>();
            for (Seguimientopracticas seguimientopracticasCollectionSeguimientopracticasToAttach : profesor.getSeguimientopracticasCollection()) {
                seguimientopracticasCollectionSeguimientopracticasToAttach = em.getReference(seguimientopracticasCollectionSeguimientopracticasToAttach.getClass(), seguimientopracticasCollectionSeguimientopracticasToAttach.getId());
                attachedSeguimientopracticasCollection.add(seguimientopracticasCollectionSeguimientopracticasToAttach);
            }
            profesor.setSeguimientopracticasCollection(attachedSeguimientopracticasCollection);
            Collection<Llamadasrealizadascasa> attachedLlamadasrealizadascasaCollection = new ArrayList<Llamadasrealizadascasa>();
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach : profesor.getLlamadasrealizadascasaCollection()) {
                llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach = em.getReference(llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach.getClass(), llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach.getId());
                attachedLlamadasrealizadascasaCollection.add(llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach);
            }
            profesor.setLlamadasrealizadascasaCollection(attachedLlamadasrealizadascasaCollection);
            em.persist(profesor);
            if (idSustituto != null) {
                idSustituto.getProfesorCollection().add(profesor);
                idSustituto = em.merge(idSustituto);
            }
            for (Horario horarioCollectionHorario : profesor.getHorarioCollection()) {
                Profesor oldIdProfeOfHorarioCollectionHorario = horarioCollectionHorario.getIdProfe();
                horarioCollectionHorario.setIdProfe(profesor);
                horarioCollectionHorario = em.merge(horarioCollectionHorario);
                if (oldIdProfeOfHorarioCollectionHorario != null) {
                    oldIdProfeOfHorarioCollectionHorario.getHorarioCollection().remove(horarioCollectionHorario);
                    oldIdProfeOfHorarioCollectionHorario = em.merge(oldIdProfeOfHorarioCollectionHorario);
                }
            }
            for (Convenio convenioCollectionConvenio : profesor.getConvenioCollection()) {
                Profesor oldIdProfeOfConvenioCollectionConvenio = convenioCollectionConvenio.getIdProfe();
                convenioCollectionConvenio.setIdProfe(profesor);
                convenioCollectionConvenio = em.merge(convenioCollectionConvenio);
                if (oldIdProfeOfConvenioCollectionConvenio != null) {
                    oldIdProfeOfConvenioCollectionConvenio.getConvenioCollection().remove(convenioCollectionConvenio);
                    oldIdProfeOfConvenioCollectionConvenio = em.merge(oldIdProfeOfConvenioCollectionConvenio);
                }
            }
            for (Grupo grupoCollectionGrupo : profesor.getGrupoCollection()) {
                Profesor oldIdTutorOfGrupoCollectionGrupo = grupoCollectionGrupo.getIdTutor();
                grupoCollectionGrupo.setIdTutor(profesor);
                grupoCollectionGrupo = em.merge(grupoCollectionGrupo);
                if (oldIdTutorOfGrupoCollectionGrupo != null) {
                    oldIdTutorOfGrupoCollectionGrupo.getGrupoCollection().remove(grupoCollectionGrupo);
                    oldIdTutorOfGrupoCollectionGrupo = em.merge(oldIdTutorOfGrupoCollectionGrupo);
                }
            }
            for (Profesor profesorCollectionProfesor : profesor.getProfesorCollection()) {
                Profesor oldIdSustitutoOfProfesorCollectionProfesor = profesorCollectionProfesor.getIdSustituto();
                profesorCollectionProfesor.setIdSustituto(profesor);
                profesorCollectionProfesor = em.merge(profesorCollectionProfesor);
                if (oldIdSustitutoOfProfesorCollectionProfesor != null) {
                    oldIdSustitutoOfProfesorCollectionProfesor.getProfesorCollection().remove(profesorCollectionProfesor);
                    oldIdSustitutoOfProfesorCollectionProfesor = em.merge(oldIdSustitutoOfProfesorCollectionProfesor);
                }
            }
            for (Partedisciplina partedisciplinaCollectionPartedisciplina : profesor.getPartedisciplinaCollection()) {
                Profesor oldIdProfesorOfPartedisciplinaCollectionPartedisciplina = partedisciplinaCollectionPartedisciplina.getIdProfesor();
                partedisciplinaCollectionPartedisciplina.setIdProfesor(profesor);
                partedisciplinaCollectionPartedisciplina = em.merge(partedisciplinaCollectionPartedisciplina);
                if (oldIdProfesorOfPartedisciplinaCollectionPartedisciplina != null) {
                    oldIdProfesorOfPartedisciplinaCollectionPartedisciplina.getPartedisciplinaCollection().remove(partedisciplinaCollectionPartedisciplina);
                    oldIdProfesorOfPartedisciplinaCollectionPartedisciplina = em.merge(oldIdProfesorOfPartedisciplinaCollectionPartedisciplina);
                }
            }
            for (Reservaaula reservaaulaCollectionReservaaula : profesor.getReservaaulaCollection()) {
                Profesor oldProfesorOfReservaaulaCollectionReservaaula = reservaaulaCollectionReservaaula.getProfesor();
                reservaaulaCollectionReservaaula.setProfesor(profesor);
                reservaaulaCollectionReservaaula = em.merge(reservaaulaCollectionReservaaula);
                if (oldProfesorOfReservaaulaCollectionReservaaula != null) {
                    oldProfesorOfReservaaulaCollectionReservaaula.getReservaaulaCollection().remove(reservaaulaCollectionReservaaula);
                    oldProfesorOfReservaaulaCollectionReservaaula = em.merge(oldProfesorOfReservaaulaCollectionReservaaula);
                }
            }
            for (Reservacarrosportatiles reservacarrosportatilesCollectionReservacarrosportatiles : profesor.getReservacarrosportatilesCollection()) {
                Profesor oldIdProfeOfReservacarrosportatilesCollectionReservacarrosportatiles = reservacarrosportatilesCollectionReservacarrosportatiles.getIdProfe();
                reservacarrosportatilesCollectionReservacarrosportatiles.setIdProfe(profesor);
                reservacarrosportatilesCollectionReservacarrosportatiles = em.merge(reservacarrosportatilesCollectionReservacarrosportatiles);
                if (oldIdProfeOfReservacarrosportatilesCollectionReservacarrosportatiles != null) {
                    oldIdProfeOfReservacarrosportatilesCollectionReservacarrosportatiles.getReservacarrosportatilesCollection().remove(reservacarrosportatilesCollectionReservacarrosportatiles);
                    oldIdProfeOfReservacarrosportatilesCollectionReservacarrosportatiles = em.merge(oldIdProfeOfReservacarrosportatilesCollectionReservacarrosportatiles);
                }
            }
            for (Seguimientopracticas seguimientopracticasCollectionSeguimientopracticas : profesor.getSeguimientopracticasCollection()) {
                Profesor oldIdProfeOfSeguimientopracticasCollectionSeguimientopracticas = seguimientopracticasCollectionSeguimientopracticas.getIdProfe();
                seguimientopracticasCollectionSeguimientopracticas.setIdProfe(profesor);
                seguimientopracticasCollectionSeguimientopracticas = em.merge(seguimientopracticasCollectionSeguimientopracticas);
                if (oldIdProfeOfSeguimientopracticasCollectionSeguimientopracticas != null) {
                    oldIdProfeOfSeguimientopracticasCollectionSeguimientopracticas.getSeguimientopracticasCollection().remove(seguimientopracticasCollectionSeguimientopracticas);
                    oldIdProfeOfSeguimientopracticasCollectionSeguimientopracticas = em.merge(oldIdProfeOfSeguimientopracticasCollectionSeguimientopracticas);
                }
            }
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionLlamadasrealizadascasa : profesor.getLlamadasrealizadascasaCollection()) {
                Profesor oldIdProfeOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa = llamadasrealizadascasaCollectionLlamadasrealizadascasa.getIdProfe();
                llamadasrealizadascasaCollectionLlamadasrealizadascasa.setIdProfe(profesor);
                llamadasrealizadascasaCollectionLlamadasrealizadascasa = em.merge(llamadasrealizadascasaCollectionLlamadasrealizadascasa);
                if (oldIdProfeOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa != null) {
                    oldIdProfeOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa.getLlamadasrealizadascasaCollection().remove(llamadasrealizadascasaCollectionLlamadasrealizadascasa);
                    oldIdProfeOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa = em.merge(oldIdProfeOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Profesor profesor) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Profesor persistentProfesor = em.find(Profesor.class, profesor.getId());
            Profesor idSustitutoOld = persistentProfesor.getIdSustituto();
            Profesor idSustitutoNew = profesor.getIdSustituto();
            Collection<Horario> horarioCollectionOld = persistentProfesor.getHorarioCollection();
            Collection<Horario> horarioCollectionNew = profesor.getHorarioCollection();
            Collection<Convenio> convenioCollectionOld = persistentProfesor.getConvenioCollection();
            Collection<Convenio> convenioCollectionNew = profesor.getConvenioCollection();
            Collection<Grupo> grupoCollectionOld = persistentProfesor.getGrupoCollection();
            Collection<Grupo> grupoCollectionNew = profesor.getGrupoCollection();
            Collection<Profesor> profesorCollectionOld = persistentProfesor.getProfesorCollection();
            Collection<Profesor> profesorCollectionNew = profesor.getProfesorCollection();
            Collection<Partedisciplina> partedisciplinaCollectionOld = persistentProfesor.getPartedisciplinaCollection();
            Collection<Partedisciplina> partedisciplinaCollectionNew = profesor.getPartedisciplinaCollection();
            Collection<Reservaaula> reservaaulaCollectionOld = persistentProfesor.getReservaaulaCollection();
            Collection<Reservaaula> reservaaulaCollectionNew = profesor.getReservaaulaCollection();
            Collection<Reservacarrosportatiles> reservacarrosportatilesCollectionOld = persistentProfesor.getReservacarrosportatilesCollection();
            Collection<Reservacarrosportatiles> reservacarrosportatilesCollectionNew = profesor.getReservacarrosportatilesCollection();
            Collection<Seguimientopracticas> seguimientopracticasCollectionOld = persistentProfesor.getSeguimientopracticasCollection();
            Collection<Seguimientopracticas> seguimientopracticasCollectionNew = profesor.getSeguimientopracticasCollection();
            Collection<Llamadasrealizadascasa> llamadasrealizadascasaCollectionOld = persistentProfesor.getLlamadasrealizadascasaCollection();
            Collection<Llamadasrealizadascasa> llamadasrealizadascasaCollectionNew = profesor.getLlamadasrealizadascasaCollection();
            List<String> illegalOrphanMessages = null;
            for (Horario horarioCollectionOldHorario : horarioCollectionOld) {
                if (!horarioCollectionNew.contains(horarioCollectionOldHorario)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Horario " + horarioCollectionOldHorario + " since its idProfe field is not nullable.");
                }
            }
            for (Partedisciplina partedisciplinaCollectionOldPartedisciplina : partedisciplinaCollectionOld) {
                if (!partedisciplinaCollectionNew.contains(partedisciplinaCollectionOldPartedisciplina)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Partedisciplina " + partedisciplinaCollectionOldPartedisciplina + " since its idProfesor field is not nullable.");
                }
            }
            for (Reservaaula reservaaulaCollectionOldReservaaula : reservaaulaCollectionOld) {
                if (!reservaaulaCollectionNew.contains(reservaaulaCollectionOldReservaaula)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Reservaaula " + reservaaulaCollectionOldReservaaula + " since its profesor field is not nullable.");
                }
            }
            for (Reservacarrosportatiles reservacarrosportatilesCollectionOldReservacarrosportatiles : reservacarrosportatilesCollectionOld) {
                if (!reservacarrosportatilesCollectionNew.contains(reservacarrosportatilesCollectionOldReservacarrosportatiles)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Reservacarrosportatiles " + reservacarrosportatilesCollectionOldReservacarrosportatiles + " since its idProfe field is not nullable.");
                }
            }
            for (Seguimientopracticas seguimientopracticasCollectionOldSeguimientopracticas : seguimientopracticasCollectionOld) {
                if (!seguimientopracticasCollectionNew.contains(seguimientopracticasCollectionOldSeguimientopracticas)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Seguimientopracticas " + seguimientopracticasCollectionOldSeguimientopracticas + " since its idProfe field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idSustitutoNew != null) {
                idSustitutoNew = em.getReference(idSustitutoNew.getClass(), idSustitutoNew.getId());
                profesor.setIdSustituto(idSustitutoNew);
            }
            Collection<Horario> attachedHorarioCollectionNew = new ArrayList<Horario>();
            for (Horario horarioCollectionNewHorarioToAttach : horarioCollectionNew) {
                horarioCollectionNewHorarioToAttach = em.getReference(horarioCollectionNewHorarioToAttach.getClass(), horarioCollectionNewHorarioToAttach.getId());
                attachedHorarioCollectionNew.add(horarioCollectionNewHorarioToAttach);
            }
            horarioCollectionNew = attachedHorarioCollectionNew;
            profesor.setHorarioCollection(horarioCollectionNew);
            Collection<Convenio> attachedConvenioCollectionNew = new ArrayList<Convenio>();
            for (Convenio convenioCollectionNewConvenioToAttach : convenioCollectionNew) {
                convenioCollectionNewConvenioToAttach = em.getReference(convenioCollectionNewConvenioToAttach.getClass(), convenioCollectionNewConvenioToAttach.getId());
                attachedConvenioCollectionNew.add(convenioCollectionNewConvenioToAttach);
            }
            convenioCollectionNew = attachedConvenioCollectionNew;
            profesor.setConvenioCollection(convenioCollectionNew);
            Collection<Grupo> attachedGrupoCollectionNew = new ArrayList<Grupo>();
            for (Grupo grupoCollectionNewGrupoToAttach : grupoCollectionNew) {
                grupoCollectionNewGrupoToAttach = em.getReference(grupoCollectionNewGrupoToAttach.getClass(), grupoCollectionNewGrupoToAttach.getId());
                attachedGrupoCollectionNew.add(grupoCollectionNewGrupoToAttach);
            }
            grupoCollectionNew = attachedGrupoCollectionNew;
            profesor.setGrupoCollection(grupoCollectionNew);
            Collection<Profesor> attachedProfesorCollectionNew = new ArrayList<Profesor>();
            for (Profesor profesorCollectionNewProfesorToAttach : profesorCollectionNew) {
                profesorCollectionNewProfesorToAttach = em.getReference(profesorCollectionNewProfesorToAttach.getClass(), profesorCollectionNewProfesorToAttach.getId());
                attachedProfesorCollectionNew.add(profesorCollectionNewProfesorToAttach);
            }
            profesorCollectionNew = attachedProfesorCollectionNew;
            profesor.setProfesorCollection(profesorCollectionNew);
            Collection<Partedisciplina> attachedPartedisciplinaCollectionNew = new ArrayList<Partedisciplina>();
            for (Partedisciplina partedisciplinaCollectionNewPartedisciplinaToAttach : partedisciplinaCollectionNew) {
                partedisciplinaCollectionNewPartedisciplinaToAttach = em.getReference(partedisciplinaCollectionNewPartedisciplinaToAttach.getClass(), partedisciplinaCollectionNewPartedisciplinaToAttach.getId());
                attachedPartedisciplinaCollectionNew.add(partedisciplinaCollectionNewPartedisciplinaToAttach);
            }
            partedisciplinaCollectionNew = attachedPartedisciplinaCollectionNew;
            profesor.setPartedisciplinaCollection(partedisciplinaCollectionNew);
            Collection<Reservaaula> attachedReservaaulaCollectionNew = new ArrayList<Reservaaula>();
            for (Reservaaula reservaaulaCollectionNewReservaaulaToAttach : reservaaulaCollectionNew) {
                reservaaulaCollectionNewReservaaulaToAttach = em.getReference(reservaaulaCollectionNewReservaaulaToAttach.getClass(), reservaaulaCollectionNewReservaaulaToAttach.getReservaaulaPK());
                attachedReservaaulaCollectionNew.add(reservaaulaCollectionNewReservaaulaToAttach);
            }
            reservaaulaCollectionNew = attachedReservaaulaCollectionNew;
            profesor.setReservaaulaCollection(reservaaulaCollectionNew);
            Collection<Reservacarrosportatiles> attachedReservacarrosportatilesCollectionNew = new ArrayList<Reservacarrosportatiles>();
            for (Reservacarrosportatiles reservacarrosportatilesCollectionNewReservacarrosportatilesToAttach : reservacarrosportatilesCollectionNew) {
                reservacarrosportatilesCollectionNewReservacarrosportatilesToAttach = em.getReference(reservacarrosportatilesCollectionNewReservacarrosportatilesToAttach.getClass(), reservacarrosportatilesCollectionNewReservacarrosportatilesToAttach.getId());
                attachedReservacarrosportatilesCollectionNew.add(reservacarrosportatilesCollectionNewReservacarrosportatilesToAttach);
            }
            reservacarrosportatilesCollectionNew = attachedReservacarrosportatilesCollectionNew;
            profesor.setReservacarrosportatilesCollection(reservacarrosportatilesCollectionNew);
            Collection<Seguimientopracticas> attachedSeguimientopracticasCollectionNew = new ArrayList<Seguimientopracticas>();
            for (Seguimientopracticas seguimientopracticasCollectionNewSeguimientopracticasToAttach : seguimientopracticasCollectionNew) {
                seguimientopracticasCollectionNewSeguimientopracticasToAttach = em.getReference(seguimientopracticasCollectionNewSeguimientopracticasToAttach.getClass(), seguimientopracticasCollectionNewSeguimientopracticasToAttach.getId());
                attachedSeguimientopracticasCollectionNew.add(seguimientopracticasCollectionNewSeguimientopracticasToAttach);
            }
            seguimientopracticasCollectionNew = attachedSeguimientopracticasCollectionNew;
            profesor.setSeguimientopracticasCollection(seguimientopracticasCollectionNew);
            Collection<Llamadasrealizadascasa> attachedLlamadasrealizadascasaCollectionNew = new ArrayList<Llamadasrealizadascasa>();
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach : llamadasrealizadascasaCollectionNew) {
                llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach = em.getReference(llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach.getClass(), llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach.getId());
                attachedLlamadasrealizadascasaCollectionNew.add(llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach);
            }
            llamadasrealizadascasaCollectionNew = attachedLlamadasrealizadascasaCollectionNew;
            profesor.setLlamadasrealizadascasaCollection(llamadasrealizadascasaCollectionNew);
            profesor = em.merge(profesor);
            if (idSustitutoOld != null && !idSustitutoOld.equals(idSustitutoNew)) {
                idSustitutoOld.getProfesorCollection().remove(profesor);
                idSustitutoOld = em.merge(idSustitutoOld);
            }
            if (idSustitutoNew != null && !idSustitutoNew.equals(idSustitutoOld)) {
                idSustitutoNew.getProfesorCollection().add(profesor);
                idSustitutoNew = em.merge(idSustitutoNew);
            }
            for (Horario horarioCollectionNewHorario : horarioCollectionNew) {
                if (!horarioCollectionOld.contains(horarioCollectionNewHorario)) {
                    Profesor oldIdProfeOfHorarioCollectionNewHorario = horarioCollectionNewHorario.getIdProfe();
                    horarioCollectionNewHorario.setIdProfe(profesor);
                    horarioCollectionNewHorario = em.merge(horarioCollectionNewHorario);
                    if (oldIdProfeOfHorarioCollectionNewHorario != null && !oldIdProfeOfHorarioCollectionNewHorario.equals(profesor)) {
                        oldIdProfeOfHorarioCollectionNewHorario.getHorarioCollection().remove(horarioCollectionNewHorario);
                        oldIdProfeOfHorarioCollectionNewHorario = em.merge(oldIdProfeOfHorarioCollectionNewHorario);
                    }
                }
            }
            for (Convenio convenioCollectionOldConvenio : convenioCollectionOld) {
                if (!convenioCollectionNew.contains(convenioCollectionOldConvenio)) {
                    convenioCollectionOldConvenio.setIdProfe(null);
                    convenioCollectionOldConvenio = em.merge(convenioCollectionOldConvenio);
                }
            }
            for (Convenio convenioCollectionNewConvenio : convenioCollectionNew) {
                if (!convenioCollectionOld.contains(convenioCollectionNewConvenio)) {
                    Profesor oldIdProfeOfConvenioCollectionNewConvenio = convenioCollectionNewConvenio.getIdProfe();
                    convenioCollectionNewConvenio.setIdProfe(profesor);
                    convenioCollectionNewConvenio = em.merge(convenioCollectionNewConvenio);
                    if (oldIdProfeOfConvenioCollectionNewConvenio != null && !oldIdProfeOfConvenioCollectionNewConvenio.equals(profesor)) {
                        oldIdProfeOfConvenioCollectionNewConvenio.getConvenioCollection().remove(convenioCollectionNewConvenio);
                        oldIdProfeOfConvenioCollectionNewConvenio = em.merge(oldIdProfeOfConvenioCollectionNewConvenio);
                    }
                }
            }
            for (Grupo grupoCollectionOldGrupo : grupoCollectionOld) {
                if (!grupoCollectionNew.contains(grupoCollectionOldGrupo)) {
                    grupoCollectionOldGrupo.setIdTutor(null);
                    grupoCollectionOldGrupo = em.merge(grupoCollectionOldGrupo);
                }
            }
            for (Grupo grupoCollectionNewGrupo : grupoCollectionNew) {
                if (!grupoCollectionOld.contains(grupoCollectionNewGrupo)) {
                    Profesor oldIdTutorOfGrupoCollectionNewGrupo = grupoCollectionNewGrupo.getIdTutor();
                    grupoCollectionNewGrupo.setIdTutor(profesor);
                    grupoCollectionNewGrupo = em.merge(grupoCollectionNewGrupo);
                    if (oldIdTutorOfGrupoCollectionNewGrupo != null && !oldIdTutorOfGrupoCollectionNewGrupo.equals(profesor)) {
                        oldIdTutorOfGrupoCollectionNewGrupo.getGrupoCollection().remove(grupoCollectionNewGrupo);
                        oldIdTutorOfGrupoCollectionNewGrupo = em.merge(oldIdTutorOfGrupoCollectionNewGrupo);
                    }
                }
            }
            for (Profesor profesorCollectionOldProfesor : profesorCollectionOld) {
                if (!profesorCollectionNew.contains(profesorCollectionOldProfesor)) {
                    profesorCollectionOldProfesor.setIdSustituto(null);
                    profesorCollectionOldProfesor = em.merge(profesorCollectionOldProfesor);
                }
            }
            for (Profesor profesorCollectionNewProfesor : profesorCollectionNew) {
                if (!profesorCollectionOld.contains(profesorCollectionNewProfesor)) {
                    Profesor oldIdSustitutoOfProfesorCollectionNewProfesor = profesorCollectionNewProfesor.getIdSustituto();
                    profesorCollectionNewProfesor.setIdSustituto(profesor);
                    profesorCollectionNewProfesor = em.merge(profesorCollectionNewProfesor);
                    if (oldIdSustitutoOfProfesorCollectionNewProfesor != null && !oldIdSustitutoOfProfesorCollectionNewProfesor.equals(profesor)) {
                        oldIdSustitutoOfProfesorCollectionNewProfesor.getProfesorCollection().remove(profesorCollectionNewProfesor);
                        oldIdSustitutoOfProfesorCollectionNewProfesor = em.merge(oldIdSustitutoOfProfesorCollectionNewProfesor);
                    }
                }
            }
            for (Partedisciplina partedisciplinaCollectionNewPartedisciplina : partedisciplinaCollectionNew) {
                if (!partedisciplinaCollectionOld.contains(partedisciplinaCollectionNewPartedisciplina)) {
                    Profesor oldIdProfesorOfPartedisciplinaCollectionNewPartedisciplina = partedisciplinaCollectionNewPartedisciplina.getIdProfesor();
                    partedisciplinaCollectionNewPartedisciplina.setIdProfesor(profesor);
                    partedisciplinaCollectionNewPartedisciplina = em.merge(partedisciplinaCollectionNewPartedisciplina);
                    if (oldIdProfesorOfPartedisciplinaCollectionNewPartedisciplina != null && !oldIdProfesorOfPartedisciplinaCollectionNewPartedisciplina.equals(profesor)) {
                        oldIdProfesorOfPartedisciplinaCollectionNewPartedisciplina.getPartedisciplinaCollection().remove(partedisciplinaCollectionNewPartedisciplina);
                        oldIdProfesorOfPartedisciplinaCollectionNewPartedisciplina = em.merge(oldIdProfesorOfPartedisciplinaCollectionNewPartedisciplina);
                    }
                }
            }
            for (Reservaaula reservaaulaCollectionNewReservaaula : reservaaulaCollectionNew) {
                if (!reservaaulaCollectionOld.contains(reservaaulaCollectionNewReservaaula)) {
                    Profesor oldProfesorOfReservaaulaCollectionNewReservaaula = reservaaulaCollectionNewReservaaula.getProfesor();
                    reservaaulaCollectionNewReservaaula.setProfesor(profesor);
                    reservaaulaCollectionNewReservaaula = em.merge(reservaaulaCollectionNewReservaaula);
                    if (oldProfesorOfReservaaulaCollectionNewReservaaula != null && !oldProfesorOfReservaaulaCollectionNewReservaaula.equals(profesor)) {
                        oldProfesorOfReservaaulaCollectionNewReservaaula.getReservaaulaCollection().remove(reservaaulaCollectionNewReservaaula);
                        oldProfesorOfReservaaulaCollectionNewReservaaula = em.merge(oldProfesorOfReservaaulaCollectionNewReservaaula);
                    }
                }
            }
            for (Reservacarrosportatiles reservacarrosportatilesCollectionNewReservacarrosportatiles : reservacarrosportatilesCollectionNew) {
                if (!reservacarrosportatilesCollectionOld.contains(reservacarrosportatilesCollectionNewReservacarrosportatiles)) {
                    Profesor oldIdProfeOfReservacarrosportatilesCollectionNewReservacarrosportatiles = reservacarrosportatilesCollectionNewReservacarrosportatiles.getIdProfe();
                    reservacarrosportatilesCollectionNewReservacarrosportatiles.setIdProfe(profesor);
                    reservacarrosportatilesCollectionNewReservacarrosportatiles = em.merge(reservacarrosportatilesCollectionNewReservacarrosportatiles);
                    if (oldIdProfeOfReservacarrosportatilesCollectionNewReservacarrosportatiles != null && !oldIdProfeOfReservacarrosportatilesCollectionNewReservacarrosportatiles.equals(profesor)) {
                        oldIdProfeOfReservacarrosportatilesCollectionNewReservacarrosportatiles.getReservacarrosportatilesCollection().remove(reservacarrosportatilesCollectionNewReservacarrosportatiles);
                        oldIdProfeOfReservacarrosportatilesCollectionNewReservacarrosportatiles = em.merge(oldIdProfeOfReservacarrosportatilesCollectionNewReservacarrosportatiles);
                    }
                }
            }
            for (Seguimientopracticas seguimientopracticasCollectionNewSeguimientopracticas : seguimientopracticasCollectionNew) {
                if (!seguimientopracticasCollectionOld.contains(seguimientopracticasCollectionNewSeguimientopracticas)) {
                    Profesor oldIdProfeOfSeguimientopracticasCollectionNewSeguimientopracticas = seguimientopracticasCollectionNewSeguimientopracticas.getIdProfe();
                    seguimientopracticasCollectionNewSeguimientopracticas.setIdProfe(profesor);
                    seguimientopracticasCollectionNewSeguimientopracticas = em.merge(seguimientopracticasCollectionNewSeguimientopracticas);
                    if (oldIdProfeOfSeguimientopracticasCollectionNewSeguimientopracticas != null && !oldIdProfeOfSeguimientopracticasCollectionNewSeguimientopracticas.equals(profesor)) {
                        oldIdProfeOfSeguimientopracticasCollectionNewSeguimientopracticas.getSeguimientopracticasCollection().remove(seguimientopracticasCollectionNewSeguimientopracticas);
                        oldIdProfeOfSeguimientopracticasCollectionNewSeguimientopracticas = em.merge(oldIdProfeOfSeguimientopracticasCollectionNewSeguimientopracticas);
                    }
                }
            }
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionOldLlamadasrealizadascasa : llamadasrealizadascasaCollectionOld) {
                if (!llamadasrealizadascasaCollectionNew.contains(llamadasrealizadascasaCollectionOldLlamadasrealizadascasa)) {
                    llamadasrealizadascasaCollectionOldLlamadasrealizadascasa.setIdProfe(null);
                    llamadasrealizadascasaCollectionOldLlamadasrealizadascasa = em.merge(llamadasrealizadascasaCollectionOldLlamadasrealizadascasa);
                }
            }
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionNewLlamadasrealizadascasa : llamadasrealizadascasaCollectionNew) {
                if (!llamadasrealizadascasaCollectionOld.contains(llamadasrealizadascasaCollectionNewLlamadasrealizadascasa)) {
                    Profesor oldIdProfeOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa = llamadasrealizadascasaCollectionNewLlamadasrealizadascasa.getIdProfe();
                    llamadasrealizadascasaCollectionNewLlamadasrealizadascasa.setIdProfe(profesor);
                    llamadasrealizadascasaCollectionNewLlamadasrealizadascasa = em.merge(llamadasrealizadascasaCollectionNewLlamadasrealizadascasa);
                    if (oldIdProfeOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa != null && !oldIdProfeOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa.equals(profesor)) {
                        oldIdProfeOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa.getLlamadasrealizadascasaCollection().remove(llamadasrealizadascasaCollectionNewLlamadasrealizadascasa);
                        oldIdProfeOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa = em.merge(oldIdProfeOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = profesor.getId();
                if (findProfesor(id) == null) {
                    throw new NonexistentEntityException("The profesor with id " + id + " no longer exists.");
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
            Profesor profesor;
            try {
                profesor = em.getReference(Profesor.class, id);
                profesor.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The profesor with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Horario> horarioCollectionOrphanCheck = profesor.getHorarioCollection();
            for (Horario horarioCollectionOrphanCheckHorario : horarioCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Profesor (" + profesor + ") cannot be destroyed since the Horario " + horarioCollectionOrphanCheckHorario + " in its horarioCollection field has a non-nullable idProfe field.");
            }
            Collection<Partedisciplina> partedisciplinaCollectionOrphanCheck = profesor.getPartedisciplinaCollection();
            for (Partedisciplina partedisciplinaCollectionOrphanCheckPartedisciplina : partedisciplinaCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Profesor (" + profesor + ") cannot be destroyed since the Partedisciplina " + partedisciplinaCollectionOrphanCheckPartedisciplina + " in its partedisciplinaCollection field has a non-nullable idProfesor field.");
            }
            Collection<Reservaaula> reservaaulaCollectionOrphanCheck = profesor.getReservaaulaCollection();
            for (Reservaaula reservaaulaCollectionOrphanCheckReservaaula : reservaaulaCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Profesor (" + profesor + ") cannot be destroyed since the Reservaaula " + reservaaulaCollectionOrphanCheckReservaaula + " in its reservaaulaCollection field has a non-nullable profesor field.");
            }
            Collection<Reservacarrosportatiles> reservacarrosportatilesCollectionOrphanCheck = profesor.getReservacarrosportatilesCollection();
            for (Reservacarrosportatiles reservacarrosportatilesCollectionOrphanCheckReservacarrosportatiles : reservacarrosportatilesCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Profesor (" + profesor + ") cannot be destroyed since the Reservacarrosportatiles " + reservacarrosportatilesCollectionOrphanCheckReservacarrosportatiles + " in its reservacarrosportatilesCollection field has a non-nullable idProfe field.");
            }
            Collection<Seguimientopracticas> seguimientopracticasCollectionOrphanCheck = profesor.getSeguimientopracticasCollection();
            for (Seguimientopracticas seguimientopracticasCollectionOrphanCheckSeguimientopracticas : seguimientopracticasCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Profesor (" + profesor + ") cannot be destroyed since the Seguimientopracticas " + seguimientopracticasCollectionOrphanCheckSeguimientopracticas + " in its seguimientopracticasCollection field has a non-nullable idProfe field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Profesor idSustituto = profesor.getIdSustituto();
            if (idSustituto != null) {
                idSustituto.getProfesorCollection().remove(profesor);
                idSustituto = em.merge(idSustituto);
            }
            Collection<Convenio> convenioCollection = profesor.getConvenioCollection();
            for (Convenio convenioCollectionConvenio : convenioCollection) {
                convenioCollectionConvenio.setIdProfe(null);
                convenioCollectionConvenio = em.merge(convenioCollectionConvenio);
            }
            Collection<Grupo> grupoCollection = profesor.getGrupoCollection();
            for (Grupo grupoCollectionGrupo : grupoCollection) {
                grupoCollectionGrupo.setIdTutor(null);
                grupoCollectionGrupo = em.merge(grupoCollectionGrupo);
            }
            Collection<Profesor> profesorCollection = profesor.getProfesorCollection();
            for (Profesor profesorCollectionProfesor : profesorCollection) {
                profesorCollectionProfesor.setIdSustituto(null);
                profesorCollectionProfesor = em.merge(profesorCollectionProfesor);
            }
            Collection<Llamadasrealizadascasa> llamadasrealizadascasaCollection = profesor.getLlamadasrealizadascasaCollection();
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionLlamadasrealizadascasa : llamadasrealizadascasaCollection) {
                llamadasrealizadascasaCollectionLlamadasrealizadascasa.setIdProfe(null);
                llamadasrealizadascasaCollectionLlamadasrealizadascasa = em.merge(llamadasrealizadascasaCollectionLlamadasrealizadascasa);
            }
            em.remove(profesor);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Profesor> findProfesorEntities() {
        return findProfesorEntities(true, -1, -1);
    }

    public List<Profesor> findProfesorEntities(int maxResults, int firstResult) {
        return findProfesorEntities(false, maxResults, firstResult);
    }

    private List<Profesor> findProfesorEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Profesor.class));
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

    public Profesor findProfesor(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Profesor.class, id);
        } finally {
            em.close();
        }
    }

    public int getProfesorCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Profesor> rt = cq.from(Profesor.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
