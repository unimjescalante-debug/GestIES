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
import es.app.gesties.model.Subgrupos;
import java.util.ArrayList;
import java.util.Collection;
import es.app.gesties.model.Horario;
import es.app.gesties.model.Alumno;
import es.app.gesties.model.Partedisciplina;
import es.app.gesties.model.Aulaocupada;
import es.app.gesties.model.Grupo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class GrupoJpaController implements Serializable {

    public GrupoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Grupo grupo) {
        if (grupo.getSubgruposCollection() == null) {
            grupo.setSubgruposCollection(new ArrayList<Subgrupos>());
        }
        if (grupo.getHorarioCollection() == null) {
            grupo.setHorarioCollection(new ArrayList<Horario>());
        }
        if (grupo.getAlumnoCollection() == null) {
            grupo.setAlumnoCollection(new ArrayList<Alumno>());
        }
        if (grupo.getPartedisciplinaCollection() == null) {
            grupo.setPartedisciplinaCollection(new ArrayList<Partedisciplina>());
        }
        if (grupo.getAulaocupadaCollection() == null) {
            grupo.setAulaocupadaCollection(new ArrayList<Aulaocupada>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Profesor idTutor = grupo.getIdTutor();
            if (idTutor != null) {
                idTutor = em.getReference(idTutor.getClass(), idTutor.getId());
                grupo.setIdTutor(idTutor);
            }
            Collection<Subgrupos> attachedSubgruposCollection = new ArrayList<Subgrupos>();
            for (Subgrupos subgruposCollectionSubgruposToAttach : grupo.getSubgruposCollection()) {
                subgruposCollectionSubgruposToAttach = em.getReference(subgruposCollectionSubgruposToAttach.getClass(), subgruposCollectionSubgruposToAttach.getId());
                attachedSubgruposCollection.add(subgruposCollectionSubgruposToAttach);
            }
            grupo.setSubgruposCollection(attachedSubgruposCollection);
            Collection<Horario> attachedHorarioCollection = new ArrayList<Horario>();
            for (Horario horarioCollectionHorarioToAttach : grupo.getHorarioCollection()) {
                horarioCollectionHorarioToAttach = em.getReference(horarioCollectionHorarioToAttach.getClass(), horarioCollectionHorarioToAttach.getId());
                attachedHorarioCollection.add(horarioCollectionHorarioToAttach);
            }
            grupo.setHorarioCollection(attachedHorarioCollection);
            Collection<Alumno> attachedAlumnoCollection = new ArrayList<Alumno>();
            for (Alumno alumnoCollectionAlumnoToAttach : grupo.getAlumnoCollection()) {
                alumnoCollectionAlumnoToAttach = em.getReference(alumnoCollectionAlumnoToAttach.getClass(), alumnoCollectionAlumnoToAttach.getId());
                attachedAlumnoCollection.add(alumnoCollectionAlumnoToAttach);
            }
            grupo.setAlumnoCollection(attachedAlumnoCollection);
            Collection<Partedisciplina> attachedPartedisciplinaCollection = new ArrayList<Partedisciplina>();
            for (Partedisciplina partedisciplinaCollectionPartedisciplinaToAttach : grupo.getPartedisciplinaCollection()) {
                partedisciplinaCollectionPartedisciplinaToAttach = em.getReference(partedisciplinaCollectionPartedisciplinaToAttach.getClass(), partedisciplinaCollectionPartedisciplinaToAttach.getId());
                attachedPartedisciplinaCollection.add(partedisciplinaCollectionPartedisciplinaToAttach);
            }
            grupo.setPartedisciplinaCollection(attachedPartedisciplinaCollection);
            Collection<Aulaocupada> attachedAulaocupadaCollection = new ArrayList<Aulaocupada>();
            for (Aulaocupada aulaocupadaCollectionAulaocupadaToAttach : grupo.getAulaocupadaCollection()) {
                aulaocupadaCollectionAulaocupadaToAttach = em.getReference(aulaocupadaCollectionAulaocupadaToAttach.getClass(), aulaocupadaCollectionAulaocupadaToAttach.getAulaocupadaPK());
                attachedAulaocupadaCollection.add(aulaocupadaCollectionAulaocupadaToAttach);
            }
            grupo.setAulaocupadaCollection(attachedAulaocupadaCollection);
            em.persist(grupo);
            if (idTutor != null) {
                idTutor.getGrupoCollection().add(grupo);
                idTutor = em.merge(idTutor);
            }
            for (Subgrupos subgruposCollectionSubgrupos : grupo.getSubgruposCollection()) {
                Grupo oldIdGrupoOfSubgruposCollectionSubgrupos = subgruposCollectionSubgrupos.getIdGrupo();
                subgruposCollectionSubgrupos.setIdGrupo(grupo);
                subgruposCollectionSubgrupos = em.merge(subgruposCollectionSubgrupos);
                if (oldIdGrupoOfSubgruposCollectionSubgrupos != null) {
                    oldIdGrupoOfSubgruposCollectionSubgrupos.getSubgruposCollection().remove(subgruposCollectionSubgrupos);
                    oldIdGrupoOfSubgruposCollectionSubgrupos = em.merge(oldIdGrupoOfSubgruposCollectionSubgrupos);
                }
            }
            for (Horario horarioCollectionHorario : grupo.getHorarioCollection()) {
                Grupo oldIdGrupoOfHorarioCollectionHorario = horarioCollectionHorario.getIdGrupo();
                horarioCollectionHorario.setIdGrupo(grupo);
                horarioCollectionHorario = em.merge(horarioCollectionHorario);
                if (oldIdGrupoOfHorarioCollectionHorario != null) {
                    oldIdGrupoOfHorarioCollectionHorario.getHorarioCollection().remove(horarioCollectionHorario);
                    oldIdGrupoOfHorarioCollectionHorario = em.merge(oldIdGrupoOfHorarioCollectionHorario);
                }
            }
            for (Alumno alumnoCollectionAlumno : grupo.getAlumnoCollection()) {
                Grupo oldIdGrupoOfAlumnoCollectionAlumno = alumnoCollectionAlumno.getIdGrupo();
                alumnoCollectionAlumno.setIdGrupo(grupo);
                alumnoCollectionAlumno = em.merge(alumnoCollectionAlumno);
                if (oldIdGrupoOfAlumnoCollectionAlumno != null) {
                    oldIdGrupoOfAlumnoCollectionAlumno.getAlumnoCollection().remove(alumnoCollectionAlumno);
                    oldIdGrupoOfAlumnoCollectionAlumno = em.merge(oldIdGrupoOfAlumnoCollectionAlumno);
                }
            }
            for (Partedisciplina partedisciplinaCollectionPartedisciplina : grupo.getPartedisciplinaCollection()) {
                Grupo oldIdGrupoOfPartedisciplinaCollectionPartedisciplina = partedisciplinaCollectionPartedisciplina.getIdGrupo();
                partedisciplinaCollectionPartedisciplina.setIdGrupo(grupo);
                partedisciplinaCollectionPartedisciplina = em.merge(partedisciplinaCollectionPartedisciplina);
                if (oldIdGrupoOfPartedisciplinaCollectionPartedisciplina != null) {
                    oldIdGrupoOfPartedisciplinaCollectionPartedisciplina.getPartedisciplinaCollection().remove(partedisciplinaCollectionPartedisciplina);
                    oldIdGrupoOfPartedisciplinaCollectionPartedisciplina = em.merge(oldIdGrupoOfPartedisciplinaCollectionPartedisciplina);
                }
            }
            for (Aulaocupada aulaocupadaCollectionAulaocupada : grupo.getAulaocupadaCollection()) {
                Grupo oldGrupoOfAulaocupadaCollectionAulaocupada = aulaocupadaCollectionAulaocupada.getGrupo();
                aulaocupadaCollectionAulaocupada.setGrupo(grupo);
                aulaocupadaCollectionAulaocupada = em.merge(aulaocupadaCollectionAulaocupada);
                if (oldGrupoOfAulaocupadaCollectionAulaocupada != null) {
                    oldGrupoOfAulaocupadaCollectionAulaocupada.getAulaocupadaCollection().remove(aulaocupadaCollectionAulaocupada);
                    oldGrupoOfAulaocupadaCollectionAulaocupada = em.merge(oldGrupoOfAulaocupadaCollectionAulaocupada);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Grupo grupo) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Grupo persistentGrupo = em.find(Grupo.class, grupo.getId());
            Profesor idTutorOld = persistentGrupo.getIdTutor();
            Profesor idTutorNew = grupo.getIdTutor();
            Collection<Subgrupos> subgruposCollectionOld = persistentGrupo.getSubgruposCollection();
            Collection<Subgrupos> subgruposCollectionNew = grupo.getSubgruposCollection();
            Collection<Horario> horarioCollectionOld = persistentGrupo.getHorarioCollection();
            Collection<Horario> horarioCollectionNew = grupo.getHorarioCollection();
            Collection<Alumno> alumnoCollectionOld = persistentGrupo.getAlumnoCollection();
            Collection<Alumno> alumnoCollectionNew = grupo.getAlumnoCollection();
            Collection<Partedisciplina> partedisciplinaCollectionOld = persistentGrupo.getPartedisciplinaCollection();
            Collection<Partedisciplina> partedisciplinaCollectionNew = grupo.getPartedisciplinaCollection();
            Collection<Aulaocupada> aulaocupadaCollectionOld = persistentGrupo.getAulaocupadaCollection();
            Collection<Aulaocupada> aulaocupadaCollectionNew = grupo.getAulaocupadaCollection();
            List<String> illegalOrphanMessages = null;
            for (Subgrupos subgruposCollectionOldSubgrupos : subgruposCollectionOld) {
                if (!subgruposCollectionNew.contains(subgruposCollectionOldSubgrupos)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Subgrupos " + subgruposCollectionOldSubgrupos + " since its idGrupo field is not nullable.");
                }
            }
            for (Horario horarioCollectionOldHorario : horarioCollectionOld) {
                if (!horarioCollectionNew.contains(horarioCollectionOldHorario)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Horario " + horarioCollectionOldHorario + " since its idGrupo field is not nullable.");
                }
            }
            for (Alumno alumnoCollectionOldAlumno : alumnoCollectionOld) {
                if (!alumnoCollectionNew.contains(alumnoCollectionOldAlumno)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Alumno " + alumnoCollectionOldAlumno + " since its idGrupo field is not nullable.");
                }
            }
            for (Partedisciplina partedisciplinaCollectionOldPartedisciplina : partedisciplinaCollectionOld) {
                if (!partedisciplinaCollectionNew.contains(partedisciplinaCollectionOldPartedisciplina)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Partedisciplina " + partedisciplinaCollectionOldPartedisciplina + " since its idGrupo field is not nullable.");
                }
            }
            for (Aulaocupada aulaocupadaCollectionOldAulaocupada : aulaocupadaCollectionOld) {
                if (!aulaocupadaCollectionNew.contains(aulaocupadaCollectionOldAulaocupada)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Aulaocupada " + aulaocupadaCollectionOldAulaocupada + " since its grupo field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idTutorNew != null) {
                idTutorNew = em.getReference(idTutorNew.getClass(), idTutorNew.getId());
                grupo.setIdTutor(idTutorNew);
            }
            Collection<Subgrupos> attachedSubgruposCollectionNew = new ArrayList<Subgrupos>();
            for (Subgrupos subgruposCollectionNewSubgruposToAttach : subgruposCollectionNew) {
                subgruposCollectionNewSubgruposToAttach = em.getReference(subgruposCollectionNewSubgruposToAttach.getClass(), subgruposCollectionNewSubgruposToAttach.getId());
                attachedSubgruposCollectionNew.add(subgruposCollectionNewSubgruposToAttach);
            }
            subgruposCollectionNew = attachedSubgruposCollectionNew;
            grupo.setSubgruposCollection(subgruposCollectionNew);
            Collection<Horario> attachedHorarioCollectionNew = new ArrayList<Horario>();
            for (Horario horarioCollectionNewHorarioToAttach : horarioCollectionNew) {
                horarioCollectionNewHorarioToAttach = em.getReference(horarioCollectionNewHorarioToAttach.getClass(), horarioCollectionNewHorarioToAttach.getId());
                attachedHorarioCollectionNew.add(horarioCollectionNewHorarioToAttach);
            }
            horarioCollectionNew = attachedHorarioCollectionNew;
            grupo.setHorarioCollection(horarioCollectionNew);
            Collection<Alumno> attachedAlumnoCollectionNew = new ArrayList<Alumno>();
            for (Alumno alumnoCollectionNewAlumnoToAttach : alumnoCollectionNew) {
                alumnoCollectionNewAlumnoToAttach = em.getReference(alumnoCollectionNewAlumnoToAttach.getClass(), alumnoCollectionNewAlumnoToAttach.getId());
                attachedAlumnoCollectionNew.add(alumnoCollectionNewAlumnoToAttach);
            }
            alumnoCollectionNew = attachedAlumnoCollectionNew;
            grupo.setAlumnoCollection(alumnoCollectionNew);
            Collection<Partedisciplina> attachedPartedisciplinaCollectionNew = new ArrayList<Partedisciplina>();
            for (Partedisciplina partedisciplinaCollectionNewPartedisciplinaToAttach : partedisciplinaCollectionNew) {
                partedisciplinaCollectionNewPartedisciplinaToAttach = em.getReference(partedisciplinaCollectionNewPartedisciplinaToAttach.getClass(), partedisciplinaCollectionNewPartedisciplinaToAttach.getId());
                attachedPartedisciplinaCollectionNew.add(partedisciplinaCollectionNewPartedisciplinaToAttach);
            }
            partedisciplinaCollectionNew = attachedPartedisciplinaCollectionNew;
            grupo.setPartedisciplinaCollection(partedisciplinaCollectionNew);
            Collection<Aulaocupada> attachedAulaocupadaCollectionNew = new ArrayList<Aulaocupada>();
            for (Aulaocupada aulaocupadaCollectionNewAulaocupadaToAttach : aulaocupadaCollectionNew) {
                aulaocupadaCollectionNewAulaocupadaToAttach = em.getReference(aulaocupadaCollectionNewAulaocupadaToAttach.getClass(), aulaocupadaCollectionNewAulaocupadaToAttach.getAulaocupadaPK());
                attachedAulaocupadaCollectionNew.add(aulaocupadaCollectionNewAulaocupadaToAttach);
            }
            aulaocupadaCollectionNew = attachedAulaocupadaCollectionNew;
            grupo.setAulaocupadaCollection(aulaocupadaCollectionNew);
            grupo = em.merge(grupo);
            if (idTutorOld != null && !idTutorOld.equals(idTutorNew)) {
                idTutorOld.getGrupoCollection().remove(grupo);
                idTutorOld = em.merge(idTutorOld);
            }
            if (idTutorNew != null && !idTutorNew.equals(idTutorOld)) {
                idTutorNew.getGrupoCollection().add(grupo);
                idTutorNew = em.merge(idTutorNew);
            }
            for (Subgrupos subgruposCollectionNewSubgrupos : subgruposCollectionNew) {
                if (!subgruposCollectionOld.contains(subgruposCollectionNewSubgrupos)) {
                    Grupo oldIdGrupoOfSubgruposCollectionNewSubgrupos = subgruposCollectionNewSubgrupos.getIdGrupo();
                    subgruposCollectionNewSubgrupos.setIdGrupo(grupo);
                    subgruposCollectionNewSubgrupos = em.merge(subgruposCollectionNewSubgrupos);
                    if (oldIdGrupoOfSubgruposCollectionNewSubgrupos != null && !oldIdGrupoOfSubgruposCollectionNewSubgrupos.equals(grupo)) {
                        oldIdGrupoOfSubgruposCollectionNewSubgrupos.getSubgruposCollection().remove(subgruposCollectionNewSubgrupos);
                        oldIdGrupoOfSubgruposCollectionNewSubgrupos = em.merge(oldIdGrupoOfSubgruposCollectionNewSubgrupos);
                    }
                }
            }
            for (Horario horarioCollectionNewHorario : horarioCollectionNew) {
                if (!horarioCollectionOld.contains(horarioCollectionNewHorario)) {
                    Grupo oldIdGrupoOfHorarioCollectionNewHorario = horarioCollectionNewHorario.getIdGrupo();
                    horarioCollectionNewHorario.setIdGrupo(grupo);
                    horarioCollectionNewHorario = em.merge(horarioCollectionNewHorario);
                    if (oldIdGrupoOfHorarioCollectionNewHorario != null && !oldIdGrupoOfHorarioCollectionNewHorario.equals(grupo)) {
                        oldIdGrupoOfHorarioCollectionNewHorario.getHorarioCollection().remove(horarioCollectionNewHorario);
                        oldIdGrupoOfHorarioCollectionNewHorario = em.merge(oldIdGrupoOfHorarioCollectionNewHorario);
                    }
                }
            }
            for (Alumno alumnoCollectionNewAlumno : alumnoCollectionNew) {
                if (!alumnoCollectionOld.contains(alumnoCollectionNewAlumno)) {
                    Grupo oldIdGrupoOfAlumnoCollectionNewAlumno = alumnoCollectionNewAlumno.getIdGrupo();
                    alumnoCollectionNewAlumno.setIdGrupo(grupo);
                    alumnoCollectionNewAlumno = em.merge(alumnoCollectionNewAlumno);
                    if (oldIdGrupoOfAlumnoCollectionNewAlumno != null && !oldIdGrupoOfAlumnoCollectionNewAlumno.equals(grupo)) {
                        oldIdGrupoOfAlumnoCollectionNewAlumno.getAlumnoCollection().remove(alumnoCollectionNewAlumno);
                        oldIdGrupoOfAlumnoCollectionNewAlumno = em.merge(oldIdGrupoOfAlumnoCollectionNewAlumno);
                    }
                }
            }
            for (Partedisciplina partedisciplinaCollectionNewPartedisciplina : partedisciplinaCollectionNew) {
                if (!partedisciplinaCollectionOld.contains(partedisciplinaCollectionNewPartedisciplina)) {
                    Grupo oldIdGrupoOfPartedisciplinaCollectionNewPartedisciplina = partedisciplinaCollectionNewPartedisciplina.getIdGrupo();
                    partedisciplinaCollectionNewPartedisciplina.setIdGrupo(grupo);
                    partedisciplinaCollectionNewPartedisciplina = em.merge(partedisciplinaCollectionNewPartedisciplina);
                    if (oldIdGrupoOfPartedisciplinaCollectionNewPartedisciplina != null && !oldIdGrupoOfPartedisciplinaCollectionNewPartedisciplina.equals(grupo)) {
                        oldIdGrupoOfPartedisciplinaCollectionNewPartedisciplina.getPartedisciplinaCollection().remove(partedisciplinaCollectionNewPartedisciplina);
                        oldIdGrupoOfPartedisciplinaCollectionNewPartedisciplina = em.merge(oldIdGrupoOfPartedisciplinaCollectionNewPartedisciplina);
                    }
                }
            }
            for (Aulaocupada aulaocupadaCollectionNewAulaocupada : aulaocupadaCollectionNew) {
                if (!aulaocupadaCollectionOld.contains(aulaocupadaCollectionNewAulaocupada)) {
                    Grupo oldGrupoOfAulaocupadaCollectionNewAulaocupada = aulaocupadaCollectionNewAulaocupada.getGrupo();
                    aulaocupadaCollectionNewAulaocupada.setGrupo(grupo);
                    aulaocupadaCollectionNewAulaocupada = em.merge(aulaocupadaCollectionNewAulaocupada);
                    if (oldGrupoOfAulaocupadaCollectionNewAulaocupada != null && !oldGrupoOfAulaocupadaCollectionNewAulaocupada.equals(grupo)) {
                        oldGrupoOfAulaocupadaCollectionNewAulaocupada.getAulaocupadaCollection().remove(aulaocupadaCollectionNewAulaocupada);
                        oldGrupoOfAulaocupadaCollectionNewAulaocupada = em.merge(oldGrupoOfAulaocupadaCollectionNewAulaocupada);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = grupo.getId();
                if (findGrupo(id) == null) {
                    throw new NonexistentEntityException("The grupo with id " + id + " no longer exists.");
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
            Grupo grupo;
            try {
                grupo = em.getReference(Grupo.class, id);
                grupo.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The grupo with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Subgrupos> subgruposCollectionOrphanCheck = grupo.getSubgruposCollection();
            for (Subgrupos subgruposCollectionOrphanCheckSubgrupos : subgruposCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Grupo (" + grupo + ") cannot be destroyed since the Subgrupos " + subgruposCollectionOrphanCheckSubgrupos + " in its subgruposCollection field has a non-nullable idGrupo field.");
            }
            Collection<Horario> horarioCollectionOrphanCheck = grupo.getHorarioCollection();
            for (Horario horarioCollectionOrphanCheckHorario : horarioCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Grupo (" + grupo + ") cannot be destroyed since the Horario " + horarioCollectionOrphanCheckHorario + " in its horarioCollection field has a non-nullable idGrupo field.");
            }
            Collection<Alumno> alumnoCollectionOrphanCheck = grupo.getAlumnoCollection();
            for (Alumno alumnoCollectionOrphanCheckAlumno : alumnoCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Grupo (" + grupo + ") cannot be destroyed since the Alumno " + alumnoCollectionOrphanCheckAlumno + " in its alumnoCollection field has a non-nullable idGrupo field.");
            }
            Collection<Partedisciplina> partedisciplinaCollectionOrphanCheck = grupo.getPartedisciplinaCollection();
            for (Partedisciplina partedisciplinaCollectionOrphanCheckPartedisciplina : partedisciplinaCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Grupo (" + grupo + ") cannot be destroyed since the Partedisciplina " + partedisciplinaCollectionOrphanCheckPartedisciplina + " in its partedisciplinaCollection field has a non-nullable idGrupo field.");
            }
            Collection<Aulaocupada> aulaocupadaCollectionOrphanCheck = grupo.getAulaocupadaCollection();
            for (Aulaocupada aulaocupadaCollectionOrphanCheckAulaocupada : aulaocupadaCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Grupo (" + grupo + ") cannot be destroyed since the Aulaocupada " + aulaocupadaCollectionOrphanCheckAulaocupada + " in its aulaocupadaCollection field has a non-nullable grupo field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Profesor idTutor = grupo.getIdTutor();
            if (idTutor != null) {
                idTutor.getGrupoCollection().remove(grupo);
                idTutor = em.merge(idTutor);
            }
            em.remove(grupo);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Grupo> findGrupoEntities() {
        return findGrupoEntities(true, -1, -1);
    }

    public List<Grupo> findGrupoEntities(int maxResults, int firstResult) {
        return findGrupoEntities(false, maxResults, firstResult);
    }

    private List<Grupo> findGrupoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Grupo.class));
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

    public Grupo findGrupo(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Grupo.class, id);
        } finally {
            em.close();
        }
    }

    public int getGrupoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Grupo> rt = cq.from(Grupo.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
