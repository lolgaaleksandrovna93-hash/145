package com.example.movie;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MovieManagerTest {
    // === Тесты конструктора с проверкой лимита ===

    @Test
    void shouldRespectCustomLimit() {
        int customLimit = 8;
        // Создаём менеджера с нестандартным лимитом.
        MovieManager manager = new MovieManager(customLimit);

        // Добавляем больше фильмов, чем лимит.
        for (int i = 1; i <= 10; i++) { // 10 > 8
            manager.add(new Movie("Фильм №" + i));
        }

        /*
         * Ожидаемый результат — последние 8 фильмов из 10,
         * в обратном порядке (как требует findLast).
         */
        Movie[] expected = {
                new Movie("Фильм №10"), // Самый новый фильм идёт первым!
                new Movie("Фильм №9"),
                new Movie("Фильм №8"),
                new Movie("Фильм №7"),
                new Movie("Фильм №6"),
                new Movie("Фильм №5"),
                new Movie("Фильм №4"),
                new Movie("Фильм №3")   // Всего 8 штук
        };

        assertArrayEquals(expected, manager.findLast(),
                "Метод не соблюдает установленный пользователем лимит.");
    }

    /**
     * Проверяет ветку исключения в конструкторе.
     */
    @Test
    void shouldThrowOnNegativeLimit() {
        assertThrows(IllegalArgumentException.class,
                () -> new MovieManager(-3),
                "Ожидалось исключение при попытке создать менеджер с отрицательным лимитом.");
    }

    /**
     * Проверка того, что лимит может быть равным нулю.
     * Это закрывает красную ветвь в методе findLast().
     */
    @Test
    void shouldAllowZeroLimit() {
        MovieManager manager = new MovieManager(0); // Лимит = 0

        for (int i = 1; i <= 5; i++) {
            manager.add(new Movie("Фильм №" + i));
        }

        Movie[] last = manager.findLast(); // Вызываем метод с красной веткой
        assertTrue(last.length == 0,
                "При лимите 0 метод findLast() должен вернуть пустой массив.");
    }

    // === Тесты метода add(Movie) ===

    @Test
    void shouldAddFilmToList() {
        MovieManager manager = new MovieManager();
        Movie film = new Movie("Бладшот");

        manager.add(film);

        Movie[] allFilms = manager.findAll();
        assertArrayEquals(new Movie[]{film}, allFilms,
                "Добавленный фильм не найден в списке всех фильмов.");
    }

    /**
     * Метод add игнорирует null-значения.
     * Это покрывает ветку return в методе add().
     */
    @Test
    void shouldIgnoreNullMovies() {
        MovieManager manager = new MovieManager();

        manager.add(null); // Добавляем пустоту
        manager.add(new Movie("Первый"));

        Movie[] allFilms = manager.findAll();
        assertEquals(1, allFilms.length,
                "Фильм со значением null был добавлен в список.");
    }

    // === Тесты методов получения фильмов ===

    @Test
    void shouldReturnEmptyArraysWhenNoFilmsAdded() {
        MovieManager manager = new MovieManager();

        assertEquals(0, manager.findAll().length);
        assertEquals(0, manager.findLast().length);
    }

    @Test
    void shouldFindAllInOrder() {
        MovieManager manager = new MovieManager();

        Movie first = new Movie("Первый");
        Movie second = new Movie("Второй");
        Movie third = new Movie("Третий");

        manager.add(first);
        manager.add(second);
        manager.add(third);

        Movie[] expected = {first, second, third};
        assertArrayEquals(expected, manager.findAll(),
                "Фильмы должны возвращаться в порядке добавления.");
    }

    @Test
    void shouldFindLastFiveInReverseOrder() {
        MovieManager manager = new MovieManager(); // Дефолтный лимит 5

        // Добавляем больше фильмов, чем лимит
        manager.add(new Movie("Фильм -2")); // Эти фильмы НЕ попадут в результат
        manager.add(new Movie("Фильм -1"));

        manager.add(new Movie("Фильм 1"));
        manager.add(new Movie("Фильм 2"));
        manager.add(new Movie("Фильм 3"));
        manager.add(new Movie("Фильм 4"));
        manager.add(new Movie("Фильм 5"));

        Movie[] expected = {
                new Movie("Фильм 5"),
                new Movie("Фильм 4"),
                new Movie("Фильм 3"),
                new Movie("Фильм 2"),
                new Movie("Фильм 1")
        };

        assertArrayEquals(expected, manager.findLast());
    }

}