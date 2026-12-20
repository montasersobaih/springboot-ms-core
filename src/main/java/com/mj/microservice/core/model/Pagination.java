package com.mj.microservice.core.model;

import lombok.Getter;
import org.springframework.data.domain.Page;

@Getter
public final class Pagination {

    private final int pageNumber;

    private final int pageSize;

    private final int totalPages;

    private final long totalRecords;

    public Pagination() {
        this(0, 0, 0, 0);
    }

    public Pagination(int pageNumber, int pageSize, int totalPages, long totalRecords) {
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.totalPages = totalPages;
        this.totalRecords = totalRecords;
    }

    public static Pagination from(Page<?> page) {
        return new Pagination(
                page.getNumber() + 1,
                page.getSize(),
                page.getTotalPages(),
                page.getTotalElements()
        );
    }
}
