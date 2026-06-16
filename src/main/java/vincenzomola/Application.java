package vincenzomola;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import vincenzomola.DAO.EventoDao;
import vincenzomola.entities.Evento;
import vincenzomola.enums.TipoEvento;

public class Application {

    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory(
            "u4w3d2");

    public static void main(String[] args) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();

        EventoDao eventDao = new EventoDao(entityManager);

        Evento festa = new Evento("festa", "festa a sorpresa", TipoEvento.PRIVATO, 12);
        Evento meeting = new Evento("meeting", "call di lavoro", TipoEvento.PRIVATO, 10);
        Evento patrono = new Evento("patrono", "commemorazione patrono della città", TipoEvento.PUBBLICO, 100);
        Evento manifestazione = new Evento("manifestazione", "festa a sorpresa", TipoEvento.PUBBLICO, 1000);
        Evento assemblea = new Evento("assemblea", "assemblea d'istituto scolastico", TipoEvento.PRIVATO, 200);

//        eventDao.save(festa);
//        eventDao.save(meeting);
//        eventDao.save(patrono);
//        eventDao.save(manifestazione);
//        eventDao.save(assemblea);

//        eventDao.deleteFromId(3);

    }
}
