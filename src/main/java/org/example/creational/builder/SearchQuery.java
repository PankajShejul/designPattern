package org.example.creational.builder;

import javax.swing.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SearchQuery {
    private final String searchTerm;
    private final int maxResult;
    private final SortOrder sortOrder;
    private final List<String> filters;
    private LocalDate fromDate;
    private LocalDate toDate;
    private boolean includeArchived;

    private SearchQuery(Builder builder) {
        this.searchTerm = builder.searchTerm;
        this.maxResult = builder.maxResult;
        this.sortOrder = builder.sortOrder;
        this.filters = builder.filters;
        this.fromDate = builder.fromDate;
        this.toDate = builder.toDate;
        this.includeArchived = builder.includeArchived;
    }

    public static class Builder {
        private final String searchTerm;
        private int maxResult = 20;
        private SortOrder sortOrder = SortOrder.ASCENDING;
        private List<String> filters = new ArrayList<>();
        private LocalDate fromDate = null;
        private LocalDate toDate = null;
        private boolean includeArchived = false;

        public Builder(String searchTerm) {
            this.searchTerm = searchTerm;
        }

        public Builder maxResult(int maxResult) {
            this.maxResult = maxResult;
            return this;
        }

        public Builder sortOrder(SortOrder sortOrder) {
            this.sortOrder = sortOrder;
            return this;
        }

        public Builder addFilter(String filter) {
            this.filters.add(filter);
            return this;
        }

        public Builder dateRange(LocalDate fromDate, LocalDate toDate) {
            this.fromDate = fromDate;
            this.toDate = toDate;
            return this;
        }

        public Builder includeArchived(boolean includeArchived) {
            this.includeArchived = includeArchived;
            return this;
        }

        public SearchQuery build() {
            return new SearchQuery(this);
        }
    }
}
