package teme.w03_recap;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * MAX GRADE: 6p
 */
@RunWith(GradeRunner.class)
public class Ex6_ValidParenthesesTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(10); // max running time allowed per each test method

    @Test
    @Grade(1)
    public void testValidExpressions_simple() {
        assertTrue(Ex6_ValidParentheses.isValid(""));
        assertTrue(Ex6_ValidParentheses.isValid("Abc 123"));
        assertTrue(Ex6_ValidParentheses.isValid("()"));
        assertTrue(Ex6_ValidParentheses.isValid("ab ()"));
    }

    @Test
    @Grade(1)
    public void testValidExpressions_multiplePairs() {
        assertTrue(Ex6_ValidParentheses.isValid("()()"));
        assertTrue(Ex6_ValidParentheses.isValid("x*(y+z), (2+3)"));
    }

    @Test
    @Grade(1)
    public void testValidExpressions_multipleNestedPairs() {
        assertTrue(Ex6_ValidParentheses.isValid("(())"));
        assertTrue(Ex6_ValidParentheses.isValid("(()())"));
        assertTrue(Ex6_ValidParentheses.isValid("(())()"));
        assertTrue(Ex6_ValidParentheses.isValid("(1+(2+3))-((4))"));
        assertTrue(Ex6_ValidParentheses.isValid("(.()..((?))..).."));
    }

    @Test
    @Grade(1)
    public void testInvalidExpressions_incompletePairs() {
        assertFalse(Ex6_ValidParentheses.isValid("("));
        assertFalse(Ex6_ValidParentheses.isValid("(()"));
        assertFalse(Ex6_ValidParentheses.isValid(")"));
        assertFalse(Ex6_ValidParentheses.isValid("())"));
        assertFalse(Ex6_ValidParentheses.isValid("().(."));
        assertFalse(Ex6_ValidParentheses.isValid("..()())"));
        assertFalse(Ex6_ValidParentheses.isValid("..(()"));
    }

    @Test
    @Grade(2)
    public void testInvalidExpressions_wronglyNestedPairs() {
        assertFalse(Ex6_ValidParentheses.isValid(")("));
        assertFalse(Ex6_ValidParentheses.isValid("() )( ()"));
        assertFalse(Ex6_ValidParentheses.isValid(")( abc ()"));
        assertFalse(Ex6_ValidParentheses.isValid("(( ))) ((( ))"));
    }
}