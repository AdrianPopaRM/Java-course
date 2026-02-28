package teme.w08_streams.ex5_building_registry;

import org.junit.Test;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * MAX GRADE: 25p
 */
@RunWith(GradeRunner.class)
public class BuildingRegistryWithStreamsTest {
    private static final double PRECISION = 0.01;

    private static final List<Building> NO_BUILDINGS = List.of();
    private static final List<Building> BUILDINGS =
            List.of(new Building(office(), 10, "tudor"),
                    new Building(office(), 20, "pacurari"),
                    new Building(office(), 40, "centru"),
                    new Building(office(), 50, "pacurari"),
                    new Building(office(), 25, "pacurari"),
                    new Building(residential(), 13, "pacurari"),
                    new Building(residential(), 14, "tudor"),
                    new Building(hospital(), 35, "pacurari"),
                    new Building(hospital(), 30, "copou"),
                    new Building(hospital(), 31, "centru"));

    private static Category office() {
        return Category.valueOf("OFFICE");
    }

    private static Category residential() {
        return Category.valueOf("RESIDENTIAL");
    }

    private static Category hospital() {
        return Category.valueOf("HOSPITAL");
    }

    private static Category religious() {
        return Category.valueOf("RELIGIOUS");
    }

    @Test
    @Grade(2)
    public void testActualCategories_noBuildings() {
        assertEquals(0, BuildingRegistryWithStreams.categoriesCount(NO_BUILDINGS));
    }

    @Test
    @Grade(2)
    public void testActualCategories() {
        assertEquals(3, BuildingRegistryWithStreams.categoriesCount(BUILDINGS));
    }


    @Test
    @Grade(2)
    public void testActualNeighborhoods_noBuildings() {
        assertTrue(BuildingRegistryWithStreams.neighborhoodsList(NO_BUILDINGS).isEmpty());
    }

    @Test
    @Grade(2)
    public void testActualNeighborhoods() {
        assertEquals(
                List.of("centru", "copou", "pacurari", "tudor"),
                new ArrayList<>(BuildingRegistryWithStreams.neighborhoodsList(BUILDINGS)));
    }

    @Test
    @Grade(2)
    public void testAveragePriceForOneCategory_noBuildings() {
        assertEquals(0, BuildingRegistryWithStreams.averagePriceForOneCategory(NO_BUILDINGS, office()), PRECISION);
        assertEquals(0, BuildingRegistryWithStreams.averagePriceForOneCategory(NO_BUILDINGS, residential()), PRECISION);
        assertEquals(0, BuildingRegistryWithStreams.averagePriceForOneCategory(NO_BUILDINGS, hospital()), PRECISION);
        assertEquals(0, BuildingRegistryWithStreams.averagePriceForOneCategory(NO_BUILDINGS, religious()), PRECISION);
    }

    @Test
    @Grade(1)
    public void testAveragePriceForOneCategory_unusedCategory() {
        assertEquals(0, BuildingRegistryWithStreams.averagePriceForOneCategory(BUILDINGS, religious()), PRECISION);
    }

    @Test
    @Grade(3)
    public void testAveragePriceForOneCategory() {
        assertEquals(29, BuildingRegistryWithStreams.averagePriceForOneCategory(BUILDINGS, office()), PRECISION);
        assertEquals(13.5, BuildingRegistryWithStreams.averagePriceForOneCategory(BUILDINGS, residential()), PRECISION);
        assertEquals(32, BuildingRegistryWithStreams.averagePriceForOneCategory(BUILDINGS, hospital()), PRECISION);
    }

    @Test
    @Grade(2)
    public void testAveragePricePerCategory_noBuildings() {
        Map<Category, Double> res = BuildingRegistryWithStreams.averagePricePerCategory(NO_BUILDINGS);
        for (Category c : Category.values()) {
            assertEquals(0, res.getOrDefault(c, 0.0), PRECISION);
        }
    }

    @Test
    @Grade(3)
    public void testAveragePricePerCategory() {
        Map<Category, Double> res = BuildingRegistryWithStreams.averagePricePerCategory(BUILDINGS);
        assertEquals(29, res.get(office()), PRECISION);
        assertEquals(13.5, res.get(residential()), PRECISION);
        assertEquals(32, res.get(hospital()), PRECISION);
        assertEquals(0, res.getOrDefault(religious(), 0.0), PRECISION);
    }

    @Test
    @Grade(2)
    public void testAveragePricePerNeighborhood_noBuildings() {
        assertTrue(BuildingRegistryWithStreams.averagePricePerNeighborhood(NO_BUILDINGS).isEmpty());
    }

    @Test
    @Grade(4)
    public void testAveragePricePerNeighborhood() {
        Map<String, Double> res = BuildingRegistryWithStreams.averagePricePerNeighborhood(BUILDINGS);
        assertEquals(4, res.size());
        assertEquals(35.5, res.get("centru"), PRECISION);
        assertEquals(30, res.get("copou"), PRECISION);
        assertEquals(12, res.get("tudor"), PRECISION);
        assertEquals(28.6, res.get("pacurari"), PRECISION);
    }
}
