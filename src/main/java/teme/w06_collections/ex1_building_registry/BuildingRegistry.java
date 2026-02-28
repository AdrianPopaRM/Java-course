package teme.w06_collections.ex1_building_registry;

import java.util.*;

class BuildingRegistry {

    static int categoriesCount(List<Building> bs) {
        Set<Category> uniqueCategories = new HashSet<>();

        if (bs.size() == 0) {
            return 0;
        }

        for (int i = 0; i < bs.size(); i++) {
            uniqueCategories.add(bs.get(i).getCategory());
        }
        return uniqueCategories.size();
    }

    static Collection<String> neighborhoodsList(List<Building> bs) {
        Set<String> uniqueSortedNeighborhood = new TreeSet<>();

        for (int i = 0; i < bs.size(); i++) {
            uniqueSortedNeighborhood.add(bs.get(i).getNeighborhood());
        }
        return uniqueSortedNeighborhood;
    }

    static double averagePriceForOneCategory(List<Building> bs, Category cat) {
        if (bs.size() == 0) {
            return 0;
        }

        double sumPrice = 0;
        int counterPrice = 0;

        for (int i = 0; i < bs.size(); i++) {
            if (bs.get(i).getCategory().equals(cat)) {
                sumPrice += bs.get(i).getPrice();
                counterPrice++;
            }
        }

        return sumPrice / counterPrice;
    }

    static Map<Category, Double> averagePricePerCategory(List<Building> bs) {
        Map<Category, Double> pricePerCategory = new HashMap<>();

        for (Category c : Category.values()) {
            if (averagePriceForOneCategory(bs, c) >= 0) {
                pricePerCategory.put(c, averagePriceForOneCategory(bs, c));
            } else pricePerCategory.put(c, 0.0);
        }

        return pricePerCategory;
    }

    static Map<String, Double> averagePricePerNeighborhood(List<Building> bs) {
        Map<String, Double> pricePerNeighborhood = new HashMap<>();

        for (String nbh : neighborhoodsList(bs)) {
            pricePerNeighborhood.put(nbh, avgPriceForOneNeighborhood(bs, nbh));
        }

        return pricePerNeighborhood;
    }

    static double avgPriceForOneNeighborhood(List<Building> bs, String nbh) {
        double sumPrice = 0.0;
        int counterPrice = 0;

        for (int i = 0; i < bs.size(); i++) {
            if (nbh.equals(bs.get(i).getNeighborhood())) {
                sumPrice += bs.get(i).getPrice();
                counterPrice++;
            }
        }

        return sumPrice / counterPrice;
    }


    /**
     * Some manual tests
     */
    public static void main(String[] args) {

        List<Building> buildings = List.of(
                new Building(Category.valueOf("OFFICE"), 10, "tudor"),
                new Building(Category.valueOf("OFFICE"), 40, "centru"),
                new Building(Category.valueOf("OFFICE"), 20, "pacurari"),
                new Building(Category.valueOf("RESIDENTIAL"), 15, "pacurari"),
                new Building(Category.valueOf("HOSPITAL"), 35, "pacurari"),
                new Building(Category.valueOf("HOSPITAL"), 30, "copou"));

        System.out.println("Actual categories: " + categoriesCount(buildings));
        System.out.println("Actual neighborhoods: " + neighborhoodsList(buildings));

        System.out.println("Average price for OFFICE category: " + averagePriceForOneCategory(buildings, Category.valueOf("OFFICE")));
        System.out.println("Average price for RELIGIOUS category: " + averagePriceForOneCategory(buildings, Category.valueOf("RELIGIOUS")));

        System.out.println("Average price per category: " + averagePricePerCategory(buildings));
        System.out.println("Average price per neighborhood: " + averagePricePerNeighborhood(buildings));
    }
}