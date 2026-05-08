package quarkus.app.repository;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import quarkus.app.model.Film;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
class FilmRepositoryTest {

    @Inject
    FilmRepository filmRepository;

    @Test
    void testGetFilmById() {
        Optional<Film> film = filmRepository.getFilmById((short) 1);
        assertTrue(film.isPresent());
        assertNotNull(film.get().getTitle());
    }

    @Test
    void testGetFilmByIdNotFound() {
        Optional<Film> film = filmRepository.getFilmById((short) 99999);
        assertFalse(film.isPresent());
    }

    @Test
    void testPaged() {
        List<Film> films = filmRepository.paged(1, (short) 60);
        assertNotNull(films);
        assertTrue(films.size() <= 10);
        
        for (Film film : films) {
            assertTrue(film.getLength() > 60);
        }
    }

    @Test
    void testPagedSortedByLength() {
        List<Film> films = filmRepository.paged(1, (short) 100);
        
        for (int i = 0; i < films.size() - 1; i++) {
            short current = films.get(i).getLength();
            short next = films.get(i + 1).getLength();
            assertTrue(current <= next, "Films should be sorted by length ascending");
        }
    }

    @Test
    void testActors() {
        List<Film> films = filmRepository.actors("K", (short) 80);
        assertNotNull(films);
        
        for (Film film : films) {
            assertTrue(film.getTitle().startsWith("K"));
            assertTrue(film.getLength() > 80);
        }
    }

    @Test
    void testActorsSortedByLengthDesc() {
        List<Film> films = filmRepository.actors("A", (short) 60);
        
        for (int i = 0; i < films.size() - 1; i++) {
            short current = films.get(i).getLength();
            short next = films.get(i + 1).getLength();
            assertTrue(current >= next, "Films should be sorted by length descending");
        }
    }

    @Test
    @Transactional
    void testUpdateRentalRate() {
        int updated = filmRepository.updateRentalRate((short) 180, 4.99f);
        assertTrue(updated > 0);
        
        List<Film> films = filmRepository.getFilms((short) 180);
        for (Film film : films) {
            assertEquals(0, film.getRentalRate().compareTo(BigDecimal.valueOf(4.99)));
        }
    }

    @Test
    void testGetFilms() {
        List<Film> films = filmRepository.getFilms((short) 150);
        assertNotNull(films);
        
        for (Film film : films) {
            assertTrue(film.getLength() > 150);
        }
    }

    @Test
    void testGetFilmsSortedByLength() {
        List<Film> films = filmRepository.getFilms((short) 120);
        
        for (int i = 0; i < films.size() - 1; i++) {
            short current = films.get(i).getLength();
            short next = films.get(i + 1).getLength();
            assertTrue(current <= next, "Films should be sorted by length ascending");
        }
    }
}
