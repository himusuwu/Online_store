package task06;

import java.util.Comparator;

public class ProductComparators {
    public static Comparator<Product> byName() {
        return (p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName());
    }

    public static Comparator<Product> byCode() {
        return (p1, p2) -> p1.getCode().compareTo(p2.getCode());
    }

    public static Comparator<Product> byPriceAscending() {
        return (p1, p2) -> p1.getPriceAfterDiscount().compareTo(p2.getPriceAfterDiscount());
    }

    public static Comparator<Product> byPriceDescending() {
        return (p1, p2) -> p2.getPriceAfterDiscount().compareTo(p1.getPriceAfterDiscount());
    }

    public static Comparator<Product> byCategoryAndPrice() {
        return (p1, p2) -> {
            int categoryComparison = p1.getCategory().compareTo(p2.getCategory());
            if (categoryComparison != 0) {
                return categoryComparison;
            }

            return p1.getPriceAfterDiscount().compareTo(p2.getPriceAfterDiscount());
        };
    }

    public static Comparator<Product> byStockQuantity() {
        return (p1, p2) -> Integer.compare(p2.getStockQuantity(), p1.getStockQuantity());
    }

    public static Comparator<Product> byProfit() {
        return (p1, p2) -> p2.calculatePotentialProfit().compareTo(p1.calculatePotentialProfit());
    }

    public static Comparator<Product> byManufacturer() {
        return (p1, p2) -> {
            int manufacturerComparasion = p1.getManufacturer().compareToIgnoreCase(p2.getManufacturer());

            if (manufacturerComparasion != 0) {
                return manufacturerComparasion;
            }

            return p1.getName().compareToIgnoreCase(p2.getName());
        };
    }

    public static Comparator<Product> byRating() {
        return (p1, p2) -> {
            int ratingComparasion = Double.compare(p2.getRating(), p1.getRating());

            if (ratingComparasion != 0) {
                return ratingComparasion;
            }

            return Integer.compare(p2.getReviewCount(), p1.getReviewCount());
        };
    }

    public static Comparator<Product> byDaysInStock() {
        return (p1, p2) -> Integer.compare(p2.getDaysInStock(), p1.getDaysInStock());
    }

    public static Comparator<Product> byStatus() {
        return (p1, p2) -> {
            int statusComparasion = p1.getStatus().compareTo(p2.getStatus());

            if (statusComparasion != 0) {
                return statusComparasion;
            }

            return Integer.compare(p1.getStockQuantity(), p2.getStockQuantity());
        };
    }

    public static Comparator<Product> multiCriteria() {
        return (p1, p2) -> {
            int categoryComparison = p1.getCategory().compareTo(p2.getCategory());

            if (categoryComparison != 0) {
                return categoryComparison;
            }

            int ratingComparasion = Double.compare(p2.getRating(), p1.getRating());

            if (ratingComparasion != 0) {
                return ratingComparasion;
            }

            int priceComparasion = p1.getPriceAfterDiscount().compareTo(p2.getPriceAfterDiscount());

            if (priceComparasion != 0) {
                return priceComparasion;
            }

            return p1.getName().compareToIgnoreCase(p2.getName());
        };
    }
}