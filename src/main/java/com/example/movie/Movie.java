package com.example.movie;

public class Movie {
    private final String title;

    public Movie(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public boolean equals(Object o) {
        // Ветка 1: сравнение с самим собой (this == o)
        if (this == o) return true;

        // Ветка 2: проверка на null И проверка типа (o == null || getClass() != o.getClass())
        // Именно эта строка даёт пропущенные ветки в JaCoCo.
        if (o == null || getClass() != o.getClass()) return false;

        Movie movie = (Movie) o;

        // Ветка 3: проверка на null внутри поля title
        return title != null ? title.equals(movie.title) : movie.title == null;
    }

    @Override
    public int hashCode() {
        return title != null ? title.hashCode() : 0;
    }
}