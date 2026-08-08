package com.example.movie;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MovieTest {

    @Test
    void shouldCreateAndGetTitle() {
        Movie film = new Movie("Бладшот");
        assertEquals("Бладшот", film.getTitle());
    }

    @Test
    void shouldHandleNullTitle() {
        Movie film = new Movie(null);
        assertNull(film.getTitle());
        assertEquals(0, film.hashCode());
    }

    @Test
    void shouldBeEqualToItself() {
        Movie film = new Movie("Любой фильм");
        assertTrue(film.equals(film));
    }

    @Test
    void shouldBeEqualWhenTitlesMatch() {
        Movie first = new Movie("Вперед");
        Movie second = new Movie("Вперед");
        assertTrue(first.equals(second));
    }

    @Test
    void shouldNotBeEqualWhenTitlesDiffer() {
        Movie first = new Movie("Отель «Белград»");
        Movie second = new Movie("Бладшот");
        assertFalse(first.equals(second));
    }

    @Test
    void shouldNotBeEqualWhenNullArgument() {
        // КРИТИЧЕСКИ ВАЖНО ДЛЯ ПОКРЫТИЯ ВЕТКИ: if (o == null)
        Movie film = new Movie("Тест");
        assertFalse(film.equals(null));
    }

    @Test
    void shouldNotBeEqualWhenDifferentType() {
        // КРИТИЧЕСКИ ВАЖНО ДЛЯ ПОКРЫТИЯ ВЕТКИ: || getClass() != o.getClass()
        Movie film = new Movie("Тест");
        assertFalse(film.equals("Это не фильм"));
    }

    @Test
    void shouldBeEqualWhenBothTitlesAreNull() {
        // ПРОВЕРКА ВНУТРЕННЕЙ ЛОГИКИ: (title != null ? ... : movie.title == null)
        Movie first = new Movie(null);
        Movie second = new Movie(null);
        assertTrue(first.equals(second));
    }

    @Test
    void equalObjectsHaveSameHashCode() {
        Movie first = new Movie("Тачки-4");
        Movie second = new Movie("Тачки-4");
        assertEquals(first.hashCode(), second.hashCode());
    }
}