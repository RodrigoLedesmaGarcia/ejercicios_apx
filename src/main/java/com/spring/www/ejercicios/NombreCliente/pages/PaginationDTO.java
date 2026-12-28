package com.spring.www.ejercicios.NombreCliente.pages;

import java.util.List;

public class PaginationDTO<T> {

    private final List<T> content;
    private final int page;
    private final int pageSize;
    private final long totalElements;
    private final long totalPages;

    public PaginationDTO(
            List<T> content,
            int page,
            int pageSize,
            long totalElements) {

        if (page <= 0 || pageSize <= 0 || totalElements < 0) {

            throw new IllegalArgumentException(
                    "Datos de paginación inválidos");
        }

        this.content = List.copyOf(content);
        this.page = page;
        this.pageSize = pageSize;
        this.totalElements = totalElements;

        this.totalPages = totalElements == 0
                ? 0
                : 1 + (totalElements - 1) / pageSize;
    }

    public List<T> getContent() {
        return content;
    }

    public int getPage() {
        return page;
    }

    public int getPageSize() {
        return pageSize;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public long getTotalPages() {
        return totalPages;
    }

    public boolean hasNext() {
        return page < totalPages;
    }

    public boolean hasPrevious() {
        return page > 1;
    }
}