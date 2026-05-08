package quarkus.app.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Page;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import quarkus.app.model.Film;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class FilmRepository implements PanacheRepositoryBase<Film, Short> {

    private static final int PAGE_SIZE = 10;

    public Optional<Film> getFilmById(Short id) {
        return findByIdOptional(id);
    }

    public List<Film> paged(long page, short minLength) {
        return find("length > ?1", Sort.by("length"), minLength)
                .page(Page.of((int) page - 1, PAGE_SIZE))
                .list();
    }

    public List<Film> actors(String startsWith, short minLength) {
        return find("FROM Film f LEFT JOIN FETCH f.actors WHERE f.title LIKE ?1 AND f.length > ?2 ORDER BY f.length DESC",
                startsWith + "%", minLength)
                .list();
    }

    @Transactional
    public int updateRentalRate(short minLength, Float rentalRate) {
        return update("rentalRate = ?1 WHERE length > ?2", rentalRate, minLength);
    }

    public List<Film> getFilms(short minLength) {
        return find("length > ?1 ORDER BY length", minLength).list();
    }
}
