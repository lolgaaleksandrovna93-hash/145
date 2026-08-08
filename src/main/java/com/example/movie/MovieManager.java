package com.example.movie;

import java.util.ArrayList; // Импортируем конкретные классы из пакета util.
import java.util.Collections;
import java.util.List;

public class MovieManager {
    private final List<Movie> movies = new ArrayList<>();
    private final int limit;

    public MovieManager() { // Конструктор по умолчанию с лимитом 5.
        this.limit = 5;
    }

    public MovieManager(int limit) { // Конструктор с произвольным лимитом.
        if (limit < 0)
            throw new IllegalArgumentException("Лимит не может быть отрицательным");
        this.limit = limit;
    }

    /**
     * Добавляет фильм в конец списка.
     */
    public void add(Movie movie) {
        if (movie == null) return; // Защита от добавления null.
        movies.add(movie);
    }

    /**
     * Возвращает ВСЕ добавленные фильмы в порядке их добавления.
     * Этот метод нужен для полного покрытия тестами!
     */
    public Movie[] findAll() {
        return movies.toArray(new Movie[0]);
    }

    /**
     * Возвращает последние N фильмов в обратном порядке.
     * Если фильмов меньше лимита — возвращает всё, что есть.
     */
    public Movie[] findLast() {
        // Вычисляем индекс начала подсписка: если фильмов больше лимита,
        // берём только хвост; иначе берём весь список.
        int startIndex = Math.max(movies.size() - limit, 0);

        // Берём нужные элементы и переворачиваем их.
        List<Movie> lastMovies = movies.subList(startIndex, movies.size());
        Collections.reverse(lastMovies); // Переворот происходит "на месте".

        return lastMovies.toArray(new Movie[0]); // Преобразуем в массив.
    }
}