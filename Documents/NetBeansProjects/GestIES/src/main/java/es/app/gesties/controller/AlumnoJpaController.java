/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.app.gesties.controller;

import es.app.gesties.controller.exceptions.IllegalOrphanException;
import es.app.gesties.controller.exceptions.NonexistentEntityException;
import es.app.gesties.model.Alumno;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import es.app.gesties.model.Grupo;
import es.app.gesties.model.Subgrupos;
import es.app.gesties.model.Convenio;
import java.util.ArrayList;
import java.util.Collection;
import es.app.gesties.model.Partedisciplina;
import es.app.gesties.model.Llamadasrealizadascasa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

/**
 *
 * @author mjescalante
 */
public class AlumnoJpaController implements Serializable {

    public AlumnoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Alumno alumno) {
        if (alumno.getConvenioCollection() == null) {
            alumno.setConvenioCollection(new ArrayList<Convenio>());
        }
        if (alumno.getPartedisciplinaCollection() == null) {
            alumno.setPartedisciplinaCollection(new ArrayList<Partedisciplina>());
        }
        if (alumno.getLlamadasrealizadascasaCollection() == null) {
            alumno.setLlamadasrealizadascasaCollection(new ArrayList<Llamadasrealizadascasa>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Grupo idGrupo = alumno.getIdGrupo();
            if (idGrupo != null) {
                idGrupo = em.getReference(idGrupo.getClass(), idGrupo.getId());
                alumno.setIdGrupo(idGrupo);
            }
            Subgrupos idSubgrupo = alumno.getIdSubgrupo();
            if (idSubgrupo != null) {
                idSubgrupo = em.getReference(idSubgrupo.getClass(), idSubgrupo.getId());
                alumno.setIdSubgrupo(idSubgrupo);
            }
            Collection<Convenio> attachedConvenioCollection = new ArrayList<Convenio>();
            for (Convenio convenioCollectionConvenioToAttach : alumno.getConvenioCollection()) {
                convenioCollectionConvenioToAttach = em.getReference(convenioCollectionConvenioToAttach.getClass(), convenioCollectionConvenioToAttach.getId());
                attachedConvenioCollection.add(convenioCollectionConvenioToAttach);
            }
            alumno.setConvenioCollection(attachedConvenioCollection);
            Collection<Partedisciplina> attachedPartedisciplinaCollection = new ArrayList<Partedisciplina>();
            for (Partedisciplina partedisciplinaCollectionPartedisciplinaToAttach : alumno.getPartedisciplinaCollection()) {
                partedisciplinaCollectionPartedisciplinaToAttach = em.getReference(partedisciplinaCollectionPartedisciplinaToAttach.getClass(), partedisciplinaCollectionPartedisciplinaToAttach.getId());
                attachedPartedisciplinaCollection.add(partedisciplinaCollectionPartedisciplinaToAttach);
            }
            alumno.setPartedisciplinaCollection(attachedPartedisciplinaCollection);
            Collection<Llamadasrealizadascasa> attachedLlamadasrealizadascasaCollection = new ArrayList<Llamadasrealizadascasa>();
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach : alumno.getLlamadasrealizadascasaCollection()) {
                llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach = em.getReference(llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach.getClass(), llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach.getId());
                attachedLlamadasrealizadascasaCollection.add(llamadasrealizadascasaCollectionLlamadasrealizadascasaToAttach);
            }
            alumno.setLlamadasrealizadascasaCollection(attachedLlamadasrealizadascasaCollection);
            em.persist(alumno);
            if (idGrupo != null) {
                idGrupo.getAlumnoCollection().add(alumno);
                idGrupo = em.merge(idGrupo);
            }
            if (idSubgrupo != null) {
                idSubgrupo.getAlumnoCollection().add(alumno);
                idSubgrupo = em.merge(idSubgrupo);
            }
            for (Convenio convenioCollectionConvenio : alumno.getConvenioCollection()) {
                Alumno oldIdAlumnoOfConvenioCollectionConvenio = convenioCollectionConvenio.getIdAlumno();
                convenioCollectionConvenio.setIdAlumno(alumno);
                convenioCollectionConvenio = em.merge(convenioCollectionConvenio);
                if (oldIdAlumnoOfConvenioCollectionConvenio != null) {
                    oldIdAlumnoOfConvenioCollectionConvenio.getConvenioCollection().remove(convenioCollectionConvenio);
                    oldIdAlumnoOfConvenioCollectionConvenio = em.merge(oldIdAlumnoOfConvenioCollectionConvenio);
                }
            }
            for (Partedisciplina partedisciplinaCollectionPartedisciplina : alumno.getPartedisciplinaCollection()) {
                Alumno oldIdAlumnoOfPartedisciplinaCollectionPartedisciplina = partedisciplinaCollectionPartedisciplina.getIdAlumno();
                partedisciplinaCollectionPartedisciplina.setIdAlumno(alumno);
                partedisciplinaCollectionPartedisciplina = em.merge(partedisciplinaCollectionPartedisciplina);
                if (oldIdAlumnoOfPartedisciplinaCollectionPartedisciplina != null) {
                    oldIdAlumnoOfPartedisciplinaCollectionPartedisciplina.getPartedisciplinaCollection().remove(partedisciplinaCollectionPartedisciplina);
                    oldIdAlumnoOfPartedisciplinaCollectionPartedisciplina = em.merge(oldIdAlumnoOfPartedisciplinaCollectionPartedisciplina);
                }
            }
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionLlamadasrealizadascasa : alumno.getLlamadasrealizadascasaCollection()) {
                Alumno oldIdAlumnoOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa = llamadasrealizadascasaCollectionLlamadasrealizadascasa.getIdAlumno();
                llamadasrealizadascasaCollectionLlamadasrealizadascasa.setIdAlumno(alumno);
                llamadasrealizadascasaCollectionLlamadasrealizadascasa = em.merge(llamadasrealizadascasaCollectionLlamadasrealizadascasa);
                if (oldIdAlumnoOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa != null) {
                    oldIdAlumnoOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa.getLlamadasrealizadascasaCollection().remove(llamadasrealizadascasaCollectionLlamadasrealizadascasa);
                    oldIdAlumnoOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa = em.merge(oldIdAlumnoOfLlamadasrealizadascasaCollectionLlamadasrealizadascasa);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Alumno alumno) throws IllegalOrphanException, NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Alumno persistentAlumno = em.find(Alumno.class, alumno.getId());
            Grupo idGrupoOld = persistentAlumno.getIdGrupo();
            Grupo idGrupoNew = alumno.getIdGrupo();
            Subgrupos idSubgrupoOld = persistentAlumno.getIdSubgrupo();
            Subgrupos idSubgrupoNew = alumno.getIdSubgrupo();
            Collection<Convenio> convenioCollectionOld = persistentAlumno.getConvenioCollection();
            Collection<Convenio> convenioCollectionNew = alumno.getConvenioCollection();
            Collection<Partedisciplina> partedisciplinaCollectionOld = persistentAlumno.getPartedisciplinaCollection();
            Collection<Partedisciplina> partedisciplinaCollectionNew = alumno.getPartedisciplinaCollection();
            Collection<Llamadasrealizadascasa> llamadasrealizadascasaCollectionOld = persistentAlumno.getLlamadasrealizadascasaCollection();
            Collection<Llamadasrealizadascasa> llamadasrealizadascasaCollectionNew = alumno.getLlamadasrealizadascasaCollection();
            List<String> illegalOrphanMessages = null;
            for (Partedisciplina partedisciplinaCollectionOldPartedisciplina : partedisciplinaCollectionOld) {
                if (!partedisciplinaCollectionNew.contains(partedisciplinaCollectionOldPartedisciplina)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Partedisciplina " + partedisciplinaCollectionOldPartedisciplina + " since its idAlumno field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idGrupoNew != null) {
                idGrupoNew = em.getReference(idGrupoNew.getClass(), idGrupoNew.getId());
                alumno.setIdGrupo(idGrupoNew);
            }
            if (idSubgrupoNew != null) {
                idSubgrupoNew = em.getReference(idSubgrupoNew.getClass(), idSubgrupoNew.getId());
                alumno.setIdSubgrupo(idSubgrupoNew);
            }
            Collection<Convenio> attachedConvenioCollectionNew = new ArrayList<Convenio>();
            for (Convenio convenioCollectionNewConvenioToAttach : convenioCollectionNew) {
                convenioCollectionNewConvenioToAttach = em.getReference(convenioCollectionNewConvenioToAttach.getClass(), convenioCollectionNewConvenioToAttach.getId());
                attachedConvenioCollectionNew.add(convenioCollectionNewConvenioToAttach);
            }
            convenioCollectionNew = attachedConvenioCollectionNew;
            alumno.setConvenioCollection(convenioCollectionNew);
            Collection<Partedisciplina> attachedPartedisciplinaCollectionNew = new ArrayList<Partedisciplina>();
            for (Partedisciplina partedisciplinaCollectionNewPartedisciplinaToAttach : partedisciplinaCollectionNew) {
                partedisciplinaCollectionNewPartedisciplinaToAttach = em.getReference(partedisciplinaCollectionNewPartedisciplinaToAttach.getClass(), partedisciplinaCollectionNewPartedisciplinaToAttach.getId());
                attachedPartedisciplinaCollectionNew.add(partedisciplinaCollectionNewPartedisciplinaToAttach);
            }
            partedisciplinaCollectionNew = attachedPartedisciplinaCollectionNew;
            alumno.setPartedisciplinaCollection(partedisciplinaCollectionNew);
            Collection<Llamadasrealizadascasa> attachedLlamadasrealizadascasaCollectionNew = new ArrayList<Llamadasrealizadascasa>();
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach : llamadasrealizadascasaCollectionNew) {
                llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach = em.getReference(llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach.getClass(), llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach.getId());
                attachedLlamadasrealizadascasaCollectionNew.add(llamadasrealizadascasaCollectionNewLlamadasrealizadascasaToAttach);
            }
            llamadasrealizadascasaCollectionNew = attachedLlamadasrealizadascasaCollectionNew;
            alumno.setLlamadasrealizadascasaCollection(llamadasrealizadascasaCollectionNew);
            alumno = em.merge(alumno);
            if (idGrupoOld != null && !idGrupoOld.equals(idGrupoNew)) {
                idGrupoOld.getAlumnoCollection().remove(alumno);
                idGrupoOld = em.merge(idGrupoOld);
            }
            if (idGrupoNew != null && !idGrupoNew.equals(idGrupoOld)) {
                idGrupoNew.getAlumnoCollection().add(alumno);
                idGrupoNew = em.merge(idGrupoNew);
            }
            if (idSubgrupoOld != null && !idSubgrupoOld.equals(idSubgrupoNew)) {
                idSubgrupoOld.getAlumnoCollection().remove(alumno);
                idSubgrupoOld = em.merge(idSubgrupoOld);
            }
            if (idSubgrupoNew != null && !idSubgrupoNew.equals(idSubgrupoOld)) {
                idSubgrupoNew.getAlumnoCollection().add(alumno);
                idSubgrupoNew = em.merge(idSubgrupoNew);
            }
            for (Convenio convenioCollectionOldConvenio : convenioCollectionOld) {
                if (!convenioCollectionNew.contains(convenioCollectionOldConvenio)) {
                    convenioCollectionOldConvenio.setIdAlumno(null);
                    convenioCollectionOldConvenio = em.merge(convenioCollectionOldConvenio);
                }
            }
            for (Convenio convenioCollectionNewConvenio : convenioCollectionNew) {
                if (!convenioCollectionOld.contains(convenioCollectionNewConvenio)) {
                    Alumno oldIdAlumnoOfConvenioCollectionNewConvenio = convenioCollectionNewConvenio.getIdAlumno();
                    convenioCollectionNewConvenio.setIdAlumno(alumno);
                    convenioCollectionNewConvenio = em.merge(convenioCollectionNewConvenio);
                    if (oldIdAlumnoOfConvenioCollectionNewConvenio != null && !oldIdAlumnoOfConvenioCollectionNewConvenio.equals(alumno)) {
                        oldIdAlumnoOfConvenioCollectionNewConvenio.getConvenioCollection().remove(convenioCollectionNewConvenio);
                        oldIdAlumnoOfConvenioCollectionNewConvenio = em.merge(oldIdAlumnoOfConvenioCollectionNewConvenio);
                    }
                }
            }
            for (Partedisciplina partedisciplinaCollectionNewPartedisciplina : partedisciplinaCollectionNew) {
                if (!partedisciplinaCollectionOld.contains(partedisciplinaCollectionNewPartedisciplina)) {
                    Alumno oldIdAlumnoOfPartedisciplinaCollectionNewPartedisciplina = partedisciplinaCollectionNewPartedisciplina.getIdAlumno();
                    partedisciplinaCollectionNewPartedisciplina.setIdAlumno(alumno);
                    partedisciplinaCollectionNewPartedisciplina = em.merge(partedisciplinaCollectionNewPartedisciplina);
                    if (oldIdAlumnoOfPartedisciplinaCollectionNewPartedisciplina != null && !oldIdAlumnoOfPartedisciplinaCollectionNewPartedisciplina.equals(alumno)) {
                        oldIdAlumnoOfPartedisciplinaCollectionNewPartedisciplina.getPartedisciplinaCollection().remove(partedisciplinaCollectionNewPartedisciplina);
                        oldIdAlumnoOfPartedisciplinaCollectionNewPartedisciplina = em.merge(oldIdAlumnoOfPartedisciplinaCollectionNewPartedisciplina);
                    }
                }
            }
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionOldLlamadasrealizadascasa : llamadasrealizadascasaCollectionOld) {
                if (!llamadasrealizadascasaCollectionNew.contains(llamadasrealizadascasaCollectionOldLlamadasrealizadascasa)) {
                    llamadasrealizadascasaCollectionOldLlamadasrealizadascasa.setIdAlumno(null);
                    llamadasrealizadascasaCollectionOldLlamadasrealizadascasa = em.merge(llamadasrealizadascasaCollectionOldLlamadasrealizadascasa);
                }
            }
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionNewLlamadasrealizadascasa : llamadasrealizadascasaCollectionNew) {
                if (!llamadasrealizadascasaCollectionOld.contains(llamadasrealizadascasaCollectionNewLlamadasrealizadascasa)) {
                    Alumno oldIdAlumnoOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa = llamadasrealizadascasaCollectionNewLlamadasrealizadascasa.getIdAlumno();
                    llamadasrealizadascasaCollectionNewLlamadasrealizadascasa.setIdAlumno(alumno);
                    llamadasrealizadascasaCollectionNewLlamadasrealizadascasa = em.merge(llamadasrealizadascasaCollectionNewLlamadasrealizadascasa);
                    if (oldIdAlumnoOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa != null && !oldIdAlumnoOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa.equals(alumno)) {
                        oldIdAlumnoOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa.getLlamadasrealizadascasaCollection().remove(llamadasrealizadascasaCollectionNewLlamadasrealizadascasa);
                        oldIdAlumnoOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa = em.merge(oldIdAlumnoOfLlamadasrealizadascasaCollectionNewLlamadasrealizadascasa);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = alumno.getId();
                if (findAlumno(id) == null) {
                    throw new NonexistentEntityException("The alumno with id " + id + " no longer exists.");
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
            Alumno alumno;
            try {
                alumno = em.getReference(Alumno.class, id);
                alumno.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The alumno with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Partedisciplina> partedisciplinaCollectionOrphanCheck = alumno.getPartedisciplinaCollection();
            for (Partedisciplina partedisciplinaCollectionOrphanCheckPartedisciplina : partedisciplinaCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Alumno (" + alumno + ") cannot be destroyed since the Partedisciplina " + partedisciplinaCollectionOrphanCheckPartedisciplina + " in its partedisciplinaCollection field has a non-nullable idAlumno field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Grupo idGrupo = alumno.getIdGrupo();
            if (idGrupo != null) {
                idGrupo.getAlumnoCollection().remove(alumno);
                idGrupo = em.merge(idGrupo);
            }
            Subgrupos idSubgrupo = alumno.getIdSubgrupo();
            if (idSubgrupo != null) {
                idSubgrupo.getAlumnoCollection().remove(alumno);
                idSubgrupo = em.merge(idSubgrupo);
            }
            Collection<Convenio> convenioCollection = alumno.getConvenioCollection();
            for (Convenio convenioCollectionConvenio : convenioCollection) {
                convenioCollectionConvenio.setIdAlumno(null);
                convenioCollectionConvenio = em.merge(convenioCollectionConvenio);
            }
            Collection<Llamadasrealizadascasa> llamadasrealizadascasaCollection = alumno.getLlamadasrealizadascasaCollection();
            for (Llamadasrealizadascasa llamadasrealizadascasaCollectionLlamadasrealizadascasa : llamadasrealizadascasaCollection) {
                llamadasrealizadascasaCollectionLlamadasrealizadascasa.setIdAlumno(null);
                llamadasrealizadascasaCollectionLlamadasrealizadascasa = em.merge(llamadasrealizadascasaCollectionLlamadasrealizadascasa);
            }
            em.remove(alumno);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Alumno> findAlumnoEntities() {
        return findAlumnoEntities(true, -1, -1);
    }

    public List<Alumno> findAlumnoEntities(int maxResults, int firstResult) {
        return findAlumnoEntities(false, maxResults, firstResult);
    }

    private List<Alumno> findAlumnoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Alumno.class));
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

    public Alumno findAlumno(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Alumno.class, id);
        } finally {
            em.close();
        }
    }

    public int getAlumnoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Alumno> rt = cq.from(Alumno.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
