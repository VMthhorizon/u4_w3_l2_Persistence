package vincenzomola.DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jdk.jfr.Event;
import vincenzomola.entities.Evento;

public class EventoDao {

    private final EntityManager entityManager;

    public EventoDao(EntityManager em) {
        this.entityManager = em;
    }

    public void save(Evento newEvento) {
        EntityTransaction transaction = this.entityManager.getTransaction();

        transaction.begin();

        this.entityManager.persist(newEvento);

        transaction.commit();

        System.out.println("L'Evento" + newEvento + " è stato salvato");
    }

    public Evento findById(long id) {
        Evento getEvent = this.entityManager.find(Evento.class, id);
        if (getEvent == null) throw new RuntimeException("ID NON TROVATO");
        return getEvent;
    }

    public void deleteFromId(long id) {
        Evento eventFromDB = this.findById(id);

        EntityTransaction transaction = this.entityManager.getTransaction();

        transaction.begin();

        this.entityManager.remove(eventFromDB);

        transaction.commit();

        System.out.println("L'Evento è stato cancellato");

    }

}
