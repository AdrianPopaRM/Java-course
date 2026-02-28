package teme.w02_flow;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.TestUtil;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * MAX GRADE: 5p
 */
@RunWith(GradeRunner.class)
public class Ex0a_WarmupDecisionsTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(3); // max running time allowed per each test method


    @Test
    @Grade(1)
    public void testWhichIsBigger() {
        String out = TestUtil.runCapturingOutput(() -> Ex0a_WarmupDecisions.whichIsBigger(-2, -3)).toLowerCase();
        assertTrue(out.contains("first") && !out.contains("second") && !out.contains("equal"));

        out = TestUtil.runCapturingOutput(() -> Ex0a_WarmupDecisions.whichIsBigger(2, 9)).toLowerCase();
        assertTrue(!out.contains("first") && out.contains("second") && !out.contains("equal"));

        out = TestUtil.runCapturingOutput(() -> Ex0a_WarmupDecisions.whichIsBigger(4, 4)).toLowerCase();
        assertTrue(!out.contains("first") && !out.contains("second") && out.contains("equal"));
    }

    @Test
    @Grade(1)
    public void testMax() {
        assertEquals(3, Ex0a_WarmupDecisions.max(1, 2, 3), 0.1);
        assertEquals(3, Ex0a_WarmupDecisions.max(1, 3, 2), 0.1);
        assertEquals(3, Ex0a_WarmupDecisions.max(3, 1, 2), 0.1);
        assertEquals(3, Ex0a_WarmupDecisions.max(3, 3, 1), 0.1);
        assertEquals(3, Ex0a_WarmupDecisions.max(1, 3, 3), 0.1);
        assertEquals(3, Ex0a_WarmupDecisions.max(3, 1, 3), 0.1);
        assertEquals(3, Ex0a_WarmupDecisions.max(3, 3, 3), 0.1);
    }

    @Test
    @Grade(1)
    public void testDayOfWeek_invalidValues() {
        assertEquals(-1, Ex0a_WarmupDecisions.dayOfWeek("altceva"));
        assertEquals(-1, Ex0a_WarmupDecisions.dayOfWeek(""));
    }

    @Test
    @Grade(1)
    public void testDayOfWeek_lowerCaseOnly() {
        assertEquals(1, Ex0a_WarmupDecisions.dayOfWeek("luni"));
        assertEquals(2, Ex0a_WarmupDecisions.dayOfWeek("marti"));
        assertEquals(3, Ex0a_WarmupDecisions.dayOfWeek("miercuri"));
        assertEquals(4, Ex0a_WarmupDecisions.dayOfWeek("joi"));
        assertEquals(5, Ex0a_WarmupDecisions.dayOfWeek("vineri"));
        assertEquals(6, Ex0a_WarmupDecisions.dayOfWeek("sambata"));
        assertEquals(7, Ex0a_WarmupDecisions.dayOfWeek("duminica"));
    }

    @Test
    @Grade(1)
    public void testDayOfWeek_mixedCase() {
        assertEquals(1, Ex0a_WarmupDecisions.dayOfWeek("LUNI"));
        assertEquals(2, Ex0a_WarmupDecisions.dayOfWeek("Marti"));
        assertEquals(3, Ex0a_WarmupDecisions.dayOfWeek("MiERCURi"));
        assertEquals(4, Ex0a_WarmupDecisions.dayOfWeek("jOi"));
        assertEquals(5, Ex0a_WarmupDecisions.dayOfWeek("VinerI"));
        assertEquals(6, Ex0a_WarmupDecisions.dayOfWeek("SaMbAtA"));
        assertEquals(7, Ex0a_WarmupDecisions.dayOfWeek("Duminica"));
    }
}
