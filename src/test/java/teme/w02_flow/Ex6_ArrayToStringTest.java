package teme.w02_flow;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static java.lang.String.format;
import static java.lang.String.valueOf;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * MAX GRADE: 14p
 */
@RunWith(GradeRunner.class)
public class Ex6_ArrayToStringTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(3); // max running time allowed per each test method


    private static String ignoreSpaces(String s) {
        return s.replace(" ", "");
    }

    private static String ignoreCommas(String s) {
        return s.replace(",", "");
    }

    @Test
    @Grade(1)
    public void testArrayToString_checkEndings_emptyArray() {
        checkEndings(Ex6_ArrayToString.arrayToString(new double[]{}));
    }

    @Test
    @Grade(1)
    public void testArrayToString_checkEndings() {
        checkEndings(Ex6_ArrayToString.arrayToString(new double[]{1.25}));
        checkEndings(Ex6_ArrayToString.arrayToString(new double[]{1.25, 0.75}));
    }

    private void checkEndings(String s) {
        checkStartsWith(s, "[");
        checkEndsWith(s, "]");
    }

    private void checkStartsWith(String s, String start) {
        assertTrue("string '" + s + "' should have started with '" + start + "'", s.startsWith(start));
    }

    private void checkEndsWith(String s, String end) {
        assertTrue("string '" + s + "' should have ended with '" + end + "'", s.endsWith(end));
    }

    @Test
    @Grade(1)
    public void testArrayToString_containsFirstValue() {
        checkContain(Ex6_ArrayToString.arrayToString(new double[]{1.25}), new String[]{valueOf(1.25)});
    }

    @Test
    @Grade(1)
    public void testArrayToString_containsAllValues() {
        checkContain(Ex6_ArrayToString.arrayToString(new double[]{-1.25, 0.75}), new String[]{valueOf(-1.25), valueOf(0.75)});

        checkContain(Ex6_ArrayToString.arrayToString(new double[]{0.22, 7.02, 456.04, -1234.12}),
                new String[]{valueOf(0.22), valueOf(7.02), valueOf(456.04), valueOf(-1234.12)});
    }

    private void checkContain(String s, String[] values) {
        for (String v : values) {
            assertTrue("string '" + s + "' should have contained value '" + v + "'", s.contains(v));
        }
    }


    @Test
    @Grade(1)
    public void testArrayToString_valuesRoundedDownTo2Digits() {
        checkContain(Ex6_ArrayToString.arrayToString(new double[]{2.224}), new String[]{valueOf(2.22)});
        checkContain(Ex6_ArrayToString.arrayToString(new double[]{2.225}), new String[]{valueOf(2.23)});
        checkContain(Ex6_ArrayToString.arrayToString(new double[]{2.226}), new String[]{valueOf(2.23)});
    }


    @Test
    @Grade(1)
    public void testArrayToString_checkPaddingUpTo2Digits() {
        checkContain(Ex6_ArrayToString.arrayToString(new double[]{0}), new String[]{format("%.2f", 0.0)});
        checkContain(Ex6_ArrayToString.arrayToString(new double[]{2.1}), new String[]{format("%.2f", 2.1)});
        checkContain(Ex6_ArrayToString.arrayToString(new double[]{-3}), new String[]{format("%.2f", -3.0)});
        checkContain(Ex6_ArrayToString.arrayToString(new double[]{999.9}), new String[]{format("%.2f", 999.9)});
    }

    @Test
    @Grade(1)
    public void testArrayToString_emptyArray_hasNoExtraSpacesOrCommas() {
        assertEquals("[]", Ex6_ArrayToString.arrayToString(new double[]{}));
    }

    @Test
    @Grade(1)
    public void testArrayToString_thereIsACommaAfterEachValue() {
        checkContain(ignoreSpaces(Ex6_ArrayToString.arrayToString(new double[]{1.11, -2.22, 3.33, -4.44})),
                new String[]{1.11 + ",", -2.22 + ",", 3.33 + ","});
    }

    @Test
    @Grade(1)
    public void testArrayToString_thereIsASpaceAfterEachValue() {
        checkContain(ignoreCommas(Ex6_ArrayToString.arrayToString(new double[]{1.11, -2.22, 3.33, -4.44})),
                new String[]{1.11 + " ", -2.22 + " ", 3.33 + " "});
    }

    @Test
    @Grade(1)
    public void testArrayToString_thereIsNoCommaAfterLastValue() {
        checkEndsWith(ignoreSpaces(Ex6_ArrayToString.arrayToString(new double[]{1.11})),
                1.11 + "]");
        checkEndsWith(ignoreSpaces(Ex6_ArrayToString.arrayToString(new double[]{1.11, -2.22})),
                -2.22 + "]");
    }

    @Test
    @Grade(1)
    public void testArrayToString_thereIsNoSpaceAfterLastValue() {
        checkEndsWith(Ex6_ArrayToString.arrayToString(new double[]{1.12}).replace(",", ""),
                "12]");
        checkEndsWith(Ex6_ArrayToString.arrayToString(new double[]{1.11, -2.34}).replace(",", ""),
                "34]");
    }

    @Test
    @Grade(1)
    public void testArrayToString_thereIsNoCommaBeforeFirstValue() {
        checkStartsWith(ignoreSpaces(Ex6_ArrayToString.arrayToString(new double[]{-1.11})),
                "[" + -1.11);
        checkStartsWith(ignoreSpaces(Ex6_ArrayToString.arrayToString(new double[]{1.11, -2.22})),
                "[" + 1.11);
    }

    @Test
    @Grade(1)
    public void testArrayToString_thereIsNoSpaceBeforeFirstValue() {
        checkStartsWith(ignoreCommas(Ex6_ArrayToString.arrayToString(new double[]{-123.11})),
                "[-123");
        checkStartsWith(ignoreCommas(Ex6_ArrayToString.arrayToString(new double[]{234.56, -2.22})),
                "[234");
    }

    @Test
    @Grade(1)
    public void testArrayToString_multipleElements_checkExactFormatExceptRounding() {
        assertEquals(format("[%.2f, %.2f]", 1.01, 2.02),
                Ex6_ArrayToString.arrayToString(new double[]{1.01, 2.02}));

        assertEquals(format("[%.2f, %.2f, %.2f, %.2f]", 1.11, 2.22, 3.33, 44.44),
                Ex6_ArrayToString.arrayToString(new double[]{1.11, 2.22, 3.33, 44.44}));
    }
}
